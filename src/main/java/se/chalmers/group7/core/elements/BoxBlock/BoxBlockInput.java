package se.chalmers.group7.core.elements.BoxBlock;

import java.util.List;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlockInput;
import se.chalmers.group7.core.registries.input.InputStrategyContext;

/**
 * Provides the input-handling strategy for {@link BoxBlock} instances.
 *
 * <p>Evaluates the actions associated with the box when input falls within its outer bounds and
 * propagates input to a child block when it falls within its inner bounds.
 *
 * @see LayoutBlockInput
 * @see BoxBlock
 * @see InputStrategyContext
 */
public class BoxBlockInput<T extends BoxBlock> extends LayoutBlockInput<T> {
  /**
   * {@inheritDoc}
   *
   * <p>Evaluates input within its margin. If the block has children, it finds the child at the
   * input position and delegates the input to it.
   *
   * @param block {@inheritDoc}
   * @param context {@inheritDoc}
   */
  @Override
  public void execute(T block, InputStrategyContext context) {
    if (block.isOutsideOuterBounds(context.getContext().xPos(), context.getContext().yPos()))
      return;

    super.execute(block, context);

    if (!block.isInInnerBounds(context.getContext().xPos(), context.getContext().yPos())) return;

    if (block.getChildCount() != 0) {
      passInputToChild(block, context);
    }
  }

  /**
   * Passes on the current input event to the child at the position of the event.
   *
   * @param block The block containing the children.
   * @param context The current input context.
   */
  protected void passInputToChild(T block, InputStrategyContext context) {
    int position = block.getInputPos(context.getContext());
    List<List<Integer>> childPositions = block.getChildPositions();

    int lastChildSize =
        block.getDirection() == Direction.row
            ? block.getChildren().getLast().getWidth()
            : block.getChildren().getLast().getHeight();
    int maxPos =
        childPositions.getLast().get(block.getDirection() == Direction.row ? 0 : 1) + lastChildSize;
    if (position > maxPos) return;

    int resultIndex = findChildIndex(position, childPositions, block.getDirection());

    if (resultIndex != -1) {
      LayoutBlock child = block.getChildAtIndex(resultIndex);
      context.executeFromRegistry(
          child,
          context
              .getContext()
              .enterArea(
                  childPositions.get(resultIndex).get(0)
                      + block.getProperties().getMarginX()
                      + block.getProperties().getPaddingX()
                      + block.getProperties().getBorderSize(),
                  childPositions.get(resultIndex).get(1)
                      + block.getProperties().getMarginY()
                      + block.getProperties().getPaddingY()
                      + block.getProperties().getBorderSize()));
    }
  }

  /**
   * Finds the index of the child-block that the current input event was triggered at.
   *
   * @param position The position of the input event
   * @param childPositions A list of the child-blocks' positions.
   * @param direction The direction that the children expand in.
   * @return If found, the index of the clicked child. Otherwise, -1.
   */
  protected int findChildIndex(
      int position, List<List<Integer>> childPositions, Direction direction) {
    int left = 0;
    int right = childPositions.size() - 1;
    int resultIndex = -1;

    while (left <= right) {
      int middle = left + (right - left) / 2;
      int childPos = childPositions.get(middle).get(direction == Direction.row ? 0 : 1);

      if (childPos <= position) {
        resultIndex = middle;
        left = middle + 1;
      } else {
        right = middle - 1;
      }
    }

    return resultIndex;
  }
}
