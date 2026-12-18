package se.chalmers.group7.editor.layerbar.layerentry;

import se.chalmers.group7.ui.input.MouseAction;
import se.chalmers.group7.viewport.workspace.Workspace;

public class ASelectLayer extends MouseAction {
  private final Workspace workspace;
  private final int layer;

  public ASelectLayer(Workspace workspace, int layer) {
    this.workspace = workspace;
    this.layer = layer;
  }

  @Override
  public void onMouseLeftDown() {
    workspace.selectLayer(layer);
  }
}
