package se.chalmers.group7.core.modes;

import com.raylib.Raylib.Shader;

public abstract class ShaderMode {
  public static void begin(Shader shader) {
    TextureMode.getShaderMode().begin(shader);
  }

  public static void end() {
    TextureMode.getShaderMode().end();
  }
}
