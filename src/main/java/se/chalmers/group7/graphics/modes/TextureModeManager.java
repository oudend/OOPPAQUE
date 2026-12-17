package se.chalmers.group7.graphics.modes;

import com.raylib.Raylib;
import com.raylib.Raylib.RenderTexture;

/**
 * TextureMode-stack for recursively beginning TextureMode. See Raylib-documentation on TextureMode.
 */
final class TextureModeManager {
  /** ModeStack for TextureMode, using {@link RenderTexture} as its context-type. */
  private final ModeStack<RenderTexture> modeStack =
      new ModeStack<>(Raylib::BeginTextureMode, Raylib::EndTextureMode);

  /**
   * Begin drawing to render texture.
   *
   * @param target RenderTexture to draw to.
   */
  void begin(RenderTexture target) {
    modeStack.begin(target);
  }

  /**
   * If there are more TextureMode-calls in the stack, end the current TextureMode and enter the
   * TextureMode of the topmost element. Otherwise, end drawing to render texture.
   */
  void end() {
    modeStack.end();
  }

  /** Use to re-enable the TextureMode after calling disable. */
  void enable() {
    modeStack.enable();
  }

  /** Use to temporarily disable the TextureMode. */
  void disable() {
    modeStack.disable();
  }
}
