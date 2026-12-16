package se.chalmers.group7.core.elements.SrollBox;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlockComputer;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.layout.Bounds;
import se.chalmers.group7.core.registries.layout.LayoutStrategyContext;

public class ScrollBoxComputer<T extends ScrollBox> extends BoxBlockComputer<T> {
  @Override
  public void execute(T block, LayoutStrategyContext context) {
    super.execute(block, context);
    for (LayoutBlock child : block.getChildren()) {
      Bounds childBounds = context.getContext().storedBounds().get(child);
      childBounds =
          new Bounds(
              block.getProperties().getDirection() == Direction.row
                  ? childBounds.x() - block.getScrollPosition()
                  : childBounds.x(),
              block.getProperties().getDirection() == Direction.row
                  ? childBounds.y()
                  : childBounds.y() - block.getScrollPosition(),
              childBounds.width(),
              childBounds.height());
      context.getContext().storedBounds().put(child, childBounds);
    }
  }
}
