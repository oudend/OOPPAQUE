package se.chalmers.group7.graphics.modes;

import com.raylib.Raylib;

/** BlendMode-stack for recursively beginning BlendMode See Raylib-documentation on BlendMode. */
final class BlendModeManager {
  /** ModeStack for BlendMode, using {@link Integer} as its context-type. */
  private final ModeStack<Integer> modeStack =
      new ModeStack<>(Raylib::BeginBlendMode, Raylib::EndBlendMode);

  /**
   * Begin blending mode (alpha, additive, multiplied, subtract, custom).
   *
   * @param mode Mode to use.
   */
  void begin(int mode) {
    modeStack.begin(mode);
  }

  /**
   * If there are more BlendMode-calls in the stack, end the current BlendMode and enter the
   * BlendMode of the topmost element. Otherwise, end blending mode (reset to default: alpha
   * blending)
   */
  void end() {
    modeStack.end();
  }

  /** Use to re-enable the BlendMode after calling disable. */
  void enable() {
    modeStack.enable();
  }

  /** Use to temporarily disable the BlendMode. */
  void disable() {
    modeStack.disable();
  }
}
