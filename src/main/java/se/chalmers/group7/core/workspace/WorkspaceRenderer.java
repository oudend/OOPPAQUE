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
  private final SquarePatternRenderer transparencyPatternRenderer;
  private final LayerRenderer layerRenderer;
  private final Raylib.RenderTexture compositeTexture;

  public WorkspaceRenderer(Workspace workspace) {
    this.workspace = workspace;
    this.transparencyPatternRenderer = new SquarePatternRenderer();
    this.layerRenderer = new LayerRenderer(workspace.getWidth(), workspace.getHeight());

    this.compositeTexture = LoadRenderTexture(workspace.getWidth(), workspace.getHeight());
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

    layerRenderer.render(
        new Camera(workspace.getWidth(), workspace.getHeight()),
        getEntries(workspace.getLayers(), source.getLayerPreviews().orElseGet(Map::of)));

    return layerRenderer.getTexture();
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
        new Rectangle().x(0).y(0).width(workspace.getWidth()).height(-workspace.getHeight()),
        new Rectangle().x(0).y(0).width(workspace.getWidth()).height(workspace.getHeight()),
        Vector2Zero(),
        0,
        WHITE);

    source.renderOverlay(workspace.getCamera());

    EndTextureMode();
  }
}
