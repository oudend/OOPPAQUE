package se.chalmers.group7.core.registries.input;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.registries.StrategyRegistry;
import se.chalmers.group7.core.ui.controller.Input;

/**
 * A specialized strategy registry for handling input on layout blocks. Selects input handling
 * strategies based on the runtime type of a {@link LayoutBlock}.
 *
 * @see InputHandlingStrategy
 * @see Input
 */
public class InputHandlingRegistry extends StrategyRegistry<LayoutBlock, InputContext> {
  /**
   * Creates an input handling strategy registry with a named logger.
   *
   * @param name Registry name used to identify its log messages.
   */
  public InputHandlingRegistry(String name) {
    super(name);
  }

  public void execute(LayoutBlock block, Input input) {
    this.execute(block, new InputContext(input, this::execute));
  }
}
