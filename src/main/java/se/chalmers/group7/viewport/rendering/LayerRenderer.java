package se.chalmers.group7.viewport.rendering;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;
import static se.chalmers.group7.viewport.canvas.utils.RaylibBlendModes.applyBlendMode;

import com.raylib.Raylib;
import java.util.List;
import se.chalmers.group7.graphics.modes.BlendMode;
import se.chalmers.group7.graphics.modes.TextureMode;
import se.chalmers.group7.viewport.camera.Camera;
import se.chalmers.group7.viewport.canvas.BlendingMode;
import se.chalmers.group7.viewport.canvas.Canvas;
import se.chalmers.group7.viewport.layers.Layer;
import se.chalmers.group7.viewport.layers.LayerSettings;

/**
 * renderer class for layers
 *
 * @see Layer
 */
public class LayerRenderer {
  private Raylib.RenderTexture renderTexture;
  private Raylib.RenderTexture intermediateTexture;

  public LayerRenderer(int width, int height) {
    renderTexture = LoadRenderTexture(width, height);
    intermediateTexture = LoadRenderTexture(width, height);
  }

  /**
   * resizes the renderer to specified dimensions.
   *
   * @param width new width.
   * @param height new height.
   */
  public void resize(int width, int height) {
    UnloadRenderTexture(renderTexture);
    UnloadRenderTexture(intermediateTexture);
    renderTexture = LoadRenderTexture(width, height);
    intermediateTexture = LoadRenderTexture(width, height);
  }

  public Texture getTexture() {
    return renderTexture.texture();
  }

  /**
   * makes sure the intermediate texture has specified dimensions, if not it creates a new texture
   * with the right dimensions.
   *
   * @param width width of texture.
   * @param height height of texture.
   */
  private void ensureIntermediateTexture(int width, int height) {
    if (intermediateTexture.texture().width() == width
        && intermediateTexture.texture().height() == height) {
      return;
    }

    Raylib.UnloadRenderTexture(intermediateTexture);

    intermediateTexture = Raylib.LoadRenderTexture(width, height);
  }

  /**
   * creates a composite texture for provided layer using preview blending.
   *
   * @param layer layer to render.
   * @param previewTexture texture of preview.
   * @param previewBlendingMode blend mode of preview on layer.
   * @return composite texture.
   * @see Layer
   */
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

  /**
   * renders provided composite texture with layer position.
   *
   * @param layer layer to render.
   * @param compositeTexture layer texture to render.
   * @param camera camera to render from.
   * @see Layer
   * @see Camera
   */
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

    BlendMode.end();
  }

  /**
   * renders provided layer from provided camera perspective.
   *
   * @param layer layer to render
   * @param camera camera to render from
   * @see Layer
   * @see Camera
   */
  private void renderLayer(Layer layer, Camera camera) {
    Raylib.Texture compositeTexture = layer.getCanvas().getTexture();

    TextureMode.begin(renderTexture);
    renderLayerComposite(layer, compositeTexture, camera);
    TextureMode.end();
  }

  /**
   * renders provided layer with preview.
   *
   * @param layer layer to render.
   * @param camera camera to render from.
   * @param previewTexture texture of preview.
   * @param previewBlendingMode blend mode of preview over layer.
   * @see Layer
   * @see Camera
   * @see Texture
   * @see BlendingMode
   */
  private void renderLayer(
      Layer layer, Camera camera, Raylib.Texture previewTexture, BlendingMode previewBlendingMode) {
    Raylib.Texture compositeTexture =
        createLayerComposite(layer, previewTexture, previewBlendingMode);

    TextureMode.begin(renderTexture);
    renderLayerComposite(layer, compositeTexture, camera);
    TextureMode.end();
  }

  /**
   * @param camera camera to render from.
   * @param entries layers/previews to render.
   * @see Camera
   * @see LayerEntry
   */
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
