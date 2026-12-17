package se.chalmers.group7.common.registries;

/**
 * A contextless {@link RecursiveRegistry}.
 *
 * @param <T>
 */
public class ContextlessRecursiveRegistry<T>
    extends RecursiveRegistry<T, Void, ContextlessRegistryContext<T>> {
  /**
   * Creates a contextless strategy registry with a named logger.
   *
   * @param name Registry name used to identify its log messages.
   */
  public ContextlessRecursiveRegistry(String name) {
    super(name);
    setDefaultStrategy(new NoOpStrategy<>());
  }

  /**
   * Wraps this registry's dispatcher into a {@link ContextlessRegistryContext}.
   *
   * @param c The base context (null for {@link ContextlessRecursiveRegistry}).
   * @return A {@link ContextlessRegistryContext} containing this registry's dispatcher.
   */
  @Override
  protected ContextlessRegistryContext<T> createContext(Void c) {
    return new ContextlessRegistryContext<T>(this::dispatch, this::dispatchAs);
  }

  /**
   * Executes a strategy corresponding to the runtime type of the given object.
   *
   * @param t The object to act upon.
   */
  public void dispatch(T t) {
    super.dispatch(t, null);
  }
}
