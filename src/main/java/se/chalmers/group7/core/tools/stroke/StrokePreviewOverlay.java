package se.chalmers.group7.core.tools.stroke;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import com.raylib.*;
import com.raylib.Raylib.*;
import se.chalmers.group7.core.canvas.BlendingMode;
import se.chalmers.group7.core.canvas.utils.RaylibBlendModes;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.rendering.overlays.ScreenOverlay;
import se.chalmers.group7.core.tools.Tool;
import se.chalmers.group7.core.tools.settings.ToolSettings;

public class StrokePreviewOverlay implements ScreenOverlay {
  private Tool tool;
  private Vector2 point = Vector2Zero();

  public StrokePreviewOverlay(Tool tool) {
    this.tool = tool;
  }

  public void setMousePosition(Vector2 point) {
    this.point = point;
  }

  @Override
  public void render(Camera camera, int width, int height) {
    if (tool.getSettings().isEmpty()) return;

    ToolSettings settings = tool.getSettings().get();

    float radius = settings.getSettingValue(CommonStrokeSettings.SIZE, 1f) * camera.getZoom();
    float opacity = settings.getSettingValue(CommonStrokeSettings.OPACITY, 1f);
    Color color = settings.getSettingValue(CommonStrokeSettings.COLOR, WHITE);

    RaylibBlendModes.applyBlendMode(BlendingMode.NORMAL);
    DrawCircleLinesEx(point, radius, 6f, ColorAlpha(BLACK, opacity));
    DrawCircleLinesEx(point, radius, 3f, ColorAlpha(color, opacity));
    EndBlendMode();
  }
}
