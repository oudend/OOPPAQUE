package se.chalmers.group7.viewports.operations;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.chalmers.group7.viewport.operations.Operation;
import se.chalmers.group7.viewport.operations.OperationManager;

public class OperationManagerTest {

  private static class DummyOperation extends Operation {
    private final String name;

    DummyOperation(String name) {
      super(true); // Created as already executed, which matches normal app actions
      this.name = name;
    }
  }

  private OperationManager manager;

  @BeforeEach
  void setUp() {
    manager = new OperationManager();
  }

  @Test
  @DisplayName("Empty manager has no active operation")
  void emptyManagerHasNoActive() {
    assertTrue(manager.getActive().isEmpty());
  }

  @Test
  @DisplayName("Adding operation updates active operation")
  void addingOperationUpdatesActive() {
    Operation op = new DummyOperation("A");
    manager.addOperation(op);

    Optional<OperationManager.ActiveOperation> active = manager.getActive();
    assertTrue(active.isPresent());
    assertEquals(DummyOperation.class, active.get().type());
  }

  @Test
  @DisplayName("Undo and redo correctly toggle executed state for a single operation")
  void singleOperationUndoRedo() {
    Operation op = new DummyOperation("A");
    manager.addOperation(op);

    manager.undo();
    assertFalse(op.getExecuted());

    manager.redo();
    assertTrue(op.getExecuted());
  }

  @Test
  @DisplayName("Undo and redo traverse multiple operations in LIFO and FIFO order")
  void multipleOperationsUndoRedo() {
    Operation op1 = new DummyOperation("1");
    Operation op2 = new DummyOperation("2");

    manager.addOperation(op1);
    manager.addOperation(op2);

    manager.undo();
    assertFalse(op2.getExecuted());
    assertTrue(op1.getExecuted());

    manager.undo();
    assertFalse(op2.getExecuted());
    assertFalse(op1.getExecuted());

    manager.redo();
    assertTrue(op1.getExecuted());
    assertFalse(op2.getExecuted());

    manager.redo();
    assertTrue(op1.getExecuted());
    assertTrue(op2.getExecuted());
  }

  @Test
  @DisplayName("Calling undo when at the beginning of history is a no-op")
  void undoBeyondStartDoesNothing() {
    Operation op = new DummyOperation("A");
    manager.addOperation(op);

    manager.undo();
    assertFalse(op.getExecuted());

    // Calling undo again should not crash or change state
    assertDoesNotThrow(() -> manager.undo());
    assertFalse(op.getExecuted());
  }

  @Test
  @DisplayName("Calling redo when at the end of history is a no-op")
  void redoBeyondEndDoesNothing() {
    Operation op = new DummyOperation("A");
    manager.addOperation(op);

    // op is already at the latest state
    assertDoesNotThrow(() -> manager.redo());
    assertTrue(op.getExecuted());
  }

  @Test
  @DisplayName("Adding a new operation after undo truncates future undone operations")
  void addingOperationAfterUndoTruncatesHistory() {
    Operation op1 = new DummyOperation("1");
    Operation op2 = new DummyOperation("2");
    Operation op3 = new DummyOperation("3");

    manager.addOperation(op1);
    manager.addOperation(op2);

    manager.undo(); // op2 is now undone

    manager.addOperation(op3); // Branch history: op2 is discarded, op3 becomes next

    // Attempting to redo should do nothing because op3 is the latest executed head
    manager.redo();
    assertTrue(op3.getExecuted());
    assertFalse(op2.getExecuted());

    // Undoing should go from op3 back to op1
    manager.undo();
    assertFalse(op3.getExecuted());
    assertTrue(op1.getExecuted());
  }

  @Test
  @DisplayName("Exceeding undoLimit drops the oldest operations")
  void undoLimitDropsOldestOperations() {
    OperationManager smallLimitManager = new OperationManager(null, 2);

    Operation op1 = new DummyOperation("1");
    Operation op2 = new DummyOperation("2");
    Operation op3 = new DummyOperation("3");

    smallLimitManager.addOperation(op1);
    smallLimitManager.addOperation(op2);
    smallLimitManager.addOperation(op3); // Exceeds limit 2: op1 should be evicted

    smallLimitManager.undo(); // Undo op3
    assertFalse(op3.getExecuted());

    smallLimitManager.undo(); // Undo op2
    assertFalse(op2.getExecuted());

    // op1 was pruned from root, so further undo is a no-op and does not touch op1
    smallLimitManager.undo();
    assertTrue(op1.getExecuted());
  }
}
