package se.chalmers.group7.editor.layerbar.layercontrols;

import static com.raylib.Raylib.KEY_DOWN;
import static com.raylib.Raylib.KEY_UP;

import se.chalmers.group7.common.input.Button;
import se.chalmers.group7.common.input.Input;
import se.chalmers.group7.common.input.InputType;
import se.chalmers.group7.ui.input.Action;
import se.chalmers.group7.viewport.workspace.Workspace;

public class ASwapLayers implements Action {

  private final Workspace workspace;

  public ASwapLayers(Workspace workspace) {
    this.workspace = workspace;
  }

  @Override
  public void executeAction(Input input) {
    if (input.type() != InputType.normal) return;

    if (workspace.getActiveLayer().isEmpty()) return;

    int index = workspace.getActiveLayerIndex();

    if (input.keys().getOrDefault(KEY_DOWN, new Button()).down()) {
      LayerControlsUtils.swapDown(workspace);
    } else if (input.keys().getOrDefault(KEY_UP, new Button()).down()) {
      LayerControlsUtils.swapUp(workspace);
    }
  }
}
