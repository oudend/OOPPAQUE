package se.chalmers.group7.core.elements.LayerBar.LayerEntry;

import static com.raylib.Colors.*;

import com.raylib.Raylib;
import java.awt.*;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.ImageBlock.ImageBlock;
import se.chalmers.group7.core.elements.TextBlock.TextBlock;
import se.chalmers.group7.core.layers.Layer;

public class LayerEntry extends BoxBlock {

  /**
   * Constructs an empty box block with the given properties and dimensions.
   *
   * @param width The total width of the block.
   * @param height The total height of the block.
   */
  public LayerEntry(Layer layer, int width, int height, boolean active) {
    super(
        new BoxProperties()
            .setDirection(Direction.row)
            .setColor(GRAY)
            .setBorderColor(BLUE)
            .setBorderSize(active ? 4 : 0),
        width,
        height);

    int previewSize = Math.min(width, height);

    Raylib.Image image = Raylib.LoadImageFromTexture(layer.getCanvas().getTexture());

    float aspect = (float) image.width() / image.height();

    Raylib.ImageResize(image, previewSize, (int) (previewSize * aspect));

    ImageBlock imageBlock =
        new ImageBlock(image, new BoxProperties().setMarginX(4), previewSize, previewSize);
    TextBlock textBlock = new TextBlock("layer", 12, BLACK);

    Raylib.UnloadImage(image);

    addChild(imageBlock);
    addChild(textBlock);
  }
}
