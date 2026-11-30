package se.chalmers.group7.core.workspace;

import java.util.List;
import se.chalmers.group7.core.layers.Layer;
import se.chalmers.group7.core.layers.LayerManager;
import se.chalmers.group7.core.operations.OperationManager;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.tools.Tool;
import se.chalmers.group7.core.tools.ToolManager;
import se.chalmers.group7.core.tools.ToolOverlaySource;
import se.chalmers.group7.core.ui.controller.Input;

public class Workspace {
  private LayerManager layerManager = new LayerManager();
  private ToolManager toolManager = new ToolManager();
  private OperationManager operationManager = new OperationManager();
  private Camera camera;
  private int width;
  private int height;

  public Workspace(int width, int height) {
    this.width = width;
    this.height = height;
    camera = new Camera(width, height);
  }

  private Workspace(WorkspaceData data) {
    this.width = data.width();
    this.height = data.height();
    camera = Camera.fromData(data.cameraData());
    layerManager = LayerManager.fromLayerData(data.layerData());
    layerManager.setActiveLayer(data.activeLayerIndex());
  }

  public static Workspace fromData(WorkspaceData data) {
    return new Workspace(data);
  }

  // this data should not be able to mutate the Workspace in any way!
  public WorkspaceData getData() {
    return new WorkspaceData(
        width,
        height,
        layerManager.getLayerData(),
        layerManager.getActiveLayerIndex(),
        camera.getData());
  }

  // package private getters
  LayerManager getLayerManager() {
    return layerManager;
  }

  OperationManager getOperationManager() {
    return operationManager;
  }

  ToolManager getToolManager() {
    return toolManager;
  }

  ToolOverlaySource getToolOverlaySource() {
    return toolManager;
  }

  // public api

  public int getWidth() {
    return width;
  }

  public int getHeight() {
    return height;
  }

  public void addLayer(Layer layer) {
    layerManager.addLayer(layer);
  }

  public List<Layer> getLayers() {
    return layerManager.getLayers();
  }

  public Camera getCamera() {
    return camera;
  }

  public void selectTool(String id) {
    toolManager.setActive(id);
  }

  public Tool getActiveTool() {
    return toolManager.getActiveTool();
  }

  public void undo() {
    operationManager.undo();
  }

  public void redo() {
    operationManager.redo();
  }

  // not very nice since the workspace shouldn't be coupled with Input stuff, but it works for now
  public void handleToolInput(Input input) {
    toolManager.onInput(input);
  }
}
