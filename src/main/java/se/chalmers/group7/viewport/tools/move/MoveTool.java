package se.chalmers.group7.viewport.tools.move;

import static com.raylib.Raylib.*;

import com.raylib.Raylib;
import java.util.*;
import se.chalmers.group7.common.input.Input;
import se.chalmers.group7.viewport.alignment.AlignmentGuideRenderer;
import se.chalmers.group7.viewport.camera.Camera;
import se.chalmers.group7.viewport.layers.Layer;
import se.chalmers.group7.viewport.layers.LayerManager;
import se.chalmers.group7.viewport.layers.LayerTransform;
import se.chalmers.group7.viewport.layers.LayerUtils;
import se.chalmers.group7.viewport.operations.LayerTransformOperation;
import se.chalmers.group7.viewport.operations.OperationManager;
import se.chalmers.group7.viewport.rendering.overlays.CompositeScreenOverlay;
import se.chalmers.group7.viewport.rendering.overlays.LayerGuideRenderer;
import se.chalmers.group7.viewport.rendering.overlays.ScreenOverlay;
import se.chalmers.group7.viewport.tools.Tool;
import se.chalmers.group7.viewport.tools.settings.ToolSettings;
import se.chalmers.group7.viewport.workspace.Workspace;

/** tool for transforming layers. */
public class MoveTool implements Tool {
  private enum TransformType {
    MOVE,
    RESIZE,
    ROTATE
  }

  private OperationManager operationManager;
  private final LayerManager layerManager;
  private final Camera camera;

  private int activeLayerIndex = -1;
  private TransformType transformType;
  private LayerTransform initialTransform;

  private final ResizingHelper resizingHelper;
  private final MovingHelper movingHelper;

  private final LayerGuideRenderer guideOverlay;
  private final AlignmentGuideRenderer alignmentOverlay;
  private final CompositeScreenOverlay screenOverlay;

  private boolean snappingEnabled = true;

  public MoveTool(
      Workspace workspace, LayerManager layerManager, OperationManager operationManager) {
    this.layerManager = layerManager;
    this.camera = workspace.getCamera();
    this.operationManager = operationManager;
    this.guideOverlay = new LayerGuideRenderer(this.layerManager);
    this.alignmentOverlay = new AlignmentGuideRenderer();
    this.screenOverlay = new CompositeScreenOverlay(List.of(guideOverlay, alignmentOverlay));

    this.movingHelper = new MovingHelper(workspace);
    this.resizingHelper = new ResizingHelper(workspace);
  }

  private double lastClickTime = 0;
  private int layerSelectionOffset = 0;
  private static final double DOUBLE_CLICK_INTERVAL = 0.3;

  @Override
  public void onInput(Input input) {
    if (input.mouseLeft().down()) {
      double currentTime = Raylib.GetTime();

      boolean doubleClick = currentTime - lastClickTime <= DOUBLE_CLICK_INTERVAL;

      onPointerDown(input.xPos(), input.yPos(), doubleClick);

      lastClickTime = doubleClick ? 0 : currentTime;
    }

    if (input.mouseLeft().released()) {
      onPointerUp();
    }

    if ((input.deltaX() * input.deltaX() + input.deltaY() * input.deltaY()) > input.frameTime()) {
      onPointerMove(input.xPos(), input.yPos());
      layerSelectionOffset = 0;
    }

    snappingEnabled = !input.keys().containsKey(KEY_LEFT_CONTROL);
  }

  public void onPointerDown(int x, int y, boolean doubleClick) {
    Raylib.Vector2 worldVector = camera.screenToWorld(x, y);
    Raylib.Vector2 screenVector = new Raylib.Vector2().x(x).y(y);

    if (layerManager.getActiveLayer().isEmpty()) return;
    Layer activeLayer = layerManager.getActiveLayer().get();

    List<Layer> intersectingLayers =
        LayerUtils.layerIntersection(layerManager.getLayers(), camera, x, y);

    if (!intersectingLayers.isEmpty()) {
      activeLayerIndex = layerManager.getLayers().indexOf(intersectingLayers.getLast());

      if (doubleClick) {
        int[] indices =
            intersectingLayers.stream()
                .mapToInt(layer -> layerManager.getLayers().indexOf(layer))
                .filter(index -> index != layerManager.getActiveLayerIndex())
                .toArray();

        if (indices.length > 0) {
          int currentPosition = intersectingLayers.indexOf(activeLayer);
          activeLayerIndex =
              layerManager
                  .getLayers()
                  .indexOf(
                      intersectingLayers.get((currentPosition + 1) % intersectingLayers.size()));
        }
      } else {
        // retain the active layer if the press also overlaps it.

        LayerUtils.Handle nearestHandle =
            LayerUtils.getNearestHandle(activeLayer, camera, worldVector.x(), worldVector.y());

        Raylib.Vector2 handleScreenCoords =
            camera.worldToScreen(nearestHandle.worldCoords().x(), nearestHandle.worldCoords().y());

        float handleDistance = Raylib.Vector2Distance(handleScreenCoords, screenVector);

        if (LayerUtils.layerIntersects(activeLayer, (int) worldVector.x(), (int) worldVector.y())
            || handleDistance <= 6f) activeLayerIndex = layerManager.getActiveLayerIndex();
      }
    }

    boolean intersection = activeLayerIndex != -1;

    if (!intersection) activeLayerIndex = layerManager.getActiveLayerIndex();

    layerManager.setActiveLayer(activeLayerIndex);

    activeLayer = layerManager.getLayer(activeLayerIndex);

    movingHelper.selectLayer(activeLayer, x, y);

    LayerUtils.Handle nearestHandle =
        LayerUtils.getNearestHandle(activeLayer, camera, worldVector.x(), worldVector.y());

    Raylib.Vector2 handleScreenCoords =
        camera.worldToScreen(nearestHandle.worldCoords().x(), nearestHandle.worldCoords().y());

    float handleDistance = Raylib.Vector2Distance(handleScreenCoords, screenVector);

    if (!intersection && handleDistance > 6f) {
      reset();
      return;
    }

    transformType = TransformType.MOVE;

    if (handleDistance <= 6f) {
      switch (nearestHandle.type()) {
        case ROTATION -> transformType = TransformType.ROTATE;
        case SCALE_CORNER, SCALE_WIDTH, SCALE_HEIGHT -> transformType = TransformType.RESIZE;
      }
    }

    resizingHelper.selectLayer(activeLayer, nearestHandle);

    initialTransform = activeLayer.getLayerTransform();
  }

  public void onPointerMove(int x, int y) {
    if (activeLayerIndex == -1) return;

    if (layerManager.getActiveLayer().isEmpty()) return;
    Layer activeLayer = layerManager.getActiveLayer().get();

    switch (transformType) {
      case MOVE:
        movingHelper.move(x, y, snappingEnabled);
        alignmentOverlay.setLines(movingHelper.getOverlayLines());
        break;
      case RESIZE:
        resizingHelper.resize(camera, layerManager.getLayers(), x, y, snappingEnabled);
        alignmentOverlay.setLines(resizingHelper.getOverlayLines());
        break;
      case ROTATE:
        RotationHelper.rotate(camera, activeLayer, x, y);
        break;
    }
  }

  public void onPointerUp() {
    if (activeLayerIndex == -1) return;

    Layer activeLayer = layerManager.getLayer(activeLayerIndex);

    LayerTransform finalTransform = LayerTransform.from(activeLayer);

    alignmentOverlay.setLines(Collections.emptyList());

    if (!initialTransform.equals(finalTransform)) {
      LayerTransformOperation operation =
          new LayerTransformOperation(activeLayer, initialTransform, finalTransform, true);

      operationManager.addOperation(operation);
    }

    reset();
  }

  @Override
  public ToolSettings getSettings() {
    return new ToolSettings(Collections.emptyList());
  }

  @Override
  public void deactivate() {
    reset();
  }

  private void reset() {
    transformType = null;
    activeLayerIndex = -1;
  }

  @Override
  public void onSelected() {}

  @Override
  public Optional<ScreenOverlay> getScreenOverlay() {
    return Optional.of(screenOverlay);
  }
}
