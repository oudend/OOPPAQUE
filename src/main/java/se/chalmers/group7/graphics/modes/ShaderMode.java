package se.chalmers.group7.graphics.modes;

import com.raylib.Raylib.Shader;

/** Wrapper for recursively beginning Raylib shader mode within the current rendering target. */
public final class ShaderMode {
  private ShaderMode() {}

  /**
   * Begin custom shader drawing.
   *
   * @param shader Shader to use.
   */
  public static void begin(Shader shader) {
    TextureMode.getShaderMode().begin(shader);
  }

  /**
   * End the current shader mode and restore the previous shader, if it exists. Otherwise, use the
   * default shader.
   */
  public static void end() {
    TextureMode.getShaderMode().end();
  }
}
