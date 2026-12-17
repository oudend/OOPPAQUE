package se.chalmers.group7.viewport.tools;

import java.util.Map;
import java.util.Optional;
import se.chalmers.group7.common.input.Input;
import se.chalmers.group7.viewport.layers.Layer;
import se.chalmers.group7.viewport.rendering.LayerPreview;
import se.chalmers.group7.viewport.rendering.overlays.ScreenOverlay;
import se.chalmers.group7.viewport.tools.settings.ToolSettings;

/** interface for tools. */
public interface Tool {
  void onInput(Input input);

  void onSelected();

  void deactivate();

  ToolSettings getSettings();

  default Optional<Map<Layer, LayerPreview>> getLayerPreview() {
    return Optional.empty();
  }

  default Optional<ScreenOverlay> getScreenOverlay() {
    return Optional.empty();
  }
}
