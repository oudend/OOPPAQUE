package se.chalmers.group7.editor.layerbar.layercontrols;

import se.chalmers.group7.ui.input.MouseAction;
import se.chalmers.group7.viewport.layers.PixelLayer;
import se.chalmers.group7.viewport.workspace.Workspace;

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
