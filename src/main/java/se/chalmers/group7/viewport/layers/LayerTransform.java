package se.chalmers.group7.viewport.layers;

/**
 * class for storing the transform of a layer.
 *
 * @param x x position of layer.
 * @param y y position of layer.
 * @param width width of layer.
 * @param height height of layer.
 * @param rotation rotation of layer.
 */
public record LayerTransform(int x, int y, int width, int height, float rotation) {
  public static LayerTransform from(Layer layer) {
    return new LayerTransform(
        layer.getX(), layer.getY(), layer.getWidth(), layer.getHeight(), layer.getRotation());
  }
}
