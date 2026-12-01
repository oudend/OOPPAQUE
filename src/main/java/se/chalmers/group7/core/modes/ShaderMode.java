package se.chalmers.group7.core.modes;

import com.raylib.Raylib;
import com.raylib.Raylib.Shader;

public abstract class ShaderMode {
  private static final ModeStack<Shader> modeStack =
      new ModeStack<>(Raylib::BeginShaderMode, Raylib::EndShaderMode);

  public static void begin(Shader shader) {
    modeStack.begin(shader);
  }

  public static void end() {
    modeStack.end();
  }
}
