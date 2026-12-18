package se.chalmers.group7.common.registries;

/**
 * A {@link StrategyRegistry} with extended recursive capabilities.
 *
 * @param <T> The base type of the objects used with the registry.
 * @param <C> The type of the context needed for the registry's strategies.
 * @param <R> A {@link RegistryContext} that uses {@code T} and {@code C} as its type-parameters.
 */
public abstract class RecursiveRegistry<T, C, R extends RegistryContext<T, C>>
    extends StrategyRegistry<T, R> {
  /**
   * Initializes a strategy registry with recursive capabilities and a named logger.
   *
   * @param name The name used in error and warning logs.
   */
  public RecursiveRegistry(String name) {
    super(name);
  }

  /**
   * Wraps the base context inside a {@link RegistryContext} that supports recursive dispatching.
   *
   * @param c The base context.
   * @return The wrapped context.
   */
  protected abstract R createContext(C c);

  /**
   * Creates a registry context and executes the strategy corresponding to the runtime type of the
   * given object.
   *
   * @param t The object to act upon.
   * @param c The base execution context.
   */
  public void dispatch(T t, C c) {
    this.execute(t, createContext(c));
  }

  /**
   * Creates a registry context and executes the strategy corresponding to a supertype of the
   * runtime type of the given object.
   *
   * @param type The class-object for the supertype of the runtime object
   * @param m The object to act upon.
   * @param c The base execution context.
   * @param <M> The supertype of the runtime object
   */
  public <M extends T> void dispatchAs(Class<M> type, M m, C c) {
    this.execute(type, m, createContext(c));
  }
}
