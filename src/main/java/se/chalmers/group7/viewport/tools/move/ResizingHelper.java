package se.chalmers.group7.viewport.tools.move;

import static se.chalmers.group7.viewport.tools.move.ResizingUtils.snapPointToLayerLines;

import com.raylib.Raylib;
import java.util.ArrayList;
import java.util.List;
import se.chalmers.group7.viewport.alignment.AlignmentLine;
import se.chalmers.group7.viewport.camera.Camera;
import se.chalmers.group7.viewport.layers.Layer;
import se.chalmers.group7.viewport.layers.LayerTransform;
import se.chalmers.group7.viewport.layers.LayerUtils;
import se.chalmers.group7.viewport.workspace.Workspace;

/** helper for resizing of layers. */
class ResizingHelper {
  private LayerTransform initialTransform;
  private LayerUtils.Handle activeHandle;
  private Workspace workspace;
  private Layer activeLayer;

  private List<AlignmentLine> overlayLines = new ArrayList<>();

  public ResizingHelper(Workspace workspace) {
    this.workspace = workspace;
  }

  void selectLayer(Layer layer, LayerUtils.Handle handle) {
    activeLayer = layer;
    activeHandle = handle;
    initialTransform = activeLayer.getLayerTransform();
  }

  void resize(Camera camera, List<Layer> layers, int x, int y, boolean snappingEnabled) {
    overlayLines.clear();

    Raylib.Vector2 mouseWorld = camera.screenToWorld(x, y);

    if (snappingEnabled)
      mouseWorld =
          snapPointToLayerLines(
              workspace,
              camera,
              layers.stream().filter(l -> l != activeLayer).toList(),
              overlayLines,
              mouseWorld,
              10f);

    ResizingUtils.resizeLayer(
        camera, activeLayer, layers, initialTransform, activeHandle, mouseWorld);
  }

  List<AlignmentLine> getOverlayLines() {
    return overlayLines;
  }
}
