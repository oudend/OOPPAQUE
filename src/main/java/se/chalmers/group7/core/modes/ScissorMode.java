package se.chalmers.group7.core.modes;

public abstract class ScissorMode {
  public static void begin(int x, int y, int width, int height) {
    TextureMode.getScissorMode().begin(x, y, width, height);
  }

  public static void end() {
    TextureMode.getScissorMode().end();
  }
}
