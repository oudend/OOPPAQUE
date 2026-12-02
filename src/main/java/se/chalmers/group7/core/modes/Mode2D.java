package se.chalmers.group7.core.modes;

import com.raylib.Raylib;
import com.raylib.Raylib.Camera2D;

/** Mode2D-stack for recursively beginning Mode2D. See Raylib-documentation on Mode2D. */
public abstract class Mode2D {
  /** ModeStack for Mode2D, using {@link Camera2D} as its context-type. */
  private static final ModeStack<Camera2D> modeStack =
      new ModeStack<>(Raylib::BeginMode2D, Raylib::EndMode2D);

  /**
   * Begin 2D mode with custom camera (2D).
   *
   * @param camera Camera to use.
   */
  public static void begin(Camera2D camera) {
    modeStack.begin(camera);
  }

  /**
   * If there are more Mode2D-calls in the stack, end the current Mode2D and enter the Mode2D of the
   * topmost element. Otherwise, end 2D mode with custom camera.
   */
  public static void end() {
    modeStack.end();
  }

  /** Use to re-enable the Mode2D after calling disable. */
  public static void enable() {
    modeStack.enable();
  }

  /** Use to temporarily disable the Mode2D. */
  public static void disable() {
    modeStack.disable();
  }
}
