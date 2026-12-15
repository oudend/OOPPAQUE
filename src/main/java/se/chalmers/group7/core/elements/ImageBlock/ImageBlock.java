package se.chalmers.group7.core.elements.ImageBlock;

import com.raylib.Raylib;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;

/**
 * Represents an image displayed within a layout.
 *
 * @see ImageBlockRenderer
 */
public class ImageBlock extends LayoutBlock {

  Raylib.Texture texture;
  Raylib.Rectangle source;
  BoxProperties boxProperties;

  /**
   * Constructs an image block with the given image, properties, and dimensions.
   *
   * @param image The image to display.
   * @param properties The box properties associated with the image.
   * @param width The total width of the block.
   * @param height The total height of the block.
   */
  public ImageBlock(Raylib.Image image, BoxProperties properties, int width, int height) {
    this(Raylib.LoadTextureFromImage(image), properties, width, height);
  }

  public ImageBlock(Raylib.Texture texture, BoxProperties properties, int width, int height) {
    this.texture = texture;

    boxProperties = properties;

    this.width = width;
    this.height = height;

    source = new Raylib.Rectangle().x(0).y(0).width(texture.width()).height(-texture.height());
  }

  /**
   * {@inheritDoc}
   *
   * <p>Returns the available width of the image, accounting for border and padding.
   */
  @Override
  public int getWidth() {
    return width - boxProperties.getBorderSize() * 2 - boxProperties.getPaddingY() * 2;
  }

  /**
   * {@inheritDoc}
   *
   * <p>Returns the available height of the image, accounting for border and padding.
   */
  @Override
  public int getHeight() {
    return height - boxProperties.getBorderSize() * 2 - boxProperties.getPaddingY() * 2;
  }
}
