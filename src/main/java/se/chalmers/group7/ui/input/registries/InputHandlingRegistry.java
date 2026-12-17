package se.chalmers.group7.ui.input.registries;

import se.chalmers.group7.common.input.Input;
import se.chalmers.group7.common.registries.RecursiveRegistry;
import se.chalmers.group7.ui.layout.block.LayoutBlock;

/**
 * A specialized strategy registry for handling input on layout blocks. Selects input handling
 * strategies based on the runtime type of a {@link LayoutBlock}.
 *
 * @see InputHandlingStrategy
 * @see Input
 */
public class InputHandlingRegistry
    extends RecursiveRegistry<LayoutBlock, InputContext, InputStrategyContext> {
  /**
   * Creates an input handling strategy registry with a named logger.
   *
   * @param name Registry name used to identify its log messages.
   */
  public InputHandlingRegistry(String name) {
    super(name);
  }

  /**
   * {@inheritDoc}
   *
   * @param c The base context.
   * @return Wrapped {@link InputStrategyContext}.
   */
  @Override
  protected InputStrategyContext createContext(InputContext c) {
    return new InputStrategyContext(c, this::dispatch, this::dispatchAs);
  }
}
