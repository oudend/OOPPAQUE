package se.chalmers.group7.core.registries;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.chalmers.group7.common.registries.ContextlessRecursiveRegistry;

public class ContextlessRecursiveRegistryTest {

  private interface Item {}

  private static class SimpleItem implements Item {}

  private static class ContainerItem implements Item {
    final List<Item> items = new ArrayList<>();
  }

  private ContextlessRecursiveRegistry<Item> registry;

  @BeforeEach
  void setUp() {
    registry = new ContextlessRecursiveRegistry<>("ContextlessTestRegistry");
  }

  @Test
  @DisplayName("Unregistered types fall back to default NoOpStrategy without throwing")
  void unregisteredTypeDoesNotThrow() {
    assertDoesNotThrow(() -> registry.dispatch(new SimpleItem()));
  }

  @Test
  @DisplayName("Executes registered strategy on single item")
  void executesRegisteredStrategy() {
    List<Item> executedOn = new ArrayList<>();
    registry.register(SimpleItem.class, (item, ctx) -> executedOn.add(item));

    SimpleItem item = new SimpleItem();
    registry.dispatch(item);

    assertEquals(1, executedOn.size());
    assertSame(item, executedOn.getFirst());
  }

  @Test
  @DisplayName("Performs recursive dispatch without needing context arguments")
  void recursiveDispatchWithoutContext() {
    List<Item> processedLeaves = new ArrayList<>();

    registry.register(SimpleItem.class, (item, ctx) -> processedLeaves.add(item));

    registry.register(
        ContainerItem.class,
        (container, ctx) -> {
          for (Item item : container.items) {
            ctx.executeFromRegistry(item);
          }
        });

    ContainerItem root = new ContainerItem();
    SimpleItem child1 = new SimpleItem();
    SimpleItem child2 = new SimpleItem();
    root.items.add(child1);
    root.items.add(child2);

    registry.dispatch(root);

    assertEquals(2, processedLeaves.size());
    assertSame(child1, processedLeaves.get(0));
    assertSame(child2, processedLeaves.get(1));
  }
}
