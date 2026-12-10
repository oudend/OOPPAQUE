package se.chalmers.group7.core.elements.BoxBlock;

import java.util.List;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlockInput;
import se.chalmers.group7.core.registries.input.InputContext;

/**
 * Provides the input-handling strategy for {@link BoxBlock} instances.
 *
 * <p>Evaluates the actions associated with the box when input falls within its outer bounds and
 * propagates input to a child block when it falls within its inner bounds.
 *
 * @see LayoutBlockInput
 * @see BoxBlock
 * @see InputContext
 */
public class BoxBlockInput extends LayoutBlockInput<BoxBlock> {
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
  public void execute(BoxBlock block, InputContext context) {
    if (block.isOutsideOuterBounds(context.getContext().xPos(), context.getContext().yPos()))
      return;

    super.execute(block, context);

    if (!block.isInInnerBounds(context.getContext().xPos(), context.getContext().yPos())) return;

    if (block.getChildCount() != 0) {
      int position = block.getInputPos(context.getContext());
      int left = 0;
      int right = block.getChildCount() - 1;
      int resultIndex = -1;

      List<List<Integer>> childPositions = block.getChildPositions();

      while (left <= right) {
        int middle = left + (right - left) / 2;
        int childPos =
            childPositions.get(middle).get(block.getDirection() == Direction.row ? 0 : 1);

        if (childPos <= position) {
          resultIndex = middle;
          left = middle + 1;
        } else {
          right = middle - 1;
        }
      }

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
  }
}
