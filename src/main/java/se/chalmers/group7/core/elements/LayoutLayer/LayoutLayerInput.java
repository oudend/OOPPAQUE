package se.chalmers.group7.core.elements.LayoutLayer;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlockInput;
import se.chalmers.group7.core.registries.input.InputContext;

public class LayoutLayerInput extends LayoutBlockInput<LayoutLayer> {
  @Override
  public void execute(LayoutLayer layer, InputContext context) {
    super.execute(layer, context);
    context.executeFromRegistry(layer.getRoot(), context.getContext());
  }
}
