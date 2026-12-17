package se.chalmers.group7.viewport.tools.stroke;

import static com.raylib.Raylib.ColorAlpha;

import com.raylib.Raylib;
import java.util.Map;
import java.util.Optional;
import se.chalmers.group7.common.input.Input;
import se.chalmers.group7.common.input.InputType;
import se.chalmers.group7.viewport.camera.Camera;
import se.chalmers.group7.viewport.canvas.BlendingMode;
import se.chalmers.group7.viewport.canvas.Canvas;
import se.chalmers.group7.viewport.canvas.RaylibCanvas;
import se.chalmers.group7.viewport.layers.Layer;
import se.chalmers.group7.viewport.layers.LayerManager;
import se.chalmers.group7.viewport.operations.CanvasDrawOperation;
import se.chalmers.group7.viewport.operations.Operation;
import se.chalmers.group7.viewport.operations.OperationManager;
import se.chalmers.group7.viewport.rendering.LayerPreview;
import se.chalmers.group7.viewport.rendering.overlays.ScreenOverlay;
import se.chalmers.group7.viewport.tools.Tool;

public abstract class StrokeTool implements Tool {
  private final OperationManager operationManager;
  private final LayerManager layerManager;
  private final Camera camera;

  private boolean pointerDown = false;
  protected Canvas strokeCanvas;

  float previousX = 0;
  float previousY = 0;

  StrokePreviewOverlay overlay = new StrokePreviewOverlay(this);

  StrokeTool(OperationManager operationManager, LayerManager layerManager, Camera camera) {
    this.operationManager = operationManager;
    this.layerManager = layerManager;
    this.camera = camera;
  }

  protected abstract StrokeParams getStrokeParams();

  @Override
  public void onInput(Input input) {
    if (input.type() == InputType.previous) return;

    setCursorPosition(input.xPos(), input.yPos());

    if (input.type() != InputType.hold) return;

    if (input.mouseLeft().down()) {
      onPointerDown(input.xPos(), input.yPos());
      if (input.mouseLeft().released()) onPointerUp();
    } else if (input.mouseLeft().released()) {
      onPointerUp();
    } else if (input.mouseLeft().hold()
        && (input.deltaX() * input.deltaX() + input.deltaY() * input.deltaY())
            > input.frameTime()) {
      onPointerMove(input.xPos(), input.yPos());
    }
  }

  /** Updates the cursor preview without drawing or otherwise modifying a stroke. */
  public void setCursorPosition(float x, float y) {
    overlay.setMousePosition(new Raylib.Vector2().x(x).y(y));
  }

  public void onPointerDown(float x, float y) {
    if (pointerDown) onPointerUp();

    Optional<Layer> activeLayer = layerManager.getActiveLayer();

    if (activeLayer.isEmpty()) return;

    pointerDown = true;
    strokeCanvas = new RaylibCanvas(activeLayer.get().getWidth(), activeLayer.get().getHeight());

    Raylib.Vector2 layerCoords = camera.screenToLayerCoordinates(activeLayer.get(), x, y);
    previousX = layerCoords.x();
    previousY = layerCoords.y();
    drawStroke(previousX, previousY);
  }

  public void onPointerMove(float x, float y) {
    setCursorPosition(x, y);

    if (!pointerDown) return;

    Optional<Layer> activeLayer = layerManager.getActiveLayer();

    if (activeLayer.isEmpty()) return;

    Raylib.Vector2 layerCoords = camera.screenToLayerCoordinates(activeLayer.get(), x, y);

    drawStroke(layerCoords.x(), layerCoords.y());
  }

  public void onPointerUp() {
    if (!pointerDown) return;

    Optional<Canvas> activeCanvas = layerManager.getActiveCanvas();

    pointerDown = false;
    if (activeCanvas.isEmpty()) {
      strokeCanvas.clear();
      return;
    }

    Operation operation =
        new CanvasDrawOperation(
            activeCanvas.get(), getStrokeParams().drawBlendMode(), strokeCanvas.getTexture());

    operationManager.addOperation(operation);

    strokeCanvas.clear();
  }

  @Override
  public Optional<Map<Layer, LayerPreview>> getLayerPreview() {
    if (strokeCanvas == null) return Optional.empty();

    if (layerManager.getActiveLayer().isEmpty()) return Optional.empty();

    return Optional.of(
        Map.of(
            layerManager.getActiveLayer().get(),
            new LayerPreview(strokeCanvas.getTexture(), getStrokeParams().drawBlendMode())));
  }

  @Override
  public Optional<ScreenOverlay> getScreenOverlay() {
    return Optional.of(overlay);
  }

  @Override
  public void onSelected() {}

  @Override
  public void deactivate() {
    onPointerUp();
  }

  private Raylib.Color getRaylibColor() {
    return ColorAlpha(getStrokeParams().color(), getStrokeParams().opacity());
  }

  protected void drawStroke(float x, float y) {
    float radius = getStrokeParams().size();

    strokeCanvas.drawCircle(
        previousX, previousY, radius, getRaylibColor(), getStrokeParams().previewBlendMode());
    strokeCanvas.drawLine(
        previousX,
        previousY,
        x,
        y,
        radius * 2.0f,
        getRaylibColor(),
        getStrokeParams().previewBlendMode());
    strokeCanvas.drawCircle(x, y, radius, getRaylibColor(), getStrokeParams().previewBlendMode());

    previousX = x;
    previousY = y;
  }

  void drawLine(float x, float y) {
    float radius = getStrokeParams().size();

    // explicitly uses REPLACE instead of "getBlendingMode()" - otherwise eraser doesn't work
    strokeCanvas.drawCircle(previousX, previousY, radius, getRaylibColor(), BlendingMode.REPLACE);
    strokeCanvas.drawLine(
        previousX, previousY, x, y, radius * 2.0f, getRaylibColor(), BlendingMode.REPLACE);
    strokeCanvas.drawCircle(x, y, radius, getRaylibColor(), BlendingMode.REPLACE);
  }
}
