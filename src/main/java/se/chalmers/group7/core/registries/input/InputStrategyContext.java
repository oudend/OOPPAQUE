package se.chalmers.group7.core.registries.input;

import java.util.function.BiConsumer;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.registries.RecursiveRegistry;
import se.chalmers.group7.core.registries.RegistryContext;

/**
 * Context used for input handling, supporting recursive dispatches to the rendering registry.
 *
 * @see InputHandlingStrategy
 */
public class InputStrategyContext extends RegistryContext<LayoutBlock, InputContext> {
  /**
   * Wraps an {@link Input} together with a registry dispatcher.
   *
   * @param input The input.
   * @param dispatcher The registry's dispatcher (provided by {@link RecursiveRegistry}).
   */
  public InputStrategyContext(
      InputContext context, BiConsumer<LayoutBlock, InputContext> dispatcher) {
    super(context, dispatcher);
  }
}
