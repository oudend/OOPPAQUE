package se.chalmers.group7.common.registries;

/**
 * Represents an operation on an object within an execution context. Intended for use with {@link
 * StrategyRegistry}.
 *
 * @param <T> Type of the object acted on.
 * @param <C> Type for execution-context.
 */
@FunctionalInterface
public interface Strategy<T, C> {
  /**
   * Generic execution method.
   *
   * @param t Object being acted on.
   * @param c Execution context.
   */
  void execute(T t, C c);
}
