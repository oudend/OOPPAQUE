package se.chalmers.group7.core.elements.CanvasBlock;

import com.raylib.Raylib.Color;
import java.util.Optional;
import se.chalmers.group7.core.input.MouseAction;
import se.chalmers.group7.core.tools.settings.ToolSettings;
import se.chalmers.group7.core.tools.stroke.CommonStrokeSettings;
import se.chalmers.group7.core.workspace.Workspace;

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

    Optional<ToolSettings> toolSettings = workspace.getActiveTool().getSettings();

    if (toolSettings.isEmpty()) return;

    toolSettings.get().updateSettingIfExists(CommonStrokeSettings.COLOR, color -> this.color);

    //    if (canvas.getToolManager().getActiveTool() instanceof ColorAdjustable adjustable) {
    //      adjustable.SetColor(this.color);
    //    }
  }
}
