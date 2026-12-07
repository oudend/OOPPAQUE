package se.chalmers.group7.core.elements.LayerBar.LayerControls;

import se.chalmers.group7.core.input.MouseAction;
import se.chalmers.group7.core.layers.PixelLayer;
import se.chalmers.group7.core.workspace.Workspace;

public class AAddLayer extends MouseAction {

  private final Workspace workspace;

  public AAddLayer(Workspace workspace) {
    this.workspace = workspace;
  }

  /** Changes the active tool. */
  @Override
  public void onMouseLeftDown() {
    workspace.addLayer(new PixelLayer(workspace.getWidth(), workspace.getHeight()));
  }
}
