package se.chalmers.group7.core.elements;

import static com.raylib.Colors.BLACK;
import static com.raylib.Colors.LIGHTGRAY;
import static com.raylib.Raylib.ColorBrightness;

import com.raylib.Raylib.Color;

public final class UiValues {
  private UiValues() {}

  public static final Color BACKGROUND_COLOR = LIGHTGRAY;
  public static final Color BUTTON_COLOR = LIGHTGRAY;
  public static final Color BORDER_COLOR = BLACK;
  public static final Color BUTTON_SELECTED_COLOR = ColorBrightness(BUTTON_COLOR, -0.3f);

  public static final int DEFAULT_BORDER_SIZE = 2;
  public static final int INCREASED_BORDER_SIZE = 4;

  public static final int PADDING_SMALL = 5;
  public static final int PADDING_MEDIUM = 10;

  public static final int SPACING_SMALL = 6;
  public static final int SPACING_MEDIUM = 12;
}
