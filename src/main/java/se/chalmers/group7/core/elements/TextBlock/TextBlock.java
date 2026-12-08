package se.chalmers.group7.core.elements.TextBlock;

import static com.raylib.Raylib.MeasureText;

import com.raylib.Raylib;
import com.raylib.Raylib.Color;
import com.raylib.Raylib.Font;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import org.bytedeco.javacpp.BytePointer;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;

/** TextBlock */
public class TextBlock extends LayoutBlock {

  String text;
  float fontSize;
  float fontSpacing;
  Font textFont;
  Color drawColor;

  public TextBlock(String text, int fontSize, Color drawColor) {
    this.text = text;
    this.fontSize = fontSize;
    this.drawColor = drawColor;
    // this.width = MeasureText(text, fontSize + 1);
    this.height = fontSize;
    try (InputStream in =
        TextBlock.class
            .getClassLoader()
            .getResourceAsStream("fonts/Inconsolata-VariableFont.ttf")) {
      byte[] bytes = in.readAllBytes();
      BytePointer data = new BytePointer(bytes.length);
      data.put(bytes, 0, bytes.length);
      this.textFont = Raylib.LoadFontFromMemory(".ttf", data, bytes.length, 32, null, 0);
    } catch (IOException ex) {
      throw new UncheckedIOException(ex);
    }
    this.width = MeasureText(text, textFont.glyphPadding() * 2 + fontSize);
  }

  // @Override
  // public void draw(int xPos, int yPos) {
  // DrawText(text, xPos, yPos, fontSize, drawColor);
  // }
}
