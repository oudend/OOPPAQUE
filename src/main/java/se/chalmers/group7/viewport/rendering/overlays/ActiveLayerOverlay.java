package se.chalmers.group7.viewport.rendering.overlays;

import static com.raylib.Colors.BLUE;

import com.raylib.Raylib;
import se.chalmers.group7.graphics.RaylibUtils;
import se.chalmers.group7.viewport.camera.Camera;
import se.chalmers.group7.viewport.layers.Layer;
import se.chalmers.group7.viewport.layers.LayerManager;

public class ActiveLayerOverlay implements ScreenOverlay {
  private LayerManager layerManager;

  /**
   * @param layerManager layer manager to use for rendering.
   * @see LayerManager
   */
  public ActiveLayerOverlay(LayerManager layerManager) {
    this.layerManager = layerManager;
  }

  @Override
  public void render(Camera camera, int screenWidth, int screenHeight) {
    if (layerManager.getActiveLayer().isEmpty()) return;
    Layer layer = layerManager.getActiveLayer().get();

    float zoom = camera.getZoom();

    Raylib.Vector2 screenPosition = camera.worldToScreen(layer.getX(), layer.getY());

    // Layer's dimensions after zooming
    float width = layer.getWidth() * zoom;
    float height = layer.getHeight() * zoom;

    // Rotation pivot: center of the layer, in screen pixels
    Raylib.Vector2 origin = new Raylib.Vector2().x(width / 2.0f).y(height / 2.0f);

    // Destination position is the pivot's screen position
    Raylib.Rectangle destination =
        new Raylib.Rectangle()
            .x(screenPosition.x() + origin.x())
            .y(screenPosition.y() + origin.y())
            .width(width)
            .height(height);

    RaylibUtils.DrawRectangleLinesPro(destination, origin, layer.getRotation(), 2f, BLUE);
  }
}
