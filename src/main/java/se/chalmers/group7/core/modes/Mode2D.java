package se.chalmers.group7.core.modes;

import com.raylib.Raylib.Camera2D;

public abstract class Mode2D {
  public static void begin(Camera2D camera) {
    TextureMode.getMode2D().begin(camera);
  }

  public static void end() {
    TextureMode.getMode2D().end();
  }
}
