package se.chalmers.group7.core.modes;

import com.raylib.Raylib.RenderTexture;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public abstract class TextureMode {
  private record ModeManagers(
      BlendModeManager blendMode,
      Mode2DManager mode2D,
      Mode3DManager mode3D,
      ScissorModeManager scissorMode,
      ShaderModeManager shaderMode) {
    private ModeManagers() {
      this(
          new BlendModeManager(),
          new Mode2DManager(),
          new Mode3DManager(),
          new ScissorModeManager(),
          new ShaderModeManager());
    }
  }

  private static final TextureModeManager textureMode = new TextureModeManager();
  private static final Deque<ModeManagers> modes = new ArrayDeque<>(List.of(new ModeManagers()));

  public static void begin(RenderTexture texture) {
    // temporary solution
    modes.peek().blendMode.disable();
    modes.peek().mode2D.disable();
    modes.peek().mode3D.disable();
    modes.peek().scissorMode.disable();
    modes.peek().shaderMode.disable();

    textureMode.begin(texture);
    modes.push(new ModeManagers());
  }

  public static void end() {
    textureMode.end();
    modes.pop();

    // temporary solution
    modes.peek().blendMode.enable();
    modes.peek().mode2D.enable();
    modes.peek().mode3D.enable();
    modes.peek().scissorMode.enable();
    modes.peek().shaderMode.enable();
  }

  static BlendModeManager getBlendMode() {
    return modes.peek().blendMode();
  }

  static Mode2DManager getMode2D() {
    return modes.peek().mode2D();
  }

  static Mode3DManager getMode3D() {
    return modes.peek().mode3D();
  }

  static ScissorModeManager getScissorMode() {
    return modes.peek().scissorMode();
  }

  static ShaderModeManager getShaderMode() {
    return modes.peek().shaderMode();
  }
}
