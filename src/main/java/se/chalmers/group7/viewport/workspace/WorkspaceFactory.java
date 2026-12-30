package se.chalmers.group7.viewport.workspace;

import se.chalmers.group7.viewport.camera.Camera;
import se.chalmers.group7.viewport.layers.LayerManager;
import se.chalmers.group7.viewport.layers.PixelLayer;
import se.chalmers.group7.viewport.operations.OperationManager;
import se.chalmers.group7.viewport.tools.PaintBucket;
import se.chalmers.group7.viewport.tools.PanningTool;
import se.chalmers.group7.viewport.tools.ToolID;
import se.chalmers.group7.viewport.tools.ToolManager;
import se.chalmers.group7.viewport.tools.bird.BirdTool;
import se.chalmers.group7.viewport.tools.move.MoveTool;
import se.chalmers.group7.viewport.tools.stroke.Brush;
import se.chalmers.group7.viewport.tools.stroke.Eraser;
import se.chalmers.group7.viewport.tools.stroke.LineTool;

/** factory responsible for constructing workspaces with accompanying tools. */
// can access all the package private methods to construct tools
public class WorkspaceFactory {
  public static Workspace create(int width, int height, Camera camera) {
    Workspace ws = new Workspace(width, height, camera); // , camera);

    LayerManager layers = ws.getLayerManager();
    OperationManager ops = ws.getOperationManager();
    Camera cam = ws.getCamera();
    ToolManager tools = ws.getToolManager();

    // temporarily the tools depend globally on the camera
    tools.addTool(new Brush(ops, layers, cam), ToolID.BRUSH);
    tools.addTool(new Eraser(ops, layers, cam), ToolID.ERASER);
    tools.addTool(new PanningTool(cam, ops), ToolID.PAN);
    tools.addTool(new MoveTool(ws, layers, ops), ToolID.MOVE);
    tools.addTool(new PaintBucket(ops, layers, cam), ToolID.PAINT_BUCKET);
    tools.addTool(new LineTool(ops, layers, cam), ToolID.LINE);
    tools.addTool(new BirdTool(ops, layers, cam), ToolID.BIRD);
    tools.setActive(ToolID.BRUSH);

    layers.addLayer(new PixelLayer(width, height));
    layers.setActiveLayer(0);

    return ws;
  }

  public static Workspace fromData(WorkspaceData data) {
    Workspace ws = Workspace.fromData(data); // , camera);

    LayerManager layers = ws.getLayerManager();
    OperationManager ops = ws.getOperationManager();
    Camera cam = ws.getCamera();
    ToolManager tools = ws.getToolManager();

    // temporarily the tools depend globally on the camera
    tools.addTool(new Brush(ops, layers, cam), "brush");
    tools.addTool(new Eraser(ops, layers, cam), "eraser");
    tools.addTool(new PanningTool(cam, ops), "pan");
    tools.addTool(new MoveTool(ws, layers, ops), "move");
    tools.addTool(new PaintBucket(ops, layers, cam), ToolID.PAINT_BUCKET);
    tools.addTool(new LineTool(ops, layers, cam), ToolID.LINE);
    tools.addTool(new BirdTool(ops, layers, cam), ToolID.BIRD);
    tools.setActive("brush");

    return ws;
  }
}
