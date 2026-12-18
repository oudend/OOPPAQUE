package se.chalmers.group7.editor.toolbar.toolbutton;

import se.chalmers.group7.ui.input.MouseAction;
import se.chalmers.group7.viewport.tools.ToolManager;
import se.chalmers.group7.viewport.workspace.Workspace;
import se.chalmers.group7.viewport.workspace.WorkspaceListener;
import se.chalmers.group7.viewport.workspace.WorkspaceManager;

/** Action for changing tool when clicking mouse-left. */
public class AChangeTool extends MouseAction implements WorkspaceListener {
  Workspace workspace;
  String toolId;

  /**
   * Creates an action that changes to a specified tool in a specified workspace
   *
   * @param workspaceManager The workspace to change the tool in.
   * @param toolId The id of the tool to change to.
   * @see ToolManager ToolManager
   */
  public AChangeTool(WorkspaceManager workspaceManager, String toolId) {
    this.workspace = workspaceManager.getWorkspace();
    workspaceManager.addListener(this);
    this.toolId = toolId;
  }

  /** Changes the active tool. */
  @Override
  public void onMouseLeftDown() {
    workspace.selectTool(toolId);
  }

  @Override
  public void onWorkspaceChanged(Workspace oldWorkspace, Workspace newWorkspace) {
    this.workspace = newWorkspace;
  }
}
