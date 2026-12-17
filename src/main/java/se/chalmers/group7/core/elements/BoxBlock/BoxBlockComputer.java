package se.chalmers.group7.core.elements.BoxBlock;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.layout.Bounds;
import se.chalmers.group7.core.registries.layout.LayoutComputeStrategy;
import se.chalmers.group7.core.registries.layout.LayoutContext;
import se.chalmers.group7.core.registries.layout.LayoutStrategyContext;

public class BoxBlockComputer<T extends BoxBlock> implements LayoutComputeStrategy<T> {

  @Override
  public void execute(T block, LayoutStrategyContext context) {
    context.executeFromRegistry(LayoutBlock.class, block, context.getContext());

    Bounds bounds = context.getContext().storedBounds().get(block);
    Bounds innerBounds = calculateInnerBounds(block, bounds);
    Bounds childBounds = calculateChildLayoutBounds(block, innerBounds);

    if (context.getContext().fill()) {
      positionChildren(block, childBounds, context);
    } else {
      measureChildren(block, childBounds, context);
    }
  }

  protected void measureChildren(T block, Bounds availableBounds, LayoutStrategyContext context) {
    boolean isRow = block.getDirection() == Direction.row;
    boolean allowOverflow = block.getProperties().isOverflowAllowed();

    int position = isRow ? availableBounds.x() : availableBounds.y();
    int remainingSize = isRow ? availableBounds.width() : availableBounds.height();

    for (LayoutBlock child : block.getChildren()) {
      int requestedSize = isRow ? child.getWidth() : child.getHeight();

      int availableSize = allowOverflow ? Math.max(remainingSize, requestedSize) : remainingSize;

      Bounds childAvailableBounds =
          new Bounds(
              isRow ? position : availableBounds.x(),
              isRow ? availableBounds.y() : position,
              isRow ? availableSize : availableBounds.width(),
              isRow ? availableBounds.height() : availableSize);

      context.executeFromRegistry(
          child,
          new LayoutContext(childAvailableBounds, context.getContext().storedBounds(), false));

      Bounds childBounds = context.getContext().storedBounds().get(child);
      int childSize = isRow ? childBounds.width() : childBounds.height();

      position += childSize;
      remainingSize = Math.max(0, remainingSize - childSize);
    }
  }

  protected void positionChildren(T block, Bounds availableBounds, LayoutStrategyContext context) {

    boolean isRow = block.getDirection() == Direction.row;
    int position = isRow ? availableBounds.x() : availableBounds.y();

    for (LayoutBlock child : block.getChildren()) {
      Bounds childBounds = context.getContext().storedBounds().get(child);

      Bounds newBounds =
          new Bounds(
              isRow ? position : availableBounds.x(),
              isRow ? availableBounds.y() : position,
              childBounds.width(),
              childBounds.height());

      context.executeFromRegistry(
          child, new LayoutContext(newBounds, context.getContext().storedBounds(), true));

      position += isRow ? newBounds.width() : newBounds.height();
    }
  }

  protected Bounds calculateInnerBounds(T block, Bounds bounds) {
    int insetX =
        block.getProperties().getMarginX()
            + block.getProperties().getBorderSize()
            + block.getProperties().getPaddingX();

    int insetY =
        block.getProperties().getMarginY()
            + block.getProperties().getBorderSize()
            + block.getProperties().getPaddingY();

    return new Bounds(
        bounds.x() + insetX,
        bounds.y() + insetY,
        Math.max(0, bounds.width() - 2 * insetX),
        Math.max(0, bounds.height() - 2 * insetY));
  }

  protected Bounds calculateChildLayoutBounds(T block, Bounds innerBounds) {
    return innerBounds;
  }
}
