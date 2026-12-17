package se.chalmers.group7.editor.viewport.CanvasBlock;

import com.raylib.Raylib.Color;
import se.chalmers.group7.ui.input.MouseAction;
import se.chalmers.group7.viewport.tools.settings.ToolSettings;
import se.chalmers.group7.viewport.tools.stroke.CommonStrokeSettings;
import se.chalmers.group7.viewport.workspace.Workspace;
import se.chalmers.group7.viewport.workspace.WorkspaceListener;
import se.chalmers.group7.viewport.workspace.WorkspaceManager;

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

    ToolSettings toolSettings = workspace.getActiveTool().getSettings();

    toolSettings.updateSettingIfExists(CommonStrokeSettings.COLOR, color -> this.color);

    //    if (canvas.getToolManager().getActiveTool() instanceof ColorAdjustable adjustable) {
    //      adjustable.SetColor(this.color);
    //    }
  }

  @Override
  public void onWorkspaceChanged(Workspace oldWorkspace, Workspace newWorkspace) {
    this.workspace = newWorkspace;
  }
}
