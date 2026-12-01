package se.chalmers.group7.core.modes;

import java.util.Stack;

import static com.raylib.Raylib.BeginMode2D;
import static com.raylib.Raylib.EndMode2D;
import com.raylib.Raylib.Camera2D;

public class Mode2D {
    private static final Stack<Camera2D> stack = new Stack<>();

    public static void begin(Camera2D camera) {
        BeginMode2D(camera);
        stack.add(camera);
    }

    public static void end() {
        EndMode2D();
        stack.pop();
        if (stack.isEmpty()) return;
        BeginMode2D(stack.peek());
    }
}
