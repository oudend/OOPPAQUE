package se.chalmers.group7.editor.layerbar.layercontrols;

import se.chalmers.group7.ui.input.MouseAction;
import se.chalmers.group7.viewport.workspace.Workspace;

public class ARemoveLayer extends MouseAction {

  private final Workspace workspace;

  public ARemoveLayer(Workspace workspace) {
    this.workspace = workspace;
  }

  /** Changes the active tool. */
  @Override
  public void onMouseLeftDown() {
    if (workspace.getActiveLayer().isEmpty()) return;
    workspace.removeLayer(workspace.getActiveLayer().get());
  }
}
