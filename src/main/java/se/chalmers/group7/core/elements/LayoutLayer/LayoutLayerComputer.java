package se.chalmers.group7.core.elements.LayoutLayer;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlockComputer;
import se.chalmers.group7.core.layout.Bounds;
import se.chalmers.group7.core.registries.layout.LayoutContext;
import se.chalmers.group7.core.registries.layout.LayoutStrategyContext;

public class LayoutLayerComputer<T extends LayoutLayer> extends LayoutBlockComputer<T> {
  @Override
  public void execute(T block, LayoutStrategyContext context) {
    super.execute(block, context);
    Bounds selfBounds = context.getContext().storedBounds().get(block);
    LayoutContext newContext =
        new LayoutContext(
            selfBounds, context.getContext().storedBounds(), context.getContext().fill());
    context.executeFromRegistry(block.root, newContext);
  }
}
