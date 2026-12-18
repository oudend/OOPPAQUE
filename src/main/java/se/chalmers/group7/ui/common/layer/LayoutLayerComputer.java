package se.chalmers.group7.ui.common.layer;

import se.chalmers.group7.ui.common.block.LayoutBlockComputer;
import se.chalmers.group7.ui.layout.Bounds;
import se.chalmers.group7.ui.layout.registries.LayoutContext;
import se.chalmers.group7.ui.layout.registries.LayoutStrategyContext;

public class LayoutLayerComputer<T extends LayoutLayer> extends LayoutBlockComputer<T> {
  @Override
  public void execute(T layer, LayoutStrategyContext context) {
    super.execute(layer, context);
    Bounds selfBounds = context.getContext().storedBounds().get(layer);
    LayoutContext newContext =
        new LayoutContext(
            selfBounds, context.getContext().storedBounds(), context.getContext().fill());
    context.executeFromRegistry(layer.root, newContext);
  }
}
