package se.chalmers.group7.core.tools;

import java.util.Map;
import java.util.Optional;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.layers.Layer;
import se.chalmers.group7.core.rendering.LayerPreview;
import se.chalmers.group7.core.rendering.overlays.ScreenOverlay;
import se.chalmers.group7.core.tools.settings.ToolSettings;

/** interface for tools. */
public interface Tool {
  void onInput(Input input);

  void onSelected();

  void deactivate();

  default Optional<ToolSettings> getSettings() {
    return Optional.empty();
  }

  default Optional<Map<Layer, LayerPreview>> getLayerPreview() {
    return Optional.empty();
  }

  default Optional<ScreenOverlay> getScreenOverlay() {
    return Optional.empty();
  }
}
