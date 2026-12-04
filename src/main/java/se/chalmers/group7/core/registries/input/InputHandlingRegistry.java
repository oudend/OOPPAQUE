package se.chalmers.group7.core.registries.input;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.registries.RecursiveRegistry;

/**
 * A specialized strategy registry for handling input on layout blocks. Selects input handling
 * strategies based on the runtime type of a {@link LayoutBlock}.
 *
 * @see InputHandlingStrategy
 * @see Input
 */
public class InputHandlingRegistry extends RecursiveRegistry<LayoutBlock, Input, InputContext> {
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
   * @return Wrapped {@link InputContext}.
   */
  @Override
  protected InputContext createContext(Input c) {
    return new InputContext(c, this::dispatch);
  }
}
