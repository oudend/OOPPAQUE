package se.chalmers.group7.core.elements.LayoutBlock;

import static com.raylib.Raylib.*;

import se.chalmers.group7.core.input.Action;
import se.chalmers.group7.core.registries.input.InputHandlingStrategy;
import se.chalmers.group7.core.registries.input.InputStrategyContext;

/**
 * Provides the default input-handling strategy for layout blocks.
 *
 * <p>Evaluates the actions associated with a block using the current input state. Specialized
 * strategies may extend this class to provide additional input-handling behaviour while retaining
 * the default action evaluation.
 *
 * @param <T> The type of layout block handled by this strategy.
 * @see LayoutBlock
 * @see Action
 */
public class LayoutBlockInput<T extends LayoutBlock> implements InputHandlingStrategy<T> {
  /**
   * Evaluates all registered actions of the given block in registration order.
   *
   * @param block The block whose actions to evaluate.
   * @param context The context containing the current input state.
   */
  @Override
  public void execute(T block, InputStrategyContext context) {
    for (Action a : block.getActions()) {
      a.executeAction(context.getContext().input());
    }
  }
}
