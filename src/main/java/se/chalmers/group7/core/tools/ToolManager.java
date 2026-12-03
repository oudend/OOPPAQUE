package se.chalmers.group7.core.tools;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.layers.Layer;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.rendering.LayerPreview;

public class ToolManager implements ToolOverlaySource {

  private String active;

  private final Map<String, Tool> tools = new HashMap<>();

  private Map<Layer, LayerPreview> layerPreviews;

  public ToolManager() {}

  public void addTool(Tool tool, String id) {
    if (active == null) active = id;

    tools.put(id, tool);
  }

  public void setActive(String id) {
    if (!tools.containsKey(id)) throw new RuntimeException("tool id not defined");

    if (active != null) getActiveTool().deactivate();

    active = id;

    getActiveTool().onSelected();
  }

  public String getActive() {
    return active;
  }

  // TODO: very very temporary change below
  public Tool getActiveTool() {
    return tools.get(active);
  }

  public Iterable<Tool> getTools() {
    return tools.values();
  }

  public void onInput(Input input) {
    getActiveTool().onInput(input);
  }

  //  public Optional<LayerPreview> getActiveLayerPreview() {
  //    Tool activeTool = getActiveTool();
  //    return activeTool != null ? activeTool.getLayerPreview() : Optional.empty();
  //  }

  @Override
  public Optional<Map<Layer, LayerPreview>> getLayerPreviews() {
    return getActiveTool().getLayerPreview();
  }

  public void renderOverlay(Camera camera, int width, int height) {
    Tool activeTool = getActiveTool();
    if (activeTool != null) {
      activeTool.getScreenOverlay().ifPresent(overlay -> overlay.render(camera, width, height));
    }
  }
}
