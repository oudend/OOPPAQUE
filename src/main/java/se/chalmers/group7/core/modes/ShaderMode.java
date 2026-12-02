package se.chalmers.group7.core.modes;

import com.raylib.Raylib;
import com.raylib.Raylib.Shader;

/**
 * ShaderMode-stack for recursively beginning ShaderMode. See Raylib-documentation on ShaderMode.
 */
public abstract class ShaderMode {
  /** ModeStack for ShaderMode, using {@link Shader} as its context-type. */
  private static final ModeStack<Shader> modeStack =
      new ModeStack<>(Raylib::BeginShaderMode, Raylib::EndShaderMode);

  /**
   * Begin custom shader drawing.
   *
   * @param shader Shader to use.
   */
  public static void begin(Shader shader) {
    modeStack.begin(shader);
  }

  /**
   * If there are more ShaderMode-calls in the stack, end the current ShaderMode and enter the
   * ShaderMode of the topmost element. Otherwise, end custom shader drawing (use default shader).
   */
  public static void end() {
    modeStack.end();
  }

  /** Use to re-enable the ShaderMode after calling disable. */
  public static void enable() {
    modeStack.enable();
  }

  /** Use to temporarily disable the ShaderMode. */
  public static void disable() {
    modeStack.disable();
  }
}
