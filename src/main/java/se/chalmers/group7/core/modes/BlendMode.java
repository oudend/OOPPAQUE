package se.chalmers.group7.core.modes;

import com.raylib.Raylib;

public abstract class BlendMode {
  private static final ModeStack<Integer> modeStack =
      new ModeStack<>(Raylib::BeginBlendMode, Raylib::EndBlendMode);

  public static void begin(int mode) {
    modeStack.begin(mode);
  }

  public static void end() {
    modeStack.end();
  }
}
