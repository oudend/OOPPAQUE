package se.chalmers.group7.core.modes;

import static com.raylib.Raylib.BeginMode3D;
import static com.raylib.Raylib.EndMode3D;

import com.raylib.Raylib.Camera3D;
import java.util.Stack;

public class Mode3D {
  private static final Stack<Camera3D> stack = new Stack<>();

  public static void begin(Camera3D camera) {
    BeginMode3D(camera);
    stack.add(camera);
  }

  public static void end() {
    EndMode3D();
    stack.pop();
    if (stack.isEmpty()) return;
    BeginMode3D(stack.peek());
  }
}
