package se.chalmers.group7.core.modes;

import com.raylib.Raylib.Shader;

import java.util.Stack;

import static com.raylib.Raylib.BeginShaderMode;
import static com.raylib.Raylib.EndShaderMode;

public class ShaderMode {
    private static final Stack<Shader> stack = new Stack<>();

    public static void begin(Shader shader) {
        BeginShaderMode(shader);
        stack.add(shader);
    }

    public static void end() {
        EndShaderMode();
        stack.pop();
        if (stack.isEmpty()) return;
        BeginShaderMode(stack.peek());
    }
}
