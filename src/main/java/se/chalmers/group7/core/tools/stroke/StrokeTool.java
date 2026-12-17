package se.chalmers.group7.core.tools.stroke;

import static com.raylib.Raylib.ColorAlpha;

import com.raylib.Raylib;
import java.util.Map;
import java.util.Optional;
import se.chalmers.group7.core.canvas.BlendingMode;
import se.chalmers.group7.core.canvas.Canvas;
import se.chalmers.group7.core.canvas.RaylibCanvas;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.input.InputType;
import se.chalmers.group7.core.layers.Layer;
import se.chalmers.group7.core.layers.LayerManager;
import se.chalmers.group7.core.operations.CanvasDrawOperation;
import se.chalmers.group7.core.operations.Operation;
import se.chalmers.group7.core.operations.OperationManager;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.rendering.LayerPreview;
import se.chalmers.group7.core.rendering.overlays.ScreenOverlay;
import se.chalmers.group7.core.tools.*;

public abstract class StrokeTool implements Tool {
  private final OperationManager operationManager;
  private final LayerManager layerManager;
  private final Camera camera;

  private boolean pointerDown = false;
  protected Canvas strokeCanvas;

  int previousX = 0;
  int previousY = 0;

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
  public void setCursorPosition(int x, int y) {
    overlay.setMousePosition(new Raylib.Vector2().x(x).y(y));
  }

  public void onPointerDown(int x, int y) {
    if (pointerDown) onPointerUp();

    Optional<Layer> activeLayer = layerManager.getActiveLayer();

    if (activeLayer.isEmpty()) return;

    pointerDown = true;
    strokeCanvas = new RaylibCanvas(activeLayer.get().getWidth(), activeLayer.get().getHeight());

    Raylib.Vector2 layerCoords = camera.screenToLayerCoordinates(activeLayer.get(), x, y);
    previousX = (int) layerCoords.x();
    previousY = (int) layerCoords.y();
    drawStroke(previousX, previousY);
  }

  public void onPointerMove(int x, int y) {
    setCursorPosition(x, y);

    if (!pointerDown) return;

    Optional<Layer> activeLayer = layerManager.getActiveLayer();

    if (activeLayer.isEmpty()) return;

    Raylib.Vector2 layerCoords = camera.screenToLayerCoordinates(activeLayer.get(), x, y);

    drawStroke((int) layerCoords.x(), (int) layerCoords.y());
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

  protected void drawStroke(int x, int y) {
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

  void drawLine(int x, int y) {
    float radius = getStrokeParams().size();

    // explicitly uses REPLACE instead of "getBlendingMode()" - otherwise eraser doesn't work
    strokeCanvas.drawCircle(previousX, previousY, radius, getRaylibColor(), BlendingMode.REPLACE);
    strokeCanvas.drawLine(
        previousX, previousY, x, y, radius * 2.0f, getRaylibColor(), BlendingMode.REPLACE);
    strokeCanvas.drawCircle(x, y, radius, getRaylibColor(), BlendingMode.REPLACE);
  }
}
