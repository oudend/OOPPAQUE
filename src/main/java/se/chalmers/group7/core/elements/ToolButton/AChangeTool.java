package se.chalmers.group7.core.elements.ToolButton;

import se.chalmers.group7.core.ui.model.MouseAction;
import se.chalmers.group7.core.workspace.Workspace;

public class AChangeTool extends MouseAction {
  Workspace workspace;
  String toolId;

  public AChangeTool(Workspace workspace, String toolId) {
    this.workspace = workspace;
    this.toolId = toolId;
  }

  @Override
  public void onMouseLeftDown() {
    workspace.selectTool(toolId);
  }
}
