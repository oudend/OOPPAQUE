package se.chalmers.group7.core.elements.LayerBar.LayerControls;

import se.chalmers.group7.core.input.MouseAction;
import se.chalmers.group7.core.workspace.Workspace;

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
