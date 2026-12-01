package se.chalmers.group7.core.elements.TextBlock;

import static com.raylib.Raylib.DrawText;
import static com.raylib.Raylib.MeasureText;

import com.raylib.Raylib.Color;
import se.chalmers.group7.core.ui.model.LayoutBlock;

/** TextBlock */
public class TextBlock extends LayoutBlock {

  String text;
  int fontSize;
  Color drawColor;

  public TextBlock(String text, int fontSize, Color drawColor) {
    this.text = text;
    this.fontSize = fontSize;
    this.drawColor = drawColor;
    this.width = MeasureText(text, fontSize);
    this.height = fontSize;
  }

  @Override
  public void draw(int xPos, int yPos) {
    DrawText(text, xPos, yPos, fontSize, drawColor);
  }
}
