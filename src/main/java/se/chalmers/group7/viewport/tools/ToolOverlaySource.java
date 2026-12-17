package se.chalmers.group7.viewport.tools;

import java.util.Map;
import java.util.Optional;
import se.chalmers.group7.viewport.camera.Camera;
import se.chalmers.group7.viewport.layers.Layer;
import se.chalmers.group7.viewport.rendering.LayerPreview;

/** interface for tool rendering related stuff. */
public interface ToolOverlaySource {
  Optional<Map<Layer, LayerPreview>> getLayerPreviews();

  void renderOverlay(Camera camera, int width, int height);
}
