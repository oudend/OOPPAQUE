package se.chalmers.group7.ui.layout;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import se.chalmers.group7.ui.components.box.BoxBlock;
import se.chalmers.group7.ui.components.box.BoxBlockComputer;
import se.chalmers.group7.ui.components.scroll.ScrollBox;
import se.chalmers.group7.ui.components.scroll.ScrollBoxComputer;
import se.chalmers.group7.ui.layout.block.LayoutBlock;
import se.chalmers.group7.ui.layout.block.LayoutBlockComputer;
import se.chalmers.group7.ui.layout.layer.LayoutLayer;
import se.chalmers.group7.ui.layout.layer.LayoutLayerComputer;
import se.chalmers.group7.ui.layout.registries.LayoutComputerRegistry;
import se.chalmers.group7.ui.layout.registries.LayoutContext;

public class LayoutComputer {
  private final Map<LayoutBlock, Bounds> storedBounds = new HashMap<>();
  private final LayoutComputerRegistry layoutComputer;

  public LayoutComputer() {
    layoutComputer = new LayoutComputerRegistry("Layout Computer");
    registerDefaultComputers();
  }

  public void compute(List<LayoutLayer> layers) {
    storedBounds.clear();
    for (LayoutLayer layer : layers) {
      Bounds layerBounds =
          new Bounds(layer.getXPos(), layer.getYPos(), layer.getWidth(), layer.getHeight());
      layoutComputer.dispatch(layer, new LayoutContext(layerBounds, storedBounds, false));
      layoutComputer.dispatch(layer, new LayoutContext(layerBounds, storedBounds, true));
    }
  }

  private void registerDefaultComputers() {
    layoutComputer.register(LayoutBlock.class, new LayoutBlockComputer<>());
    layoutComputer.register(BoxBlock.class, new BoxBlockComputer<>());
    layoutComputer.register(LayoutLayer.class, new LayoutLayerComputer<>());
    layoutComputer.register(ScrollBox.class, new ScrollBoxComputer<>());
  }

  public Map<LayoutBlock, Bounds> getStoredBounds() {
    return storedBounds;
  }
}
