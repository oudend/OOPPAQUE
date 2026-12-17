package se.chalmers.group7.core.elements.BoxBlock;

import java.util.List;
import java.util.Map;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlockInput;
import se.chalmers.group7.core.layout.Bounds;
import se.chalmers.group7.core.registries.input.InputContext;
import se.chalmers.group7.core.registries.input.InputHandlingStrategy;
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
public class BoxBlockInput<T extends BoxBlock> implements InputHandlingStrategy<T> {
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
    Bounds bounds = block.contentBounds(context.getContext().storedBounds());

    if (!bounds.isInside(
        context.getContext().input().globalX(), context.getContext().input().globalY())) return;

    context.executeFromRegistry(LayoutBlock.class, block, context.getContext());

    if (!block.isInInnerBounds(
        context.getContext().input().globalX(), context.getContext().input().globalY())) return;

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
    int position =
        block.getDirection() == Direction.row
            ? context.getContext().input().globalX()
            : context.getContext().input().globalY();

    int resultIndex =
        findChildIndex(
            position, context.getContext().storedBounds(), block.children, block.getDirection());

    if (resultIndex != -1) {
      LayoutBlock child = block.getChildAtIndex(resultIndex);
      Bounds childBounds = context.getContext().storedBounds().get(child);
      if (!childBounds.isInside(
          context.getContext().input().globalX(), context.getContext().input().globalY())) return;
      InputContext newContext =
          new InputContext(
              context.getContext().input().enterArea(childBounds.x(), childBounds.y()),
              context.getContext().storedBounds());
      context.executeFromRegistry(child, newContext);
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
      int position,
      Map<LayoutBlock, Bounds> storedBounds,
      List<LayoutBlock> children,
      Direction direction) {
    int left = 0;
    int right = children.size() - 1;
    int resultIndex = -1;

    while (left <= right) {
      int middle = left + (right - left) / 2;
      Bounds childBounds = storedBounds.get(children.get(middle));
      int childPos = direction == Direction.row ? childBounds.x() : childBounds.y();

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
