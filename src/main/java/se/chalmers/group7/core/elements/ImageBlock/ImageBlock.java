package se.chalmers.group7.core.elements.ImageBlock;

import com.raylib.Raylib;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;

public class ImageBlock extends LayoutBlock {

  Raylib.Texture texture;
  Raylib.Rectangle source;
  BoxProperties boxProperties;

  public ImageBlock(Raylib.Image image, BoxProperties properties, int width, int height) {
    texture = Raylib.LoadTextureFromImage(image);

    boxProperties = properties;

    this.width = width;
    this.height = height;

    source = new Raylib.Rectangle().x(0).y(0).width(texture.width()).height(texture.height());
  }

  @Override
  public int getWidth() {
    return width - boxProperties.getBorderSize() * 2 - boxProperties.getPaddingY() * 2;
  }

  @Override
  public int getHeight() {
    return height - boxProperties.getBorderSize() * 2 - boxProperties.getPaddingY() * 2;
  }
}
