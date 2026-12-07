package se.chalmers.group7.core.elements.CanvasBlock;

import com.raylib.Raylib.Color;
import se.chalmers.group7.core.input.MouseAction;
import se.chalmers.group7.core.tools.ColorAdjustable;
import se.chalmers.group7.core.workspace.Workspace;
import se.chalmers.group7.core.workspace.WorkspaceListener;
import se.chalmers.group7.core.workspace.WorkspaceManager;

/** action class responsible for changing the color of the actively selected tool. */
public class AChangeColor extends MouseAction implements WorkspaceListener {
  private Workspace workspace;
  private final Color color;

  public AChangeColor(WorkspaceManager workspaceManager, Color color) {
    this.workspace = workspaceManager.getWorkspace();
    workspaceManager.addListener(this);
    this.color = color;
  }

  @Override
  public void onMouseLeftDown() {
    // Avoid crashing when "changing color" of eraser
    if (workspace.getActiveTool() instanceof ColorAdjustable adjustable) {
      adjustable.SetColor(this.color);
    }
  }

  @Override
  public void onWorkspaceChanged(Workspace oldWorkspace, Workspace newWorkspace) {
    this.workspace = newWorkspace;
  }
}
