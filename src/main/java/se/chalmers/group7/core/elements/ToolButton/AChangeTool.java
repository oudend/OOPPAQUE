package se.chalmers.group7.core.elements.ToolButton;

import se.chalmers.group7.core.input.MouseAction;
import se.chalmers.group7.core.workspace.Workspace;

/** Action for changing tool when clicking mouse-left. */
public class AChangeTool extends MouseAction {
  Workspace workspace;
  String toolId;

  /**
   * Creates an action that changes to a specified tool in a specified workspace
   *
   * @param workspace The workspace to change the tool in.
   * @param toolId The id of the tool to change to.
   * @see se.chalmers.group7.core.tools.ToolManager ToolManager
   */
  public AChangeTool(Workspace workspace, String toolId) {
    this.workspace = workspace;
    this.toolId = toolId;
  }

  /** Changes the active tool. */
  @Override
  public void onMouseLeftDown() {
    workspace.selectTool(toolId);
  }
}
