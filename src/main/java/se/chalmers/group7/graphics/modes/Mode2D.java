package se.chalmers.group7.graphics.modes;

import com.raylib.Raylib.Camera2D;

/**
 * Wrapper for recursively beginning Raylib 2D camera mode within the current rendering target. <br>
 * <b>Note:</b> Do not use together with {@link Mode3D}.
 */
public final class Mode2D {
  private Mode2D() {}

  /**
   * Begin 2D mode with a custom camera.
   *
   * @param camera Camera to use.
   */
  public static void begin(Camera2D camera) {
    TextureMode.getMode2D().begin(camera);
  }

  /** End the current 2D mode and restore the previous 2D mode, if it exists. */
  public static void end() {
    TextureMode.getMode2D().end();
  }
}
