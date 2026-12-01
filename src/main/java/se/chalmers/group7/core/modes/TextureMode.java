package se.chalmers.group7.core.modes;

import com.raylib.Raylib;
import com.raylib.Raylib.RenderTexture;

public abstract class TextureMode {
  private static final ModeStack<RenderTexture> modeStack =
      new ModeStack<>(Raylib::BeginTextureMode, Raylib::EndTextureMode);

  public static void begin(RenderTexture target) {
    modeStack.begin(target);
  }

  public static void end() {
    modeStack.end();
  }
}
