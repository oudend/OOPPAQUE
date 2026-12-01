package se.chalmers.group7.core.elements.TextBoxBlock;

import static com.raylib.Colors.BLACK;

import com.raylib.Raylib.Color;
import se.chalmers.group7.core.elements.TextBlock.TextBlock;
import se.chalmers.group7.core.ui.model.BoxBlock;
import se.chalmers.group7.core.ui.model.BoxProperties;

public class TextBoxBlock extends BoxBlock {

  public TextBoxBlock(BoxProperties properties, int width, int height, String text) {
    super(properties, width, height);

    int fontSize = 20;
    Color drawColor = BLACK;
    this.addChild(new TextBlock(text, fontSize, drawColor));
  }
}
