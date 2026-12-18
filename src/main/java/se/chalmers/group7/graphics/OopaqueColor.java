package se.chalmers.group7.graphics;

import com.raylib.Raylib.Color;

/** Default colors for the programs color-palette. */
public enum OopaqueColor {
  // row 1
  BLACK(0, 0, 0),
  LIGHT_GREY(194, 195, 199),
  WHITE(255, 241, 232),
  LIGHT_PEACH(255, 204, 170),
  YELLOW(255, 236, 39),
  ORANGE(255, 163, 0),
  RED(255, 0, 77),
  DARK_PURPLE(126, 37, 83),

  // row 2
  DARK_BLUE(29, 43, 83),
  DARK_GREY(95, 87, 79),
  LAVENDER(131, 118, 156),
  PINK(255, 119, 168),
  BLUE(41, 173, 255),
  TURKOS(9, 205, 218),
  GREEN(0, 228, 54),
  DARK_GREEN(0, 135, 81);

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
