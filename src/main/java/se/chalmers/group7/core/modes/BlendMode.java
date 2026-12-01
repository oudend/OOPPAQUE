package se.chalmers.group7.core.modes;

import static com.raylib.Raylib.BeginBlendMode;
import static com.raylib.Raylib.EndBlendMode;

import java.util.Stack;

public class BlendMode {
  private static final Stack<Integer> stack = new Stack<>();

  public static void begin(int mode) {
    BeginBlendMode(mode);
    stack.add(mode);
  }

  public static void end() {
    EndBlendMode();
    stack.pop();
    if (stack.isEmpty()) return;
    BeginBlendMode(stack.peek());
  }
}
