package se.chalmers.group7.core.layout;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.registries.layout.LayoutComputerRegistry;
import se.chalmers.group7.core.registries.layout.LayoutContext;

public class LayoutComputer {
  private final Map<LayoutBlock, Bounds> storedBounds = new HashMap<>();
  private final LayoutComputerRegistry layoutComputer;

  public LayoutComputer() {
    layoutComputer = new LayoutComputerRegistry("Layout Computer");
    registerDefaultComputers();
  }

  public void compute(List<LayoutLayer> layers) {
    for (LayoutLayer layer : layers) {
      Bounds layerBounds =
          new Bounds(layer.getXPos(), layer.getYPos(), layer.getWidth(), layer.getHeight());
      layoutComputer.dispatch(layer, new LayoutContext(layerBounds, storedBounds));
    }
  }

  private void registerDefaultComputers() {}
}
