package se.chalmers.group7.core.elements.LayoutBlock;

import se.chalmers.group7.core.layout.Bounds;
import se.chalmers.group7.core.registries.layout.LayoutComputeStrategy;
import se.chalmers.group7.core.registries.layout.LayoutStrategyContext;

public class LayoutBlockComputer<T extends LayoutBlock> implements LayoutComputeStrategy<T> {
  @Override
  public void execute(T block, LayoutStrategyContext context) {
    if (context.getContext().fill()) {
      context.getContext().storedBounds().put(block, context.getContext().bounds());
    } else {
      int boundsWidth = 0;
      int boundsHeight = 0;
      if (block.width != 0) {
        boundsWidth = Math.min(block.width, context.getContext().bounds().width());
      }
      if (block.height != 0) {
        boundsHeight = Math.min(block.height, context.getContext().bounds().height());
      }
      Bounds newBounds =
          new Bounds(
              context.getContext().bounds().x(),
              context.getContext().bounds().y(),
              boundsWidth,
              boundsHeight);
      context.getContext().storedBounds().put(block, newBounds);
    }
  }
}
