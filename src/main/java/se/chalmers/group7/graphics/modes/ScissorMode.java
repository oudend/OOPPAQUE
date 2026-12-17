package se.chalmers.group7.graphics.modes;

/** Wrapper for recursively beginning Raylib scissor mode within the current rendering target. */
public final class ScissorMode {
  private ScissorMode() {}

  /**
   * Begin scissor mode (define the draw-area). The draw-area is cropped to fit inside any
   * previously un-ended calls of {@code begin()} for the current rendering target.
   *
   * @param x Global X-position.
   * @param y Global Y-position.
   * @param width Desired width of the draw-area.
   * @param height Desired height of the draw-area.
   */
  public static void begin(int x, int y, int width, int height) {
    TextureMode.getScissorMode().begin(x, y, width, height);
  }

  /** End the current scissor mode and restore the previous draw-area, if it exists. */
  public static void end() {
    TextureMode.getScissorMode().end();
  }
}
