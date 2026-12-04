package se.chalmers.group7.core.modes;

import static com.raylib.Raylib.*;

import com.raylib.Raylib;

/**
 * ScissorMode-stack for recursively beginning ScissorMode. See Raylib-documentation on ScissorMode.
 */
public abstract class ScissorMode {
  /**
   * A context wrapper with the parameters to {@link Raylib::BeginScissorMode}.
   *
   * @param x Global X-position
   * @param y Global Y-position
   * @param width Width of the draw-area
   * @param height Height of the draw-area
   */
  private record ScissorModeContext(int x, int y, int width, int height) {}

  /** ModeStack for ScissorMode, using {@link ScissorModeContext} as its context-type. */
  private static final ModeStack<ScissorModeContext> modeStack =
      new ModeStack<>(ScissorMode::beginWrapper, Raylib::EndScissorMode);

  /**
   * Begin scissor mode (define screen area for following drawing). The draw-area is cropped to fit
   * inside any previously un-ended calls of {@code ScissorMode.begin()}.
   *
   * @param x Global X-position.
   * @param y Global Y-position.
   * @param width Desired width of the draw-area.
   * @param height Desired height of the draw-area.
   */
  public static void begin(int x, int y, int width, int height) {
    if (modeStack.isEmpty()) {
      modeStack.begin(new ScissorModeContext(x, y, width, height));
      return;
    }

    ScissorModeContext current = modeStack.peek();

    // Crop new ScissorMode draw-area to fit inside current draw-area.
    int newX = Math.max(x, current.x());
    int newY = Math.max(y, current.y());
    int newWidth = Math.max(0, Math.min(x + width, current.x() + current.width()) - newX);
    int newHeight = Math.max(0, Math.min(y + height, current.y() + current.height()) - newY);

    ScissorModeContext newContext = new ScissorModeContext(newX, newY, newWidth, newHeight);
    modeStack.begin(newContext);
  }

  /**
   * If there are more ScissorMode-calls in the stack, end the current ScissorMode and enter the
   * ScissorMode of the topmost element. Otherwise, end scissor mode.
   */
  public static void end() {
    modeStack.end();
  }

  /**
   * Wrapper for using {@link Raylib::BeginScissorMode} with {@link ScissorModeContext}.
   *
   * @param context Parameters to use.
   */
  private static void beginWrapper(ScissorModeContext context) {
    BeginScissorMode(context.x(), context.y(), context.width(), context.height());
  }

  /** Use to re-enable the ScissorMode after calling disable. */
  public static void enable() {
    modeStack.enable();
  }

  /** Use to temporarily disable the ScissorMode. */
  public static void disable() {
    modeStack.disable();
  }
}
