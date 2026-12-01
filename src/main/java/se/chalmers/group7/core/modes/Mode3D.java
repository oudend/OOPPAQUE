package se.chalmers.group7.core.modes;

import com.raylib.Raylib;
import com.raylib.Raylib.Camera3D;

public abstract class Mode3D {
  private static final ModeStack<Camera3D> modeStack =
      new ModeStack<>(Raylib::BeginMode3D, Raylib::EndMode3D);

  public static void begin(Camera3D camera) {
    modeStack.begin(camera);
  }

  public static void end() {
    modeStack.end();
  }
}
