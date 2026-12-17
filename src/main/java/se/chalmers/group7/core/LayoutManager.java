package se.chalmers.group7.core;

import static com.raylib.Raylib.BeginDrawing;
import static com.raylib.Raylib.EndDrawing;

import java.util.ArrayList;
import java.util.List;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.PropagationStrategy;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.elements.LayoutLayer.LayerPropagationStrategy;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.elements.ToolButton.ToolButton;
import se.chalmers.group7.core.elements.ToolButton.ToolButtonObserver;
import se.chalmers.group7.core.input.InputManager;
import se.chalmers.group7.core.layout.LayoutComputer;
import se.chalmers.group7.core.registries.ContextlessRecursiveRegistry;
import se.chalmers.group7.core.view.LayoutComposer;

/** A wrapper to manage different UI-layers. */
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
    layoutObservation.register(ToolButton.class, new ToolButtonObserver());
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
