package se.chalmers.group7.core.modes;

import com.raylib.Raylib.RenderTexture;

import java.util.Stack;

import static com.raylib.Raylib.BeginTextureMode;
import static com.raylib.Raylib.EndTextureMode;

public class TextureModeStack {
    private static final Stack<RenderTexture> stack = new Stack<>();

    public static void begin(RenderTexture texture) {
        BeginTextureMode(texture);
        stack.add(texture);
    }

    public static void end() {
        EndTextureMode();
        stack.pop();
        if (stack.isEmpty()) return;
        BeginTextureMode(stack.peek());
    }
}
