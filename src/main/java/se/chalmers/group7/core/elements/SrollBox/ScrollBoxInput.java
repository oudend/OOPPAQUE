package se.chalmers.group7.core.elements.SrollBox;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlockInput;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.registries.input.InputStrategyContext;

/**
 * Handles input for {@link ScrollBox}. Handles hit detection similarly to {@link BoxBlockInput},
 * while also taking into account a scroll offset.
 */
public class ScrollBoxInput extends BoxBlockInput<ScrollBox> {

  /**
   * {@inheritDoc} <br>
   * Before passing on the input, the input position is offset by the current scroll offset.
   *
   * @param block {@inheritDoc}
   * @param context {@inheritDoc}
   */
  @Override
  protected void passInputToChild(ScrollBox block, InputStrategyContext context) {
    // Very unsustainable way of offsetting the input position
    // Should probably add a better way of doing this

    Input input = context.getContext();

    int newX =
        block.getProperties().getDirection() == Direction.row
            ? input.xPos() + block.getScrollPosition()
            : input.xPos();
    int newY =
        block.getProperties().getDirection() == Direction.column
            ? input.yPos() + block.getScrollPosition()
            : input.yPos();

    context =
        new InputStrategyContext(
            new Input(
                newX,
                newY,
                input.globalX(),
                input.globalY(),
                input.keyCodes(),
                input.deltaX(),
                input.deltaY(),
                input.mouseLeft(),
                input.mouseRight(),
                input.mouseMiddle()),
            context::executeFromRegistry);
    super.passInputToChild(block, context);
  }
}
