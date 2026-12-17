package se.chalmers.group7.viewport.tools;

import static com.raylib.Raylib.UpdateTexture;

import com.raylib.Colors;
import com.raylib.Raylib;
import java.util.ArrayDeque;
import java.util.List;
import org.bytedeco.javacpp.BytePointer;
import se.chalmers.group7.common.input.Input;
import se.chalmers.group7.viewport.camera.Camera;
import se.chalmers.group7.viewport.canvas.BlendingMode;
import se.chalmers.group7.viewport.canvas.Canvas;
import se.chalmers.group7.viewport.canvas.RaylibCanvas;
import se.chalmers.group7.viewport.layers.Layer;
import se.chalmers.group7.viewport.layers.LayerManager;
import se.chalmers.group7.viewport.operations.CanvasDrawOperation;
import se.chalmers.group7.viewport.operations.Operation;
import se.chalmers.group7.viewport.operations.OperationManager;
import se.chalmers.group7.viewport.tools.settings.BoundedFloatSetting;
import se.chalmers.group7.viewport.tools.settings.GenericSetting;
import se.chalmers.group7.viewport.tools.settings.ToolSettings;
import se.chalmers.group7.viewport.tools.stroke.CommonStrokeSettings;

public class PaintBucket implements Tool {
  private final OperationManager operationManager;
  private final LayerManager layerManager;
  private final Camera camera;

  ToolSettings settings =
      new ToolSettings(
          List.of(
              new GenericSetting<>(CommonStrokeSettings.COLOR, Colors.BLACK),
              new BoundedFloatSetting(CommonStrokeSettings.OPACITY, 1f, 0f, 1f)));

  public PaintBucket(OperationManager operationManager, LayerManager layerManager, Camera camera) {
    this.operationManager = operationManager;
    this.layerManager = layerManager;
    this.camera = camera;
  }

  @Override
  public void onInput(Input input) {
    if (input.mouseLeft().down()) {
      onPointerDown(input.xPos(), input.yPos());
    }
  }

  public void onPointerDown(int x, int y) {
    if (layerManager.getActiveLayer().isEmpty()) return;
    if (layerManager.getActiveCanvas().isEmpty()) return;

    Layer activeLayer = layerManager.getActiveLayer().get();
    Raylib.Vector2 layerCoords = camera.screenToLayerCoordinates(activeLayer, x, y);
    Canvas canvas = layerManager.getActiveCanvas().get();

    int canvasWidth = canvas.getWidth();
    int canvasHeight = canvas.getHeight();

    int startX = (int) layerCoords.x();
    int startY = (canvasHeight - 1) - (int) layerCoords.y();

    // prevents the program from crashing when clicking outside the layer
    if (startX < 0 || startX >= canvasWidth || startY < 0 || startY >= canvasHeight) {
      return;
    }

    byte[] filledPixels =
        floodFill(
            canvas.readPixels(),
            canvasWidth,
            canvasHeight,
            startX,
            startY,
            settings.getSettingValue(CommonStrokeSettings.COLOR),
            settings.getSettingValue(CommonStrokeSettings.OPACITY));

    // create a new canvas with the filled pixels, and apply the operation
    Canvas fillCanvas = new RaylibCanvas(canvasWidth, canvasHeight);
    try (BytePointer ptr = new BytePointer(filledPixels)) {
      UpdateTexture(fillCanvas.getTexture(), ptr);
    }

    Operation operation =
        new CanvasDrawOperation(canvas, BlendingMode.NORMAL, fillCanvas.getTexture());
    operationManager.addOperation(operation);
  }

  private byte[] floodFill(
      byte[] pixels,
      int canvasWidth,
      int canvasHeight,
      int startX,
      int startY,
      Raylib.Color fillColor,
      float opacity) {

    byte[] result = new byte[pixels.length];
    boolean[] isColored = new boolean[canvasWidth * canvasHeight];
    int startPixel = startX + (startY * canvasWidth);

    // BFS with a queue
    ArrayDeque<Integer> queue = new ArrayDeque<>();
    isColored[startPixel] = true;
    queue.addLast(startPixel);

    while (!queue.isEmpty()) {
      int currentPixel = queue.poll();

      result[currentPixel * 4] = fillColor.r();
      result[currentPixel * 4 + 1] = fillColor.g();
      result[currentPixel * 4 + 2] = fillColor.b();
      result[currentPixel * 4 + 3] = (byte) Math.round(opacity * 255);

      // add the neighbouring pixels that should be colored and are not already queued
      int x = currentPixel % canvasWidth;
      int y = Math.floorDiv(currentPixel, canvasWidth);
      if (x + 1 < canvasWidth)
        enqueue(queue, pixels, isColored, currentPixel + 1, startPixel); // right
      if (x - 1 >= 0) enqueue(queue, pixels, isColored, currentPixel - 1, startPixel); // left
      if (y + 1 < canvasHeight)
        enqueue(queue, pixels, isColored, currentPixel + canvasWidth, startPixel); // down
      if (y - 1 >= 0)
        enqueue(queue, pixels, isColored, currentPixel - canvasWidth, startPixel); // up
    }
    return result;
  }

  // marks the pixel when it is queued, so that it is never queued twice
  private static void enqueue(
      ArrayDeque<Integer> queue, byte[] pixels, boolean[] isColored, int pixel, int startPixel) {
    if (shouldBeColored(pixels, isColored, pixel, startPixel)) {
      isColored[pixel] = true;
      queue.addLast(pixel);
    }
  }

  // returns true for unfilled pixels that should be colored
  private static boolean shouldBeColored(
      byte[] pixels, boolean[] isColored, int currentPixel, int startPixel) {
    if (!isColored[currentPixel]) {
      // if currentPixel has the same color as startPixel, it should be colored too -> return true
      if (pixels[currentPixel * 4] == pixels[startPixel * 4]
          && pixels[currentPixel * 4 + 1] == pixels[startPixel * 4 + 1]
          && pixels[currentPixel * 4 + 2] == pixels[startPixel * 4 + 2]
          && pixels[currentPixel * 4 + 3] == pixels[startPixel * 4 + 3]) {
        return true;
      }
    }
    return false;
  }

  @Override
  public ToolSettings getSettings() {
    return settings;
  }

  @Override
  public void onSelected() {}

  @Override
  public void deactivate() {}
}
