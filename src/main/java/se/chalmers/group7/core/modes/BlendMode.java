package se.chalmers.group7.core.modes;

public abstract class BlendMode {
  public static void begin(int blendMode) {
    TextureMode.getBlendMode().begin(blendMode);
  }

  public static void end() {
    TextureMode.getBlendMode().end();
  }
}
