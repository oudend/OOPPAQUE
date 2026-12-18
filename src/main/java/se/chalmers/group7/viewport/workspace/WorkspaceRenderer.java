package se.chalmers.group7.viewport.workspace;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import com.raylib.Raylib;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import se.chalmers.group7.graphics.modes.TextureMode;
import se.chalmers.group7.viewport.camera.Camera;
import se.chalmers.group7.viewport.layers.Layer;
import se.chalmers.group7.viewport.rendering.LayerEntry;
import se.chalmers.group7.viewport.rendering.LayerPreview;
import se.chalmers.group7.viewport.rendering.LayerRenderer;
import se.chalmers.group7.viewport.rendering.SquarePatternRenderer;
import se.chalmers.group7.viewport.rendering.overlays.ActiveLayerOverlay;
import se.chalmers.group7.viewport.tools.ToolOverlaySource;

/**
 * renderer for workspace.
 *
 * @see Workspace
 */
public class WorkspaceRenderer {
  // render transparency texture and stuff..

  private final Workspace workspace;
  private final LayerRenderer workspaceRenderer;
  private int width;
  private int height;
  private final SquarePatternRenderer transparencyPatternRenderer;
  private final LayerRenderer layerRenderer;
  private Raylib.RenderTexture compositeTexture;
  private final ActiveLayerOverlay layerOverlay;

  /**
   * @param workspace the workspace to render.
   * @param width the width of the rendered output.
   * @param height the height of the rendered output.
   */
  public WorkspaceRenderer(Workspace workspace, int width, int height) {
    this.workspace = workspace;
    this.width = width;
    this.height = height;
    this.transparencyPatternRenderer = new SquarePatternRenderer();
    this.layerRenderer = new LayerRenderer(width, height);
    this.layerOverlay = new ActiveLayerOverlay(workspace.getLayerManager());

    this.workspaceRenderer = new LayerRenderer(workspace.getWidth(), workspace.getHeight());

    this.compositeTexture = LoadRenderTexture(width, height);
  }

  /**
   * resizes the rendered output of the renderer.
   *
   * @param width the width of the rendered output.
   * @param height the height of the rendered output.
   */
  public void resize(int width, int height) {
    this.width = width;
    this.height = height;

    this.layerRenderer.resize(width, height);

    UnloadRenderTexture(this.compositeTexture);
    this.compositeTexture = LoadRenderTexture(width, height);
  }

  /**
   * @param layers layers to process.
   * @param layerPreviews map containing previews for layers.
   * @return list of layer entries for the LayerRenderer.
   * @see LayerRenderer
   */
  private List<LayerEntry> getEntries(List<Layer> layers, Map<Layer, LayerPreview> layerPreviews) {
    List<LayerEntry> entries = new ArrayList<>();

    for (Layer layer : layers) {
      entries.add(new LayerEntry(layer, Optional.ofNullable(layerPreviews.get(layer))));
    }

    return entries;
  }

  public Texture getTexture() {
    return compositeTexture.texture();
  }

  /**
   * @return the current output of the renderer as a Texture.
   * @see Texture
   */
  public Texture getWorkspaceRender() {
    ToolOverlaySource source = workspace.getToolOverlaySource();

    workspaceRenderer.render(
        new Camera(),
        getEntries(workspace.getLayers(), source.getLayerPreviews().orElseGet(Map::of)));

    return workspaceRenderer.getTexture();
  }

  /**
   * renders the workspace to the internal output of the renderer. Use {@link #getWorkspaceRender}
   * to get the output.
   *
   * @see #getWorkspaceRender
   */
  public void render() {
    ToolOverlaySource source = workspace.getToolOverlaySource();

    layerRenderer.render(
        workspace.getCamera(),
        getEntries(workspace.getLayers(), source.getLayerPreviews().orElseGet(Map::of)));

    TextureMode.begin(compositeTexture);
    ClearBackground(DARKGRAY);

    transparencyPatternRenderer.render(
        workspace.getCamera(), workspace.getWidth(), workspace.getHeight());

    DrawTexturePro(
        layerRenderer.getTexture(),
        new Rectangle().x(0).y(0).width(width).height(-height),
        new Rectangle().x(0).y(0).width(width).height(height),
        Vector2Zero(),
        0,
        WHITE);

    this.layerOverlay.render(workspace.getCamera(), width, height);

    source.renderOverlay(workspace.getCamera(), width, height);

    TextureMode.end();
  }
}
