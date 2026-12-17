package se.chalmers.group7.common.registries;

import java.util.function.BiConsumer;

/**
 * Context wrapper used by {@link ContextlessRecursiveRegistry}.
 *
 * @param <T> The type of the object traversed for observation.
 */
public class ContextlessRegistryContext<T> extends RegistryContext<T, Void> {
  /**
   * Wraps a dispatcher into a context.
   *
   * @param dispatcher The registry's dispatcher (provided by {@link RecursiveRegistry}).
   */
  public ContextlessRegistryContext(
      BiConsumer<T, Void> dispatcher, TypedDispatcher<T, Void> typedDispatcher) {
    super(null, dispatcher, typedDispatcher);
  }

  /**
   * Performs a recursive call to the same registry that initially executed the current call.
   *
   * @param t The object to execute on.
   */
  public void executeFromRegistry(T t) {
    executeFromRegistry(t, null);
  }
}
