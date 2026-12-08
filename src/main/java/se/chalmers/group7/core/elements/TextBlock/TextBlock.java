package se.chalmers.group7.core.elements.TextBlock;

import static com.raylib.Raylib.MeasureText;

import com.raylib.Raylib.Color;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;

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

  public void setText(String text) {
    this.text = text;
  }

  //  @Override
  //  public void draw(int xPos, int yPos) {
  //    DrawText(text, xPos, yPos, fontSize, drawColor);
  //  }
}
