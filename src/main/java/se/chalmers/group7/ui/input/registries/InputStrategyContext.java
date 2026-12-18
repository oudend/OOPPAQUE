package se.chalmers.group7.ui.input.registries;

import java.util.function.BiConsumer;
import se.chalmers.group7.common.input.Input;
import se.chalmers.group7.common.registries.RecursiveRegistry;
import se.chalmers.group7.common.registries.RegistryContext;
import se.chalmers.group7.common.registries.TypedDispatcher;
import se.chalmers.group7.ui.common.block.LayoutBlock;

/**
 * Context used for input handling, supporting recursive dispatches to the rendering registry.
 *
 * @see InputHandlingStrategy
 */
public class InputStrategyContext extends RegistryContext<LayoutBlock, InputContext> {
  /**
   * Wraps an {@link Input} together with a registry dispatcher.
   *
   * @param context The context for the input handling
   * @param dispatcher The registry's dispatcher (provided by {@link RecursiveRegistry}).
   * @param typedDispatcher The registry's dispatcher (provided by {@link RecursiveRegistry}) for
   *     dispatches with specified types.
   */
  public InputStrategyContext(
      InputContext context,
      BiConsumer<LayoutBlock, InputContext> dispatcher,
      TypedDispatcher<LayoutBlock, InputContext> typedDispatcher) {
    super(context, dispatcher, typedDispatcher);
  }
}
