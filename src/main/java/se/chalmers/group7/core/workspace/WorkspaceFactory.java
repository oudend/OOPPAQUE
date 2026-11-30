package se.chalmers.group7.core.workspace;

import static com.raylib.Colors.BLACK;

import se.chalmers.group7.core.layers.LayerManager;
import se.chalmers.group7.core.layers.PixelLayer;
import se.chalmers.group7.core.operations.OperationManager;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.tools.Brush;
import se.chalmers.group7.core.tools.Eraser;
import se.chalmers.group7.core.tools.PanningTool;
import se.chalmers.group7.core.tools.ToolManager;
import se.chalmers.group7.core.tools.move.MoveTool;

// can access all the package private methods to construct tools
public class WorkspaceFactory {
  public static Workspace create(int width, int height) {
    Workspace workspace = new Workspace(width, height);

    LayerManager layers = workspace.getLayerManager();
    OperationManager ops = workspace.getOperationManager();
    Camera cam = workspace.getCamera();
    ToolManager tools = workspace.getToolManager();

    tools.addTool(new Brush(ops, layers, cam, BLACK), "brush");
    tools.addTool(new Eraser(ops, layers, cam), "eraser");
    tools.addTool(new PanningTool(cam, ops), "pan");
    tools.addTool(new MoveTool(layers, ops, cam), "move");
    tools.setActive("brush");

    layers.addLayer(new PixelLayer(width, height));
    layers.setActiveLayer(0);

    return workspace;
  }

  // very temporary function just to make things work
  public static void addTools(Workspace workspace) {
    LayerManager layers = workspace.getLayerManager();
    OperationManager ops = workspace.getOperationManager();
    Camera cam = workspace.getCamera();
    ToolManager tools = workspace.getToolManager();

    tools.addTool(new Brush(ops, layers, cam, BLACK), "brush");
    tools.addTool(new Eraser(ops, layers, cam), "eraser");
    tools.addTool(new PanningTool(cam, ops), "pan");
    tools.addTool(new MoveTool(layers, ops, cam), "move");
    tools.setActive("brush");
  }
}
