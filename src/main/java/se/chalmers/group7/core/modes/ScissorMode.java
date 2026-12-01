package se.chalmers.group7.core.modes;

import static com.raylib.Raylib.*;

import com.raylib.Raylib;

public abstract class ScissorMode {
  private record ScissorModeContext(int x, int y, int width, int height) {}

  private static final ModeStack<ScissorModeContext> modeStack =
      new ModeStack<>(ScissorMode::beginWrapper, Raylib::EndScissorMode);

  public static void begin(int x, int y, int width, int height) {
    ScissorModeContext current = modeStack.peek();

    int newX = Math.min(Math.max(x, current.x()), current.x() + current.width());
    int newY = Math.min(Math.max(y, current.y()), current.y() + current.height());
    int newWidth = Math.min(width, (current.x() + current.width()) - newX);
    int newHeight = Math.min(height, (current.y() + current.height()) - newY);

    ScissorModeContext newContext = new ScissorModeContext(newX, newY, newWidth, newHeight);
    modeStack.begin(newContext);
  }

  public static void end() {
    modeStack.end();
  }

  private static void beginWrapper(ScissorModeContext context) {
    BeginScissorMode(context.x(), context.y(), context.width(), context.height());
  }
}
