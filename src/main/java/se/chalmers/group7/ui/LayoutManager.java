package se.chalmers.group7.ui;

import static com.raylib.Raylib.BeginDrawing;
import static com.raylib.Raylib.EndDrawing;

import java.util.ArrayList;
import java.util.List;
import se.chalmers.group7.common.registries.ContextlessRecursiveRegistry;
import se.chalmers.group7.ui.components.box.BoxBlock;
import se.chalmers.group7.ui.components.box.PropagationStrategy;
import se.chalmers.group7.ui.input.InputManager;
import se.chalmers.group7.ui.layout.LayoutComputer;
import se.chalmers.group7.ui.common.block.LayoutBlock;
import se.chalmers.group7.ui.common.block.ObserverStrategy;
import se.chalmers.group7.ui.common.layer.LayerPropagationStrategy;
import se.chalmers.group7.ui.common.layer.LayoutLayer;
import se.chalmers.group7.ui.rendering.LayoutComposer;

/** A wrapper to manage different UI components. */
public class LayoutManager {
  private final LayoutComputer layoutComputer = new LayoutComputer();
  private final LayoutComposer layoutComposer = new LayoutComposer();
  private final InputManager inputManager = new InputManager();
  private final List<LayoutLayer> layers = new ArrayList<>();
  private final ContextlessRecursiveRegistry<LayoutBlock> layoutObservation =
      new ContextlessRecursiveRegistry<>("Layout-Observer");

  public LayoutManager() {
    layoutObservation.register(BoxBlock.class, new PropagationStrategy<>());
    layoutObservation.register(LayoutLayer.class, new LayerPropagationStrategy<>());
    layoutObservation.register(LayoutBlock.class, new ObserverStrategy<>());
  }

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
    BeginDrawing();
    layoutComputer.compute(layers);
    layoutComposer.draw(layers, layoutComputer.getStoredBounds());
    inputManager.checkInput(layers, layoutComputer.getStoredBounds());
    for (LayoutLayer layer : layers) {
      layoutObservation.dispatch(layer);
    }
    EndDrawing();
  }

  /**
   * Sets the debug states for different internal handlers. For example, by it swaps out some
   * standard renderers for debug renderers.
   *
   * @param debugEnable Enables or disables debug states.
   */
  public void setDebug(boolean debugEnable) {
    layoutComposer.setDebug(debugEnable);
    inputManager.setDebug(debugEnable);
    // not implemented
    // inputManager.setDebug(debugEnable);
  }
}
