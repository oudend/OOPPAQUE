package se.chalmers.group7.core.elements.BoxBlock;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlockComputer;
import se.chalmers.group7.core.layout.Bounds;
import se.chalmers.group7.core.registries.layout.LayoutContext;
import se.chalmers.group7.core.registries.layout.LayoutStrategyContext;

public class BoxBlockComputer<T extends BoxBlock> extends LayoutBlockComputer<T> {
  @Override
  public void execute(T block, LayoutStrategyContext context) {
    Bounds innerBounds = callculateInnerBounds(block, context.getContext());

    if (context.getContext().fill()) {
      int size = block.getDirection() == Direction.row ? innerBounds.width() : innerBounds.height();
      int emptySize = size;
      int fillAreas = 0;
      for (LayoutBlock child : block.children) {
        Bounds childBounds = context.getContext().storedBounds().get(child);
        int childSize =
            block.getDirection() == Direction.row ? childBounds.width() : childBounds.height();
        emptySize -= childSize;
        if (childSize == 0) {
          fillAreas++;
        }
      }
      int position = block.getDirection() == Direction.row ? innerBounds.x() : innerBounds.y();
      position += emptySize;
      for (LayoutBlock child : block.children) {
        Bounds childBounds = context.getContext().storedBounds().get(child);
        Bounds newBounds =
            new Bounds(
                block.getDirection() == Direction.row ? position : childBounds.x(),
                block.getDirection() == Direction.row ? childBounds.y() : position,
                childBounds.width(),
                childBounds.height());
        context.getContext().storedBounds().put(child, newBounds);
        position += block.getDirection() == Direction.row ? newBounds.width() : newBounds.height();
      }
    } else {
      for (LayoutBlock child : block.children) {
        LayoutContext newContext =
            new LayoutContext(
                innerBounds, context.getContext().storedBounds(), context.getContext().fill());
        context.executeFromRegistry(child, newContext);
        innerBounds = innerBounds.cut(context.getContext().storedBounds().get(child));
      }

      LayoutStrategyContext newContext =
          new LayoutStrategyContext(
              new LayoutContext(
                  new Bounds(
                      context.getContext().bounds().x() + block.getProperties().getMarginX(),
                      context.getContext().bounds().y() + block.getProperties().getMarginY(),
                      context.getContext().bounds().width()
                          - 2 * block.getProperties().getMarginX(),
                      context.getContext().bounds().height()
                          - 2 * block.getProperties().getMarginY()),
                  context.getContext().storedBounds(),
                  context.getContext().fill()),
              context::executeFromRegistry);
      super.execute(block, newContext);
    }
  }

  private Bounds callculateInnerBounds(T block, LayoutContext context) {
    if (context.fill()) {
      return new Bounds(
          context.bounds().x()
              + block.getProperties().getMarginX()
              + block.getProperties().getBorderSize()
              + block.getProperties().getPaddingX(),
          context.bounds().y()
              + block.getProperties().getMarginY()
              + block.getProperties().getBorderSize()
              + block.getProperties().getPaddingY(),
          Math.max(
              0,
              Math.max(block.getWidth(), context.bounds().width())
                  - 2
                      * (block.getProperties().getMarginX()
                          + block.getProperties().getBorderSize()
                          + block.getProperties().getPaddingX())),
          Math.max(
              0,
              Math.max(block.getHeight(), context.bounds().height())
                  - 2
                      * (block.getProperties().getMarginY()
                          + block.getProperties().getBorderSize()
                          + block.getProperties().getPaddingY())));
    } else {
      return new Bounds(
          context.bounds().x()
              + block.getProperties().getMarginX()
              + block.getProperties().getBorderSize()
              + block.getProperties().getPaddingX(),
          context.bounds().y()
              + block.getProperties().getMarginY()
              + block.getProperties().getBorderSize()
              + block.getProperties().getPaddingY(),
          Math.max(
              0,
              Math.min(block.getWidth(), context.bounds().width())
                  - 2
                      * (block.getProperties().getMarginX()
                          + block.getProperties().getBorderSize()
                          + block.getProperties().getPaddingX())),
          Math.max(
              0,
              Math.min(block.getHeight(), context.bounds().height())
                  - 2
                      * (block.getProperties().getMarginY()
                          + block.getProperties().getBorderSize()
                          + block.getProperties().getPaddingY())));
    }
  }
}
