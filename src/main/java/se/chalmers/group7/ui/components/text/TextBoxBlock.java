package se.chalmers.group7.ui.components.text;

import com.raylib.Raylib.Color;
import se.chalmers.group7.ui.components.box.BoxBlock;

/**
 * A box containing text, with layout and appearance defined by {@link TextBoxBlockProperties}.
 *
 * @see BoxBlock
 * @see TextBlock
 */
public class TextBoxBlock extends BoxBlock {
  /**
   * Constructs a text box with the given properties, dimensions, and text.
   *
   * @param properties The layout and appearance properties of the text box.
   * @param width The width of the box.
   * @param height The height of the box.
   * @param text The text to display.
   */
  public TextBoxBlock(TextBoxBlockProperties properties, int width, int height, String text) {
    super(properties.getBase(), width, height);

    int fontSize = properties.getFontSize();
    Color drawColor = properties.getTextColor();
    this.addChild(new TextBlock(text, fontSize, drawColor));
  }
}
