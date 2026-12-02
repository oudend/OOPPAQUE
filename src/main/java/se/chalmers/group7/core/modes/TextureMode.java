package se.chalmers.group7.core.modes;

import com.raylib.Raylib;
import com.raylib.Raylib.RenderTexture;

/**
 * TextureMode-stack for recursively beginning TextureMode. See Raylib-documentation on TextureMode.
 */
public abstract class TextureMode {
  /** ModeStack for TextureMode, using {@link RenderTexture} as its context-type. */
  private static final ModeStack<RenderTexture> modeStack =
      new ModeStack<>(Raylib::BeginTextureMode, Raylib::EndTextureMode);

  /**
   * Begin drawing to render texture.
   *
   * @param target RenderTexture to draw to.
   */
  public static void begin(RenderTexture target) {
    modeStack.begin(target);
  }

  /**
   * If there are more TextureMode-calls in the stack, end the current TextureMode and enter the
   * TextureMode of the topmost element. Otherwise, end drawing to render texture.
   */
  public static void end() {
    modeStack.end();
  }

  /** Use to re-enable the TextureMode after calling disable. */
  public static void enable() {
    modeStack.enable();
  }

  /** Use to temporarily disable the TextureMode. */
  public static void disable() {
    modeStack.disable();
  }
}
