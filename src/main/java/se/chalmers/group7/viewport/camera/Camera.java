package se.chalmers.group7.viewport.camera;

import com.raylib.Raylib;
import se.chalmers.group7.viewport.layers.Layer;

/** class for storing position and zoom of the workspace. */
public class Camera {
  private float x;
  private float y;
  private float zoom;

  /**
   * @param x x position of camera.
   * @param y y position of camera.
   * @param zoom zoom of camera.
   */
  public Camera(float x, float y, float zoom) {
    this.x = x;
    this.y = y;
    this.zoom = zoom;
  }

  /**
   * @param x x position of camera.
   * @param y y position of camera.
   */
  public Camera(float x, float y) {
    this(x, y, 1.0f);
  }

  /**
   * creates a camera from the given CameraData.
   *
   * @param data camera data to create camera from.
   * @return camera
   * @see CameraData
   */
  public static Camera fromData(CameraData data) {
    return new Camera(data.x(), data.y(), data.zoom());
  }

  /**
   * @return the data of the camera (coordinates and zoom).
   */
  public CameraData getData() {
    return new CameraData(x, y, zoom);
  }

  public Camera() {
    this(0, 0, 1);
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

  /** resets the camera coordinates and zoom level to defaults. */
  public void reset() {
    this.x = 0;
    this.y = 0;
    this.zoom = 1;
  }

  /**
   * Zooms the camera and modifies its coordinates in order to zoom around a pivot point.
   *
   * @param screenX the screen x
   * @param screenY the screen y
   * @param newZoom the new zoom
   */
  public void zoomAt(float screenX, float screenY, float newZoom) {
    // World position underneath the chosen screen point before zooming.
    float worldX = x + screenX / zoom;
    float worldY = y + screenY / zoom;

    setZoom(newZoom);

    // Update camera position to preserve the world point.
    x = worldX - screenX / zoom;
    y = worldY - screenY / zoom;
  }

  /**
   * Gets the zoom level of the camera.
   *
   * @return the zoom
   */
  public float getZoom() {
    return zoom;
  }

  /**
   * Sets the zoom level of the camera.
   *
   * @param zoom the zoom
   */
  public void setZoom(float zoom) {
    this.zoom = Math.max(0.001f, zoom);
  }

  /**
   * converts given screen coordinates to world coordinates with respect to the camera.
   *
   * @param screenX x position in screen space.
   * @param screenY y position in screen space.
   * @return world space vector.
   */
  public Raylib.Vector2 screenToWorld(float screenX, float screenY) {
    return new Raylib.Vector2().x(x + screenX / zoom).y(y + screenY / zoom);
  }

  /**
   * converts given world coordinates to screen coordinates with respect to the camera.
   *
   * @param worldX x position in world space.
   * @param worldY y position in world space.
   * @return screen space vector.
   */
  public Raylib.Vector2 worldToScreen(float worldX, float worldY) {
    return new Raylib.Vector2().x((worldX - x) * zoom).y((worldY - y) * zoom);
  }

  /**
   * creates a vector with layer coordinates from given screen space coordinates.
   *
   * @param layer layer whose coordinate space to use.
   * @param screenX x position in screen space.
   * @param screenY y position in screen space.
   * @return layer space vector.
   */
  public Raylib.Vector2 screenToLayerCoordinates(Layer layer, float screenX, float screenY) {
    Raylib.Vector2 worldPosition = screenToWorld(screenX, screenY);

    return worldToLayerCoordinates(layer, worldPosition.x(), worldPosition.y());
  }

  /**
   * creates a vector with layer coordinates from given world coordinates.
   *
   * @param layer layer whose coordinate space to use.
   * @param worldX x position in world space.
   * @param worldY y position in world space.
   * @return layer space vector.
   */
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

    // Convert workspace coordinates to canvas pixel coordinates.
    //    localX *= layer.getCanvas().getWidth() / (float) layer.getWidth();
    //    localY *= layer.getCanvas().getHeight() / (float) layer.getHeight();

    return new Raylib.Vector2().x(localX).y(localY);
  }

  /**
   * creates a vector with world coordinates from given layer coordinates.
   *
   * @param layer layer whose coordinate space to use.
   * @param layerX x position in layer space.
   * @param layerY y position in layer space.
   * @return world space vector.
   */
  public static Raylib.Vector2 layerCoordinatesToWorld(Layer layer, float layerX, float layerY) {
    // Convert canvas pixel coordinates back to workspace coordinates.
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
