package se.chalmers.group7.core.elements.LayerBar.LayerSettings;

import static com.raylib.Colors.BLACK;
import static com.raylib.Colors.WHITE;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.TextBlock.TextBlock;

public class LayerSettings extends BoxBlock {

  /**
   * Constructs an empty box block with the given properties and dimensions.
   *
   * @param width The total width of the block.
   * @param height The total height of the block.
   */
  public LayerSettings(
      se.chalmers.group7.core.layers.LayerSettings settings, int width, int height) {
    super(new BoxProperties().setDirection(Direction.row).setColor(WHITE), width, height);

    addChild(new TextBlock(settings.getBlendingMode().toString(), 16, BLACK));
    addChild(new TextBlock(Float.toString(settings.getOpacity()), 16, BLACK));
  }
}
