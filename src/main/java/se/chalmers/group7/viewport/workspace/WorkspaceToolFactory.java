package se.chalmers.group7.viewport.workspace;

import com.raylib.Raylib;
import se.chalmers.group7.viewport.tools.Tool;
import se.chalmers.group7.viewport.tools.stroke.Brush;
import se.chalmers.group7.viewport.tools.stroke.Eraser;

/**
 * factory for creating tools for a workspace by injecting the dependencies through package-private
 * accessors
 */
public class WorkspaceToolFactory {
  public Tool createBrush(Workspace ws, Raylib.Color color) {
    return new Brush(ws.getOperationManager(), ws.getLayerManager(), ws.getCamera());
  }

  public Tool createEraser(Workspace ws) {
    return new Eraser(ws.getOperationManager(), ws.getLayerManager(), ws.getCamera());
  }
}
