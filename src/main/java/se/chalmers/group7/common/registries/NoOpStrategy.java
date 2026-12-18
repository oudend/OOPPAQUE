package se.chalmers.group7.common.registries;

/**
 * A strategy that intentionally does nothing.
 *
 * @param <T> The type of object handled by the strategy.
 * @param <C> The type of execution context.
 */
public class NoOpStrategy<T, C> implements Strategy<T, C> {
  /** Does nothing. */
  @Override
  public void execute(T t, C c) {}
}
