package se.chalmers.group7.viewports.operations;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.chalmers.group7.viewport.operations.CompositeOperation;
import se.chalmers.group7.viewport.operations.Operation;

public class CompositeOperationTest {

  private static class TrackingOperation extends Operation {
    private final String id;
    private final List<String> eventLog;

    TrackingOperation(String id, List<String> eventLog) {
      super(false);
      this.id = id;
      this.eventLog = eventLog;
    }

    @Override
    public void redo() {
      super.redo();
      eventLog.add("redo:" + id);
    }

    @Override
    public void undo() {
      super.undo();
      eventLog.add("undo:" + id);
    }
  }

  @Test
  @DisplayName("Constructor automatically executes all child operations in forward order")
  void constructorExecutesOperationsSequentially() {
    List<String> eventLog = new ArrayList<>();
    TrackingOperation op1 = new TrackingOperation("1", eventLog);
    TrackingOperation op2 = new TrackingOperation("2", eventLog);

    CompositeOperation composite = new CompositeOperation(new Operation[] {op1, op2});

    assertTrue(composite.getExecuted());
    assertTrue(op1.getExecuted());
    assertTrue(op2.getExecuted());
    assertEquals(List.of("redo:1", "redo:2"), eventLog);
  }

  @Test
  @DisplayName("Undo reverts child operations in reverse sequential order")
  void undoReversesOperations() {
    List<String> eventLog = new ArrayList<>();
    TrackingOperation op1 = new TrackingOperation("1", eventLog);
    TrackingOperation op2 = new TrackingOperation("2", eventLog);
    TrackingOperation op3 = new TrackingOperation("3", eventLog);

    CompositeOperation composite = new CompositeOperation(new Operation[] {op1, op2, op3});
    eventLog.clear();

    composite.undo();

    assertFalse(composite.getExecuted());
    assertFalse(op1.getExecuted());
    assertFalse(op2.getExecuted());
    assertFalse(op3.getExecuted());
    assertEquals(List.of("undo:3", "undo:2", "undo:1"), eventLog);
  }

  @Test
  @DisplayName("Redo re-applies child operations in forward order after an undo")
  void redoReAppliesInForwardOrder() {
    List<String> eventLog = new ArrayList<>();
    TrackingOperation op1 = new TrackingOperation("1", eventLog);
    TrackingOperation op2 = new TrackingOperation("2", eventLog);

    CompositeOperation composite = new CompositeOperation(new Operation[] {op1, op2});
    composite.undo();
    eventLog.clear();

    composite.redo();

    assertTrue(composite.getExecuted());
    assertTrue(op1.getExecuted());
    assertTrue(op2.getExecuted());
    assertEquals(List.of("redo:1", "redo:2"), eventLog);
  }
}
