package se.chalmers.group7.viewport.operations;

/**
 * class for encapsulating information pertaining to doing and undoing any action in the workspace.
 */
public abstract class Operation {

  private boolean executed;
  private final long timestamp;

  /**
   * @param executed whether the operation has already been executed or not.
   */
  public Operation(boolean executed) {
    this.executed = executed;
    this.timestamp = System.currentTimeMillis();
  }

  public Operation() {
    this(false);
  }

  public long getTimestamp() {
    return this.timestamp;
  }

  public boolean getExecuted() {
    return this.executed;
  }

  public void redo() {
    if (executed) throw new OperationException("Operation already done");
    executed = true;
  }

  public void undo() {
    if (!executed) throw new OperationException("Operation already undone");
    executed = false;
  }
}
