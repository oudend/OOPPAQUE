package se.chalmers.group7.core.tools.stroke;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import com.raylib.*;
import com.raylib.Raylib.*;
import se.chalmers.group7.core.canvas.BlendingMode;
import se.chalmers.group7.core.canvas.utils.RaylibBlendModes;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.rendering.overlays.ScreenOverlay;
import se.chalmers.group7.core.tools.ColorAdjustable;
import se.chalmers.group7.core.tools.OpacityAdjustable;
import se.chalmers.group7.core.tools.Resizable;
import se.chalmers.group7.core.tools.Tool;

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
    float radius = 1f;
    float opacity = 1f;

    Color color = WHITE;

    if (tool instanceof Resizable adjustable) {
      radius = adjustable.getSize().getValue() * camera.getZoom();
    }

    if (tool instanceof OpacityAdjustable adjustable) {
      opacity = adjustable.getOpacity().getValue();
    }

    if (tool instanceof ColorAdjustable adjustable) {
      color = adjustable.GetColor().getValue();
    }

    RaylibBlendModes.applyBlendMode(BlendingMode.NORMAL);
    DrawCircleLinesEx(point, radius, 6f, ColorAlpha(BLACK, opacity));
    DrawCircleLinesEx(point, radius, 3f, ColorAlpha(color, opacity));
    EndBlendMode();
  }
}
