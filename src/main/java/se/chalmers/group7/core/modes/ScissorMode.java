package se.chalmers.group7.core.modes;

import static com.raylib.Raylib.*;

import java.util.Stack;

record ScissorModeContext(int x, int y, int width, int height) {}

public class ScissorMode {
  private static final Stack<ScissorModeContext> stack = new Stack<>();

  public static void begin(int x, int y, int width, int height) {
    ScissorModeContext current = stack.peek();

    int newX = Math.min(Math.max(x, current.x()), current.x() + current.width());
    int newY = Math.min(Math.max(y, current.y()), current.y() + current.height());
    int newWidth = Math.min(width, (current.x() + current.width()) - newX);
    int newHeight = Math.min(height, (current.y() + current.height()) - newY);

    ScissorModeContext newContext = new ScissorModeContext(newX, newY, newWidth, newHeight);
    stack.add(newContext);
    begin(newContext);
  }

  public static void end() {
    EndScissorMode();
    stack.pop();
    if (stack.isEmpty()) return;
    begin(stack.peek());
  }

  private static void begin(ScissorModeContext context) {
    BeginScissorMode(context.x(), context.y(), context.width(), context.height());
  }
}
