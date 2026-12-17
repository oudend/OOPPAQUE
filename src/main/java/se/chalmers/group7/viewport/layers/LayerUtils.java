package se.chalmers.group7.viewport.layers;

import com.raylib.Raylib;
import java.util.ArrayList;
import java.util.List;
import se.chalmers.group7.viewport.camera.Camera;

/** Utilities for layers. */
public class LayerUtils {
  public enum HandleType {
    ROTATION,
    SCALE_CORNER,
    SCALE_WIDTH,
    SCALE_HEIGHT
  }

  public record Handle(HandleType type, Raylib.Vector2 worldCoords) {}

  public static Handle[] getLayerWorldHandles(Layer layer, Camera camera) {
    float width = layer.getWidth();
    float height = layer.getHeight();

    float halfWidth = width * 0.5f;
    float halfHeight = height * 0.5f;

    Handle[] handles = {
      // Corners
      new Handle(HandleType.SCALE_CORNER, camera.layerCoordinatesToWorld(layer, 0, 0)),
      new Handle(HandleType.SCALE_CORNER, camera.layerCoordinatesToWorld(layer, width, 0)),
      new Handle(HandleType.SCALE_CORNER, camera.layerCoordinatesToWorld(layer, width, height)),
      new Handle(HandleType.SCALE_CORNER, camera.layerCoordinatesToWorld(layer, 0, height)),

      // Edge midpoints
      new Handle(HandleType.SCALE_WIDTH, camera.layerCoordinatesToWorld(layer, 0, halfHeight)),
      new Handle(HandleType.SCALE_WIDTH, camera.layerCoordinatesToWorld(layer, width, halfHeight)),
      new Handle(HandleType.SCALE_HEIGHT, camera.layerCoordinatesToWorld(layer, halfWidth, 0)),
      new Handle(HandleType.SCALE_HEIGHT, camera.layerCoordinatesToWorld(layer, halfWidth, height)),

      // rotation
      new Handle(HandleType.ROTATION, camera.layerCoordinatesToWorld(layer, halfWidth, -80)),
    };

    return handles;
  }

  public static Handle getNearestHandle(Layer layer, Camera camera, float worldX, float worldY) {
    Handle[] handles = getLayerWorldHandles(layer, camera);

    Raylib.Vector2 worldVector = new Raylib.Vector2().x(worldX).y(worldY);

    Float minDistance = null;
    int closestIndex = -1;

    for (int i = 0; i < handles.length; i++) {
      Handle handle = handles[i];

      float handleDistance = Raylib.Vector2Distance(worldVector, handle.worldCoords());

      if (minDistance == null || handleDistance < minDistance) {
        minDistance = handleDistance;
        closestIndex = i;
      }
    }

    return handles[closestIndex];
  }

  public static boolean layerIntersects(Layer layer, int worldX, int worldY) {
    return (worldX >= layer.getX() && worldX <= layer.getX() + layer.getWidth())
        && (worldY >= layer.getY() && worldY <= layer.getY() + layer.getHeight());
  }

  public static List<Layer> layerIntersection(
      List<Layer> layers, Camera camera, int screenX, int screenY) {
    Raylib.Vector2 worldVector = camera.screenToWorld(screenX, screenY);

    List<Layer> list = new ArrayList<>();

    for (int i = 0; i < layers.size(); i++) {
      Layer layer = layers.get(i);

      if (layerIntersects(layer, (int) worldVector.x(), (int) worldVector.y())) {
        list.add(layer);
      }
    }

    return list;
  }

  public record BoundingBox(float x, float y, float width, float height) {}

  public static BoundingBox getBoundingBox(Layer layer) {
    return getBoundingBox(
        layer.getX(), layer.getY(), layer.getWidth(), layer.getHeight(), layer.getRotation());
  }

  public static BoundingBox getBoundingBox(
      float x, float y, float width, float height, float rotation) {
    double angle = Math.toRadians(rotation);

    double cos = Math.abs(Math.cos(angle));
    double sin = Math.abs(Math.sin(angle));

    double boundingWidth = width * cos + height * sin;
    double boundingHeight = width * sin + height * cos;

    double boundingX = x + (width - boundingWidth) / 2.0;
    double boundingY = y + (height - boundingHeight) / 2.0;

    return new BoundingBox(
        (float) boundingX, (float) boundingY, (float) boundingWidth, (float) boundingHeight);
  }
}
