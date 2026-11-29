package se.chalmers.group7.core.workspace;

import com.raylib.Raylib;
import se.chalmers.group7.core.tools.Brush;
import se.chalmers.group7.core.tools.Eraser;
import se.chalmers.group7.core.tools.Tool;

/** The type Workspace tool factory. */
public class WorkspaceToolFactory {
  public Tool createBrush(Workspace ws, Raylib.Color color) {
    return new Brush(ws.getOperationManager(), ws.getLayerManager(), ws.getCamera(), color);
  }

  public Tool createEraser(Workspace ws) {
    return new Eraser(ws.getOperationManager(), ws.getLayerManager(), ws.getCamera());
  }
}
