package se.chalmers.group7.graphics.modes;

/** Wrapper for recursively beginning Raylib blending mode within the current rendering target. */
public final class BlendMode {
  private BlendMode() {}

  /**
   * Begin blending mode (alpha, additive, multiplied, subtract, custom).
   *
   * @param blendMode Mode to use.
   */
  public static void begin(int blendMode) {
    TextureMode.getBlendMode().begin(blendMode);
  }

  /**
   * End the current blending mode and restore the previous one, if it exists. Otherwise, reset to
   * default alpha blending.
   */
  public static void end() {
    TextureMode.getBlendMode().end();
  }
}
