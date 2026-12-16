package se.chalmers.group7.core;

import java.util.ArrayList;
import java.util.List;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.input.InputManager;
import se.chalmers.group7.core.layout.LayoutComputer;
import se.chalmers.group7.core.view.LayoutComposer;

/** A wrapper to manage different UI-layers. */
public class LayoutManager {
  private final LayoutComputer layoutComputer = new LayoutComputer();
  private final LayoutComposer layoutComposer = new LayoutComposer();
  private final InputManager inputManager = new InputManager();
  private final List<LayoutLayer> layers = new ArrayList<>();

  /**
   * Adds a new layer to the UI above all current layers.
   *
   * @param layer The new layer.
   */
  public void addLayer(LayoutLayer layer) {
    layers.add(layer);
  }

  /**
   * Removes a specific layer from the UI.
   *
   * @param layer The layer to remove.
   */
  public void removeLayer(LayoutLayer layer) {
    layers.remove(layer);
  }

  /** Refresh the UI. */
  public void update() {
    layoutComputer.compute(layers);
    layoutComposer.draw(layers, layoutComputer.getStoredBounds());
    inputManager.checkInput(layers, layoutComputer.getStoredBounds());
  }
}
