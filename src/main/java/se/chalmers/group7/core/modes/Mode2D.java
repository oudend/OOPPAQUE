package se.chalmers.group7.core.modes;

import com.raylib.Raylib;
import com.raylib.Raylib.Camera2D;

public abstract class Mode2D {
  private static final ModeStack<Camera2D> modeStack =
      new ModeStack<>(Raylib::BeginMode2D, Raylib::EndMode2D);

  public static void begin(Camera2D camera) {
    modeStack.begin(camera);
  }

  public static void end() {
    modeStack.end();
  }
}
