package se.chalmers.group7.core;

import com.raylib.Raylib.Color;

/** Default colors for the programs color-palette. */
public enum OopaqueColor {
  BLACK(0, 0, 0),
  DARK_BLUE(29, 43, 83),
  DARK_PURPLE(126, 37, 83),
  DARK_GREEN(0, 135, 81),
  BROWN(171, 82, 54),
  DARK_GREY(95, 87, 79),
  LIGHT_GREY(194, 195, 199),
  WHITE(255, 241, 232),
  RED(255, 0, 77),
  ORANGE(255, 163, 0),
  YELLOW(255, 236, 39),
  GREEN(0, 228, 54),
  BLUE(41, 173, 255),
  LAVENDER(131, 118, 156),
  PINK(255, 119, 168),
  LIGHT_PEACH(255, 204, 170),
  TURKOS(9, 205, 218),
  TEAL(20, 70, 70),
  SIX_SEVEN(67, 67, 67),
  ALMOST_WHITE(254, 254, 254),
  ALMOST_BLACK(1, 1, 1);

  private final Color color;

  /**
   * Initializes a {@link Color} from a given RGB-value, using full opacity.
   *
   * @param red
   * @param green
   * @param blue
   */
  OopaqueColor(int red, int green, int blue) {
    this.color = new Color().r((byte) red).g((byte) green).b((byte) blue).a((byte) 255);
  }

  /**
   * Get all default colors.
   *
   * @return An array of the default colors.
   */
  public static Color[] allColors() {
    OopaqueColor[] values = OopaqueColor.values();
    Color[] palette = new Color[values.length];
    for (int i = 0; i < values.length; i++) {
      palette[i] = values[i].color;
    }
    return palette;
  }
}
