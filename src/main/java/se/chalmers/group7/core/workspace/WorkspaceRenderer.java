package se.chalmers.group7.core.workspace;

import static com.raylib.Colors.DARKGRAY;
import static com.raylib.Colors.WHITE;
import static com.raylib.Raylib.*;

import com.raylib.Raylib;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import se.chalmers.group7.core.layers.Layer;
import se.chalmers.group7.core.rendering.*;
import se.chalmers.group7.core.tools.ToolOverlaySource;

public class WorkspaceRenderer {
  // render transparency texture and stuff..

  private final Workspace workspace;
  private final LayerRenderer workspaceRenderer;
  private int width;
  private int height;
  private final SquarePatternRenderer transparencyPatternRenderer;
  private final LayerRenderer layerRenderer;
  private Raylib.RenderTexture compositeTexture;

  public WorkspaceRenderer(Workspace workspace, int width, int height) {
    this.workspace = workspace;
    this.width = width;
    this.height = height;
    this.transparencyPatternRenderer = new SquarePatternRenderer();
    this.layerRenderer = new LayerRenderer(width, height);

    this.workspaceRenderer = new LayerRenderer(workspace.getWidth(), workspace.getHeight());

    this.compositeTexture = LoadRenderTexture(width, height);
  }

  public void resize(int width, int height) {
    this.width = width;
    this.height = height;

    this.layerRenderer.resize(width, height);

    UnloadRenderTexture(this.compositeTexture);
    this.compositeTexture = LoadRenderTexture(width, height);
  }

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

  public Texture getWorkspaceRender() {
    ToolOverlaySource source = workspace.getToolOverlaySource();

    workspaceRenderer.render(
        new Camera(),
        getEntries(workspace.getLayers(), source.getLayerPreviews().orElseGet(Map::of)));

    return workspaceRenderer.getTexture();
  }

  public void render() {
    ToolOverlaySource source = workspace.getToolOverlaySource();

    layerRenderer.render(
        workspace.getCamera(),
        getEntries(workspace.getLayers(), source.getLayerPreviews().orElseGet(Map::of)));

    BeginTextureMode(compositeTexture);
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

    source.renderOverlay(workspace.getCamera(), width, height);

    EndTextureMode();
  }
}
