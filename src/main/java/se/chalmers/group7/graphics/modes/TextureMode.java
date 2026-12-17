package se.chalmers.group7.graphics.modes;

import com.raylib.Raylib.RenderTexture;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/**
 * Wrapper for recursively beginning Raylib texture mode. Rendering modes are managed separately for
 * each nested rendering target.
 */
public final class TextureMode {
  private TextureMode() {}

  /**
   * Rendering-mode managers for a rendering context.
   *
   * @param blendMode Manager for blending modes.
   * @param mode2D Manager for 2D camera modes.
   * @param mode3D Manager for 3D camera modes.
   * @param scissorMode Manager for scissor modes.
   * @param shaderMode Manager for shader modes.
   */
  private record ModeManagers(
      BlendModeManager blendMode,
      Mode2DManager mode2D,
      Mode3DManager mode3D,
      ScissorModeManager scissorMode,
      ShaderModeManager shaderMode) {
    /** Creates an empty set of rendering-mode managers. */
    private ModeManagers() {
      this(
          new BlendModeManager(),
          new Mode2DManager(),
          new Mode3DManager(),
          new ScissorModeManager(),
          new ShaderModeManager());
    }

    /** Re-enable the rendering modes of this context. */
    public void enable() {
      blendMode.enable();
      mode2D.enable();
      mode3D.enable();
      scissorMode.enable();
      shaderMode.enable();
    }

    /** Temporarily disable the rendering modes without discarding their contexts. */
    public void disable() {
      blendMode.disable();
      mode2D.disable();
      mode3D.disable();
      scissorMode.disable();
      shaderMode.disable();
    }
  }

  /** Manager for nested texture-mode calls. */
  private static final TextureModeManager textureMode = new TextureModeManager();

  /** Stack of rendering-mode managers, including the default rendering context. */
  private static final Deque<ModeManagers> modes = new ArrayDeque<>(List.of(new ModeManagers()));

  /**
   * Begin drawing to a render texture with a new set of rendering-mode managers. The previous
   * rendering modes are temporarily disabled.
   *
   * @param texture Render texture to draw to.
   */
  public static void begin(RenderTexture texture) {
    modes.peek().disable();
    textureMode.begin(texture);
    modes.push(new ModeManagers());
  }

  /**
   * End drawing to the current render texture and restore the previous rendering target and its
   * rendering modes. Does nothing if no texture mode is active.
   */
  public static void end() {
    if (modes.size() <= 1) return;
    textureMode.end();
    modes.pop();
    modes.peek().enable();
  }

  /**
   * Get the blending mode manager for the current rendering context.
   *
   * @return The current blending mode manager.
   */
  static BlendModeManager getBlendMode() {
    return modes.peek().blendMode();
  }

  /**
   * Get the 2D mode manager for the current rendering context.
   *
   * @return The current 2D mode manager.
   */
  static Mode2DManager getMode2D() {
    return modes.peek().mode2D();
  }

  /**
   * Get the 3D mode manager for the current rendering context.
   *
   * @return The current 3D mode manager.
   */
  static Mode3DManager getMode3D() {
    return modes.peek().mode3D();
  }

  /**
   * Get the scissor mode manager for the current rendering context.
   *
   * @return The current scissor mode manager.
   */
  static ScissorModeManager getScissorMode() {
    return modes.peek().scissorMode();
  }

  /**
   * Get the shader mode manager for the current rendering context.
   *
   * @return The current shader mode manager.
   */
  static ShaderModeManager getShaderMode() {
    return modes.peek().shaderMode();
  }
}
