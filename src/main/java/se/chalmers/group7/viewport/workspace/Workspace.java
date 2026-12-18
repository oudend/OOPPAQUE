package se.chalmers.group7.viewport.workspace;

import java.util.List;
import java.util.Optional;
import se.chalmers.group7.common.input.Input;
import se.chalmers.group7.viewport.camera.Camera;
import se.chalmers.group7.viewport.layers.Layer;
import se.chalmers.group7.viewport.layers.LayerManager;
import se.chalmers.group7.viewport.operations.OperationManager;
import se.chalmers.group7.viewport.tools.Tool;
import se.chalmers.group7.viewport.tools.ToolManager;
import se.chalmers.group7.viewport.tools.ToolOverlaySource;

/** Container storing all the relevant information for a "workspace". */
public class Workspace {
  private LayerManager layerManager = new LayerManager();
  private ToolManager toolManager = new ToolManager();
  private OperationManager operationManager = new OperationManager();
  private Camera camera;
  private int width;
  private int height;

  /**
   * @param width the width of the workspace.
   * @param height the height of the workspace.
   * @param camera the camera of the workspace.
   * @see Camera
   */
  public Workspace(int width, int height, Camera camera) {
    this.width = width;
    this.height = height;
    this.camera = camera;
  }

  /**
   * creates a workspace from the given data. Used by {@link #fromData(WorkspaceData)}
   *
   * @param data the data of the workspace
   */
  private Workspace(WorkspaceData data) {
    this.width = data.width();
    this.height = data.height();
    camera = Camera.fromData(data.cameraData());
    layerManager = LayerManager.fromLayerData(data.layerData());
    layerManager.setActiveLayer(data.activeLayerIndex());
  }

  /**
   * creates a new workspace with the given data.
   *
   * @param data to create workspace from.
   * @return the workspace that was created from the data.
   * @see WorkspaceData
   */
  public static Workspace fromData(WorkspaceData data) {
    return new Workspace(data);
  }

  /**
   * creates a snapshot of the current workspace:s data.
   *
   * @return the current data of the workspace.
   * @see WorkspaceData
   */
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

  /**
   * adds the provided layer to the workspaces layer manager.
   *
   * @param layer the layer to add.
   * @see Layer
   * @see LayerManager
   */
  public void addLayer(Layer layer) {
    layerManager.addLayer(layer);
  }

  public void removeLayer(Layer layer) {
    layerManager.removeLayer(layer);
  }

  public void removeLayer(int layerIndex) {
    layerManager.removeLayer(layerIndex);
  }

  public void swapLayers(int i, int j) {
    layerManager.swapLayers(i, j);
  }

  /**
   * @return all the layers in the workspace in order of rendering.
   */
  public List<Layer> getLayers() {
    return layerManager.getLayers();
  }

  public Optional<Layer> getActiveLayer() {
    return layerManager.getActiveLayer();
  }

  public int getActiveLayerIndex() {
    return layerManager.getActiveLayerIndex();
  }

  public Camera getCamera() {
    return camera;
  }

  /**
   * selects the tool with id.
   *
   * @param id the id of the tool to select.
   */
  public void selectTool(String id) {
    toolManager.setActive(id);
  }

  /**
   * @return the active/selected tool.
   */
  public Tool getActiveTool() {
    return toolManager.getActiveTool();
  }

  public String getActiveToolId() {
    return toolManager.getActive();
  }

  public Iterable<Tool> getLoadedTools() {
    return toolManager.getTools();
  }

  public void undo() {
    operationManager.undo();
  }

  public void redo() {
    operationManager.redo();
  }

  public Optional<OperationManager.ActiveOperation> getActiveOperation() {
    return operationManager.getActive();
  }

  /**
   * @param input the input to send to the tools.
   */
  // not very nice since the workspace shouldn't be coupled with Input stuff, but it works for now
  public void handleToolInput(Input input) {
    toolManager.onInput(input);
  }

  public void selectLayer(int layer) {
    layerManager.setActiveLayer(layer);
  }
}
