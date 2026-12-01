package se.chalmers.group7.core.elements.CanvasBlock;

import com.raylib.Raylib.Color;
import se.chalmers.group7.core.tools.ColorAdjustable;
import se.chalmers.group7.core.ui.model.MouseAction;
import se.chalmers.group7.core.workspace.Workspace;

/** action class responsible for changing the color of the actively selected tool. */
public class AChangeColor extends MouseAction {
  private final Workspace workspace;
  private final Color color;

  public AChangeColor(Workspace workspace, Color color) {
    this.workspace = workspace;
    this.color = color;
  }

  @Override
  public void onMouseLeftDown() {
    // Avoid crashing when "changing color" of eraser
    if (workspace.getActiveTool() instanceof ColorAdjustable adjustable) {
      adjustable.SetColor(this.color);
    }
  }
}
