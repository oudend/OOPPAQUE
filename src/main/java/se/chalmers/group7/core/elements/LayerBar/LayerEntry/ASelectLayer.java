package se.chalmers.group7.core.elements.LayerBar.LayerEntry;

import se.chalmers.group7.core.input.MouseAction;
import se.chalmers.group7.core.workspace.Workspace;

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
