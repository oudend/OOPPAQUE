package se.chalmers.group7.core.rendering;

import com.raylib.Raylib;
import se.chalmers.group7.core.layers.Layer;

public class Camera {
  private float x;
  private float y;
  private float zoom;

  private int viewportWidth;
  private int viewportHeight;

  public Camera(float x, float y, int viewportWidth, int viewportHeight, float zoom) {
    this.x = x;
    this.y = y;
    this.zoom = zoom;

    this.viewportWidth = viewportWidth;
    this.viewportHeight = viewportHeight;
  }

  public static Camera fromData(CameraData data) {
    return new Camera(data.x(), data.y(), data.viewportWidth(), data.viewportHeight(), data.zoom());
  }

  public CameraData getData() {
    return new CameraData(x, y, viewportWidth, viewportHeight, zoom);
  }

  public int getViewportWidth() {
    return viewportWidth;
  }

  public void setViewportWidth(int viewportWidth) {
    this.viewportWidth = viewportWidth;
  }

  public int getViewportHeight() {
    return viewportHeight;
  }

  public void setViewportHeight(int viewportHeight) {
    this.viewportHeight = viewportHeight;
  }

  public Camera(float x, float y, int viewportWidth, int viewportHeight) {
    this(x, y, viewportWidth, viewportHeight, 1.0f);
  }

  public Camera(int viewportWidth, int viewportHeight) {
    this(0, 0, viewportWidth, viewportHeight, 1);
  }

  public float getX() {
    return x;
  }

  public void setX(float x) {
    this.x = x;
  }

  public float getY() {
    return y;
  }

  public void setY(float y) {
    this.y = y;
  }

  public void zoomAt(float screenX, float screenY, float newZoom) {
    // World position underneath the chosen screen point before zooming.
    float worldX = x + screenX / zoom;
    float worldY = y + screenY / zoom;

    setZoom(newZoom);

    // Update camera position to preserve the world point.
    x = worldX - screenX / zoom;
    y = worldY - screenY / zoom;
  }

  public float getZoom() {
    return zoom;
  }

  public void setZoom(float zoom) {
    this.zoom = Math.max(0.0f, zoom);
  }

  public Raylib.Vector2 screenToWorld(float screenX, float screenY) {
    return new Raylib.Vector2().x(x + screenX / zoom).y(y + screenY / zoom);
  }

  public Raylib.Vector2 worldToScreen(float worldX, float worldY) {
    return new Raylib.Vector2().x((worldX - x) * zoom).y((worldY - y) * zoom);
  }

  public Raylib.Vector2 screenToLayerCoordinates(Layer layer, float screenX, float screenY) {
    Raylib.Vector2 worldPosition = screenToWorld(screenX, screenY);

    return worldToLayerCoordinates(layer, worldPosition.x(), worldPosition.y());
  }

  public static Raylib.Vector2 worldToLayerCoordinates(Layer layer, float worldX, float worldY) {
    // Translate into layer-relative coordinates.
    float dx = worldX - layer.getX() - layer.getWidth() / 2.0f;
    float dy = worldY - layer.getY() - layer.getHeight() / 2.0f;

    // Undo the layer rotation.
    double radians = Math.toRadians(layer.getRotation());

    float cos = (float) Math.cos(radians);
    float sin = (float) Math.sin(radians);

    float localX = dx * cos + dy * sin;
    float localY = -dx * sin + dy * cos;

    // Move origin from center to top-left.
    localX += layer.getWidth() / 2.0f;
    localY += layer.getHeight() / 2.0f;

    // Convert workspace coordinates to texture pixel coordinates.
    //    localX *= layer.getCanvas().getWidth() / (float) layer.getWidth();
    //    localY *= layer.getCanvas().getHeight() / (float) layer.getHeight();

    return new Raylib.Vector2().x(localX).y(localY);
  }

  public static Raylib.Vector2 layerCoordinatesToWorld(Layer layer, float layerX, float layerY) {
    // Convert texture pixel coordinates back to workspace coordinates.
    float localX = layerX; // * (layer.getWidth() / (float) layer.getCanvas().getWidth());
    float localY = layerY; // * (layer.getHeight() / (float) layer.getCanvas().getHeight());

    // Move origin from top-left to center.
    localX -= layer.getWidth() / 2.0f;
    localY -= layer.getHeight() / 2.0f;

    // Re-apply the layer rotation.
    double radians = Math.toRadians(layer.getRotation());

    float cos = (float) Math.cos(radians);
    float sin = (float) Math.sin(radians);

    float dx = localX * cos - localY * sin;
    float dy = localX * sin + localY * cos;

    // Translate back into world coordinates.
    float worldX = dx + layer.getX() + layer.getWidth() / 2.0f;
    float worldY = dy + layer.getY() + layer.getHeight() / 2.0f;

    return new Raylib.Vector2().x(worldX).y(worldY);
  }
}
