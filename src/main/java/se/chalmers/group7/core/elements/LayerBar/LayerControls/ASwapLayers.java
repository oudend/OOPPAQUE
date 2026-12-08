package se.chalmers.group7.core.elements.LayerBar.LayerControls;

import com.raylib.Raylib;
import se.chalmers.group7.core.input.Action;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.workspace.Workspace;

public class ASwapLayers implements Action {

  private final Workspace workspace;

  public ASwapLayers(Workspace workspace) {
    this.workspace = workspace;
  }

  @Override
  public void executeAction(Input input) {
    if (workspace.getActiveLayer().isEmpty()) return;

    int index = workspace.getActiveLayerIndex();

    if (Raylib.IsKeyPressed(Raylib.KEY_DOWN)) {
      LayerControlsUtils.swapDown(workspace);
    } else if (Raylib.IsKeyPressed(Raylib.KEY_UP)) {
      LayerControlsUtils.swapUp(workspace);
    }
  }
}
