package se.chalmers.group7.common.registries;

import java.util.function.BiConsumer;

/**
 * A context wrapper used in {@link RecursiveRegistry} to allow for recursive dispatches to the same
 * registry.
 *
 * @param <T> The base types of the objects used by the registry.
 * @param <C> The type of context needed for the registry's strategies.
 */
public class RegistryContext<T, C> {
  protected final C context;
  protected final BiConsumer<T, C> dispatcher;
  protected final TypedDispatcher<T, C> typedDispatcher;

  protected RegistryContext(
      C c, BiConsumer<T, C> dispatcher, TypedDispatcher<T, C> typedDispatcher) {
    this.context = c;
    this.dispatcher = dispatcher;
    this.typedDispatcher = typedDispatcher;
  }

  /**
   * Performs a recursive call to the same registry that initially executed the current call.
   *
   * @param t The object to execute on.
   * @param c The execution-context.
   */
  public void executeFromRegistry(T t, C c) {
    dispatcher.accept(t, c);
  }

  public <M extends T> void executeFromRegistry(Class<M> type, M m, C c) {
    typedDispatcher.dispatch(type, m, c);
  }

  /**
   * Gets the internal base execution context.
   *
   * @return The execution context for the current call.
   */
  public C getContext() {
    return context;
  }
}
