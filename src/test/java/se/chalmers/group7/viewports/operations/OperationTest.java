package se.chalmers.group7.viewports.operations;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.chalmers.group7.viewport.operations.Operation;
import se.chalmers.group7.viewport.operations.OperationException;

public class OperationTest {

  private static class DummyOperation extends Operation {
    DummyOperation() {
      super();
    }

    DummyOperation(boolean executed) {
      super(executed);
    }
  }

  @Test
  @DisplayName("Default constructor initializes with executed = false and records timestamp")
  void defaultConstructorInitialState() {
    long before = System.currentTimeMillis();
    Operation op = new DummyOperation();
    long after = System.currentTimeMillis();

    assertFalse(op.getExecuted());
    assertTrue(op.getTimestamp() >= before && op.getTimestamp() <= after);
  }

  @Test
  @DisplayName("Constructor correctly sets initial executed state")
  void parameterizedConstructorSetsState() {
    Operation op = new DummyOperation(true);
    assertTrue(op.getExecuted());
  }

  @Test
  @DisplayName("Redo marks unexecuted operation as executed")
  void redoSetsExecutedTrue() {
    Operation op = new DummyOperation(false);
    op.redo();
    assertTrue(op.getExecuted());
  }

  @Test
  @DisplayName("Undo marks executed operation as unexecuted")
  void undoSetsExecutedFalse() {
    Operation op = new DummyOperation(true);
    op.undo();
    assertFalse(op.getExecuted());
  }

  @Test
  @DisplayName("Redo throws OperationException if already executed")
  void redoThrowsWhenAlreadyExecuted() {
    Operation op = new DummyOperation(true);
    assertThrows(OperationException.class, op::redo);
  }

  @Test
  @DisplayName("Undo throws OperationException if not executed")
  void undoThrowsWhenNotExecuted() {
    Operation op = new DummyOperation(false);
    assertThrows(OperationException.class, op::undo);
  }
}
