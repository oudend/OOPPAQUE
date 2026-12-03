package se.chalmers.group7.core;

import java.util.ArrayList;
import java.util.List;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.input.InputManager;
import se.chalmers.group7.core.view.LayoutComposer;

public class LayoutManager {
  private final LayoutComposer layoutComposer = new LayoutComposer();
  private final InputManager inputManager = new InputManager();
  private final List<LayoutLayer> layers = new ArrayList<>();

  public void addLayer(LayoutLayer layer) {
    layers.add(layer);
  }

  public void removeLayer(LayoutLayer layer) {
    layers.remove(layer);
  }

  public void update() {
    layoutComposer.draw(layers);
    inputManager.evaluateInput(layers);
  }
}
