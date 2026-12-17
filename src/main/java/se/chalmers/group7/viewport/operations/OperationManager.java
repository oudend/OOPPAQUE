package se.chalmers.group7.viewport.operations;

import java.util.Optional;

/** stores operations and handles undo/redo. */
public class OperationManager {
  private OperationNode operationRoot;
  private OperationNode active;
  private int undoLimit;

  private int operationCount = 0;
  private int operationsAhead = 0;

  /**
   * @param operationRoot starting node.
   * @param undoLimit max amount of undoes before old ones get deleted.
   */
  public OperationManager(OperationNode operationRoot, int undoLimit) {
    this.operationRoot = operationRoot;
    this.active = operationRoot;
    this.undoLimit = undoLimit;
  }

  public OperationManager(OperationNode operationRoot) {
    this(operationRoot, 256);
  }

  public OperationManager() {
    this(null, 256);
  }

  private void deleteRootOperation() {
    operationCount--;

    if (operationRoot.getNext() == null) {
      operationRoot = null;
      return;
    }

    operationRoot = operationRoot.getNext();
    operationRoot.setPrevious(null);
  }

  public record ActiveOperation(Class<? extends Operation> type, long timestamp) {}

  public Optional<ActiveOperation> getActive() {
    if (active == null) return Optional.empty();
    return Optional.of(
        new ActiveOperation(
            active.getOperation().getClass(), active.getOperation().getTimestamp()));
  }

  /**
   * adds a new operation to the operation list.
   *
   * @param operation operation to add.
   * @see Operation
   */
  public void addOperation(Operation operation) {
    if (active != null && active.getPrevious() == null && !active.getExecuted()) active = null;

    OperationNode node = new OperationNode(active, operation);

    operationCount -= operationsAhead;

    operationCount++;

    if (operationCount > undoLimit) deleteRootOperation();

    if (active == null) {
      operationRoot = node;
      active = operationRoot;
      return;
    }

    active.setNext(node);

    active = node;
  }

  public void redo() {
    if (active == null) return;
    if (active.getNext() == null && active.getExecuted()) return;

    if (active.getExecuted()) active = active.getNext();

    operationsAhead--;

    active.redo();
  }

  public void undo() {
    if (active == null) return;
    if (active.getPrevious() == null && !active.getExecuted()) return;

    active.undo();

    operationsAhead++;

    if (active.getPrevious() != null) active = active.getPrevious();
  }
}
