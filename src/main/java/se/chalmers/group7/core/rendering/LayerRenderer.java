package se.chalmers.group7.core.rendering;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;
import static se.chalmers.group7.core.canvas.utils.RaylibBlendModes.applyBlendMode;

import com.raylib.Raylib;
import java.util.List;
import se.chalmers.group7.core.canvas.BlendingMode;
import se.chalmers.group7.core.canvas.Canvas;
import se.chalmers.group7.core.layers.Layer;
import se.chalmers.group7.core.layers.LayerSettings;
import se.chalmers.group7.core.modes.BlendMode;
import se.chalmers.group7.core.modes.TextureMode;

public class LayerRenderer {
  private Raylib.RenderTexture renderTexture;
  private Raylib.RenderTexture intermediateTexture;

  public LayerRenderer(int width, int height) {
    renderTexture = LoadRenderTexture(width, height);
    intermediateTexture = LoadRenderTexture(width, height);
  }

  public void resize(int width, int height) {
    UnloadRenderTexture(renderTexture);
    UnloadRenderTexture(intermediateTexture);
    renderTexture = LoadRenderTexture(width, height);
    intermediateTexture = LoadRenderTexture(width, height);
  }

  public Texture getTexture() {
    return renderTexture.texture();
  }

  private void ensureIntermediateTexture(int width, int height) {
    if (intermediateTexture.texture().width() == width
        && intermediateTexture.texture().height() == height) {
      return;
    }

    Raylib.UnloadRenderTexture(intermediateTexture);

    intermediateTexture = Raylib.LoadRenderTexture(width, height);
  }

  private Raylib.Texture createLayerComposite(
      Layer layer, Raylib.Texture previewTexture, BlendingMode previewBlendingMode) {
    Canvas layerCanvas = layer.getCanvas();

    int width = layerCanvas.getWidth();
    int height = layerCanvas.getHeight();

    ensureIntermediateTexture(width, height);

    TextureMode.begin(intermediateTexture);

    Raylib.ClearBackground(BLANK);

    Raylib.Rectangle source = new Raylib.Rectangle().x(0).y(0).width(width).height(-height);

    Raylib.Rectangle destination = new Raylib.Rectangle().x(0).y(0).width(width).height(height);

    Raylib.Vector2 origin = new Raylib.Vector2().x(0).y(0);

    // Draw original layer.
    applyBlendMode(BlendingMode.REPLACE);

    Raylib.DrawTexturePro(layerCanvas.getTexture(), source, destination, origin, 0, WHITE);

    BlendMode.end();

    // Draw preview on top of original layer.
    if (previewTexture != null) {
      source =
          new Raylib.Rectangle()
              .x(0)
              .y(0)
              .width(previewTexture.width())
              .height(-previewTexture.height());

      applyBlendMode(previewBlendingMode);

      Raylib.DrawTexturePro(previewTexture, source, destination, origin, 0, WHITE);

      BlendMode.end();
    }

    TextureMode.end();

    return intermediateTexture.texture();
  }

  private void renderLayerComposite(Layer layer, Raylib.Texture compositeTexture, Camera camera) {
    LayerSettings settings = layer.getLayerSettings();

    float zoom = camera.getZoom();

    Raylib.Vector2 screenPosition = camera.worldToScreen(layer.getX(), layer.getY());

    Raylib.Rectangle source =
        new Raylib.Rectangle()
            .x(0)
            .y(0)
            .width(compositeTexture.width())
            .height(-compositeTexture.height());

    // Layer's dimensions after zooming
    float width = layer.getWidth() * zoom;
    float height = layer.getHeight() * zoom;

    // Rotation pivot: center of the layer, in screen pixels
    Raylib.Vector2 origin = new Raylib.Vector2().x(width / 2.0f).y(height / 2.0f);

    // Destination position is the pivot's screen position
    Raylib.Rectangle destination =
        new Raylib.Rectangle()
            .x(screenPosition.x() + origin.x())
            .y(screenPosition.y() + origin.y())
            .width(width)
            .height(height);

    Raylib.Color tint = ColorAlpha(WHITE, settings.getOpacity());

    applyBlendMode(settings.getBlendingMode());

    Raylib.DrawTexturePro(compositeTexture, source, destination, origin, layer.getRotation(), tint);

    Raylib.EndBlendMode();
  }

  private void renderLayer(Layer layer, Camera camera) {
    Raylib.Texture compositeTexture = layer.getCanvas().getTexture();

    TextureMode.begin(renderTexture);
    renderLayerComposite(layer, compositeTexture, camera);
    TextureMode.end();
  }

  private void renderLayer(
      Layer layer, Camera camera, Raylib.Texture previewTexture, BlendingMode previewBlendingMode) {
    Raylib.Texture compositeTexture =
        createLayerComposite(layer, previewTexture, previewBlendingMode);

    TextureMode.begin(renderTexture);
    renderLayerComposite(layer, compositeTexture, camera);
    TextureMode.end();
  }

  public void render(Camera camera, List<LayerEntry> entries) {
    TextureMode.begin(renderTexture);
    ClearBackground(BLANK);
    TextureMode.end();

    for (LayerEntry entry : entries) {
      Layer layer = entry.layer();

      if (entry.preview().isPresent()) {
        LayerPreview preview = entry.preview().get();
        renderLayer(layer, camera, preview.texture(), preview.blending());
        continue;
      }

      renderLayer(layer, camera);
    }
  }
}
