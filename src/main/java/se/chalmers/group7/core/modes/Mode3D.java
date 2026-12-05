package se.chalmers.group7.core.modes;

import com.raylib.Raylib.Camera3D;

public abstract class Mode3D {
  public static void begin(Camera3D camera) {
    TextureMode.getMode3D().begin(camera);
  }

  public static void end() {
    TextureMode.getMode3D().end();
  }
}
