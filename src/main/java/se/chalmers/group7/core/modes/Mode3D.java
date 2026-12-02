package se.chalmers.group7.core.modes;

import com.raylib.Raylib;
import com.raylib.Raylib.Camera3D;

/** Mode3D-stack for recursively beginning Mode3D. See Raylib-documentation on Mode3D. */
public abstract class Mode3D {
  /** ModeStack for Mode3D, using {@link Camera3D} as its context-type. */
  private static final ModeStack<Camera3D> modeStack =
      new ModeStack<>(Raylib::BeginMode3D, Raylib::EndMode3D);

  /**
   * Begin 3D mode with custom camera (3D).
   *
   * @param camera Camera to use.
   */
  public static void begin(Camera3D camera) {
    modeStack.begin(camera);
  }

  /**
   * If there are more Mode3D-calls in the stack, end the current Mode3D and enter the Mode3D of the
   * topmost element. Otherwise, end 3D mode and returns to default 2D orthographic mode.
   */
  public static void end() {
    modeStack.end();
  }

  /** Use to re-enable the Mode3D after calling disable. */
  public static void enable() {
    modeStack.enable();
  }

  /** Use to temporarily disable the Mode3D. */
  public static void disable() {
    modeStack.disable();
  }
}
