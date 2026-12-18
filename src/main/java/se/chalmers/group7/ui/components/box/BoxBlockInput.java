package se.chalmers.group7.ui.components.box;

import java.util.List;
import java.util.function.Function;
import se.chalmers.group7.ui.common.block.LayoutBlock;
import se.chalmers.group7.ui.common.block.LayoutBlockInput;
import se.chalmers.group7.ui.input.registries.InputContext;
import se.chalmers.group7.ui.input.registries.InputHandlingStrategy;
import se.chalmers.group7.ui.input.registries.InputStrategyContext;
import se.chalmers.group7.ui.layout.Bounds;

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
    Bounds bounds = block.contentBounds(context.getContext().getStoredBounds());

    if (!bounds.isInside(
        context.getContext().input().clickedX(), context.getContext().input().clickedY())) return;

    context.executeFromRegistry(LayoutBlock.class, block, context.getContext());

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
            ? context.getContext().input().clickedX()
            : context.getContext().input().clickedY();

    int resultIndex =
        findChildIndex(
            position, context.getContext().getStoredBounds(), block.children, block.getDirection());

    if (resultIndex != -1) {
      LayoutBlock child = block.getChildAtIndex(resultIndex);
      Bounds childBounds =
          getOrDefault(context.getContext().getStoredBounds().apply(child), new Bounds());
      if (!childBounds.isInside(
          context.getContext().input().clickedX(), context.getContext().input().clickedY())) return;
      InputContext newContext =
          new InputContext(
              context.getContext().input().enterArea(childBounds.x(), childBounds.y()),
              context.getContext().getStoredBounds());
      context.executeFromRegistry(child, newContext);
    }
  }

  /**
   * Finds the index of the child-block that the current input event was triggered at.
   *
   * @param position The position of the input event
   * @param getStoredBounds a getter for the stored bounds
   * @param children A list of the children to search through
   * @param direction The direction that the children expand in.
   * @return If found, the index of the clicked child. Otherwise, -1.
   */
  protected int findChildIndex(
      int position,
      Function<LayoutBlock, Bounds> getStoredBounds,
      List<LayoutBlock> children,
      Direction direction) {
    int left = 0;
    int right = children.size() - 1;
    int resultIndex = -1;

    while (left <= right) {
      int middle = left + (right - left) / 2;
      Bounds childBounds = getOrDefault(getStoredBounds.apply(children.get(middle)), new Bounds());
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

  private <M> M getOrDefault(M t, M deflt) {
    if (t == null) return deflt;
    return t;
  }
}
