package se.chalmers.group7.graphics.modes;

import com.raylib.Raylib.Camera3D;

/**
 * Wrapper for recursively beginning Raylib 3D camera mode within the current rendering target. <br>
 * <b>Note:</b> Do not use together with {@link Mode2D}.
 */
public final class Mode3D {
  private Mode3D() {}

  /**
   * Begin 3D mode with a custom camera.
   *
   * @param camera Camera to use.
   */
  public static void begin(Camera3D camera) {
    TextureMode.getMode3D().begin(camera);
  }

  /**
   * End the current 3D mode and restore the previous 3D mode, if it exists. Otherwise, return to
   * default 2D orthographic mode.
   */
  public static void end() {
    TextureMode.getMode3D().end();
  }
}
