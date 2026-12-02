package se.chalmers.group7.core.elements.TextBoxBlock;

import com.raylib.Raylib.Color;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.TextBlock.TextBlock;

public class TextBoxBlock extends BoxBlock {

  public TextBoxBlock(TextBoxBlockProperties properties, int width, int height, String text) {
    super(properties.getBase(), width, height);

    int fontSize = properties.getFontSize();
    Color drawColor = properties.getTextColor();
    this.addChild(new TextBlock(text, fontSize, drawColor));
  }
}
