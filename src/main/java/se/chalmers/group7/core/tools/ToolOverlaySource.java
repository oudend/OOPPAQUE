package se.chalmers.group7.core.tools;

import java.util.Map;
import java.util.Optional;
import se.chalmers.group7.core.layers.Layer;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.rendering.LayerPreview;

/** interface for tool rendering related stuff. */
public interface ToolOverlaySource {
  Optional<Map<Layer, LayerPreview>> getLayerPreviews();

  void renderOverlay(Camera camera, int width, int height);
}
