package se.chalmers.group7.core.registries;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.chalmers.group7.common.registries.RecursiveRegistry;
import se.chalmers.group7.common.registries.RegistryContext;

public class RecursiveRegistryTest {

  // Test composite node structure
  private interface Node {}

  private static class LeafNode implements Node {
    final String name;

    LeafNode(String name) {
      this.name = name;
    }
  }

  private static class ParentNode implements Node {
    final List<Node> children = new ArrayList<>();
  }

  private static class NodeContext extends RegistryContext<Node, List<String>> {
    NodeContext(List<String> list, java.util.function.BiConsumer<Node, List<String>> dispatcher) {
      // maybe should make tests using typedDispatcher
      super(list, dispatcher, null);
    }
  }

  private static class TestRecursiveRegistry
      extends RecursiveRegistry<Node, List<String>, NodeContext> {
    TestRecursiveRegistry() {
      super("NodeRegistry");
    }

    @Override
    protected NodeContext createContext(List<String> c) {
      return new NodeContext(c, this::dispatch);
    }
  }

  private TestRecursiveRegistry registry;

  @BeforeEach
  void setUp() {
    registry = new TestRecursiveRegistry();
  }

  @Test
  @DisplayName("Recursively dispatches to child nodes using RegistryContext")
  void recursiveDispatchVisitsHierarchy() {
    // Strategy for leaf nodes: append their name to the list
    registry.register(LeafNode.class, (leaf, ctx) -> ctx.getContext().add(leaf.name));

    // Strategy for parent nodes: recursively dispatch each child
    registry.register(
        ParentNode.class,
        (parent, ctx) -> {
          for (Node child : parent.children) {
            ctx.executeFromRegistry(child, ctx.getContext());
          }
        });

    ParentNode root = new ParentNode();
    root.children.add(new LeafNode("A"));
    root.children.add(new LeafNode("B"));

    ParentNode subParent = new ParentNode();
    subParent.children.add(new LeafNode("C"));
    root.children.add(subParent);

    List<String> visited = new ArrayList<>();
    registry.dispatch(root, visited);

    assertEquals(List.of("A", "B", "C"), visited);
  }

  @Test
  @DisplayName("getContext() returns the provided context")
  void contextAccess() {
    List<String> contextList = new ArrayList<>();
    registry.register(LeafNode.class, (leaf, ctx) -> assertSame(contextList, ctx.getContext()));

    registry.dispatch(new LeafNode("test"), contextList);
  }
}
