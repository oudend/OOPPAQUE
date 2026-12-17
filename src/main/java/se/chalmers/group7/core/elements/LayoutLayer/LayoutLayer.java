package se.chalmers.group7.core.elements.LayoutLayer;

import static com.raylib.Raylib.*;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;

/**
 * Represents an independently rendered layer containing a root layout block. Each layer has its own
 * position, dimensions, and rendering canvas.
 *
 * @see LayoutLayerRenderer
 * @see LayoutLayerInput
 */
public class LayoutLayer extends LayoutBlock {
  final int xPos;
  final int yPos;

  RenderTexture canvas;
  LayoutBlock root;

  /**
   * Constructs a layout layer with the given root block, position, and dimensions.
   *
   * @param root The root block of the layer.
   * @param xPos The horizontal position of the layer.
   * @param yPos The vertical position of the layer.
   * @param width The width of the layer.
   * @param height The height of the layer.
   */
  public LayoutLayer(LayoutBlock root, int xPos, int yPos, int width, int height) {
    this.width = width;
    this.height = height;
    this.xPos = xPos;
    this.yPos = yPos;

    this.canvas = LoadRenderTexture(width, height);
    this.root = root;
  }

  /**
   * Returns the render texture associated with the layer.
   *
   * @return The rendering canvas.
   */
  RenderTexture getCanvas() {
    return canvas;
  }

  /**
   * Returns the root block of the layer.
   *
   * @return The root block.
   */
  LayoutBlock getRoot() {
    return root;
  }

  @Override
  public void poll() {
    super.poll();
    root.poll();
  }

  /**
   * Returns the horizontal position of the layer.
   *
   * @return The horizontal position.
   */
  public int getXPos() {
    return xPos;
  }

  /**
   * Returns the vertical position of the layer.
   *
   * @return The vertical position.
   */
  public int getYPos() {
    return yPos;
  }
}
