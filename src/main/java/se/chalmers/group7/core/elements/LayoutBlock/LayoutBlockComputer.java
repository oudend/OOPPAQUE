package se.chalmers.group7.core.elements.LayoutBlock;

import se.chalmers.group7.core.registries.layout.LayoutComputeStrategy;
import se.chalmers.group7.core.registries.layout.LayoutRegistryContext;

public class LayoutBlockComputer<T extends LayoutBlock> implements LayoutComputeStrategy<T> {
  @Override
  public void execute(T block, LayoutRegistryContext context) {
    if (context.getContext().fill()) {
      context.getContext().storedBounds().put(block, context.getContext().bounds());
    } else {
      int boundsWidth;
      int boundsHeight;
      if (block.width != 0) {
        boundsWidth = Math.min(block.width, context.getContext().bounds().width());
      }
      if (block.height != 0) {
        boundsHeight = Math.min(block.height, context.getContext().bounds().height());
      }
    }
  }
}
