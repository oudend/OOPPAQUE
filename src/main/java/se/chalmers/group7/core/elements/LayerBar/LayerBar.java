package se.chalmers.group7.core.elements.LayerBar;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.LayerBar.LayerControls.ASwapLayers;
import se.chalmers.group7.core.elements.LayerBar.LayerControls.LayerControls;
import se.chalmers.group7.core.elements.LayerBar.LayerEntry.ASelectLayer;
import se.chalmers.group7.core.elements.LayerBar.LayerEntry.LayerEntry;
import se.chalmers.group7.core.elements.LayerBar.LayerSettings.LayerSettings;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.layers.Layer;
import se.chalmers.group7.core.observer.Observer;
import se.chalmers.group7.core.workspace.Workspace;
import se.chalmers.group7.core.workspace.WorkspaceListener;
import se.chalmers.group7.core.workspace.WorkspaceManager;

public class LayerBar extends BoxBlock implements WorkspaceListener {

  Workspace workspace;

  private final List<LayoutBlock> children = new ArrayList<>();

  private final Observer observer = new Observer();

  /**
   * Constructs an empty box block with the given properties and dimensions.
   *
   * @param width The total width of the block.
   * @param height The total height of the block.
   */
  public LayerBar(WorkspaceManager workspaceManager, int width, int height) {
    super(new BoxProperties().setDirection(Direction.column), width, height);

    this.workspace = workspaceManager.getWorkspace();
    workspaceManager.addListener(this);

    observer.subscribe(() -> workspace.getLayers(), layer -> rebuild());
    // this should listen to draw operations instead...
    observer.subscribe(
        () -> workspace.getActiveOperation().orElse(null), t -> rebuild(), Objects::equals);
    observer.subscribe(
        () -> workspace.getActiveLayer().orElse(null), t -> rebuild(), Objects::equals);

    rebuild();
  }

  public Observer getObserver() {
    return observer;
  }

  private void rebuild() {
    actions.clear();

    for (LayoutBlock child : children) {
      removeChild(child);
    }

    children.clear();

    List<Layer> layers = workspace.getLayers();

    int layerHeight = 32;
    int controlsHeight = 32;

    // Calculate available height for the layers
    int layersHeight = height - controlsHeight;

    // Create the layers container
    BoxBlock layersContainer =
        new BoxBlock(new BoxProperties().setDirection(Direction.column), width, layersHeight);

    if (workspace.getActiveLayer().isPresent()) {
      Layer activeLayer = workspace.getActiveLayer().get();

      LayerSettings settings =
          new LayerSettings(activeLayer.getLayerSettings(), width, layerHeight);

      layersContainer.addChild(settings);

      for (int i = layers.size() - 1; i >= 0; i--) {
        Layer layer = layers.get(i);

        LayerEntry layerEntry = new LayerEntry(layer, width, layerHeight, layer == activeLayer);

        layerEntry.addAction(new ASelectLayer(workspace, i));

        layersContainer.addChild(layerEntry);
      }
    }

    // Add the layers container
    addChild(layersContainer);
    children.add(layersContainer);

    // Add controls at the bottom
    LayerControls controls = new LayerControls(workspace, width, controlsHeight);

    addChild(controls);
    children.add(controls);

    addAction(new ASwapLayers(workspace));
  }

  @Override
  public void onWorkspaceChanged(Workspace oldWorkspace, Workspace newWorkspace) {
    workspace = newWorkspace;
    rebuild();
  }
}
