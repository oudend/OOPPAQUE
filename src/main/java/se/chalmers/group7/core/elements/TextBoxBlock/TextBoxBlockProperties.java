package se.chalmers.group7.core.elements.TextBoxBlock;

import static com.raylib.Colors.BLACK;

import com.raylib.Raylib.Color;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;

/**
 * TextBoxBlockProperties
 *
 * <p>Builder pattern for making properties for a textboxblock, uses composition to contain
 * boxproperties for the boxbutton.
 *
 * <p><b> default color is Colors.BLACK, size is 20 (px)</b>
 */
public class TextBoxBlockProperties {
  private final BoxProperties base;

  protected Color textColor = BLACK;
  protected int fontSize = 20; // seems to be fairly intelligable on screens

  public TextBoxBlockProperties(BoxProperties base) {
    this.base = base;
  }

  public BoxProperties getBase() {
    return base;
  }

  public Color getTextColor() {
    return this.textColor;
  }

  public TextBoxBlockProperties setTextColor(Color c) {
    this.textColor = c;
    return this;
  }

  public int getFontSize() {
    return this.fontSize;
  }

  public TextBoxBlockProperties setFontSize(int s) {
    this.fontSize = s;
    return this;
  }
}
