package se.chalmers.group7.viewport.alignment;

import static com.raylib.Colors.*;

import com.raylib.Raylib;
import java.util.ArrayList;
import java.util.List;
import se.chalmers.group7.viewport.camera.Camera;
import se.chalmers.group7.viewport.rendering.overlays.ScreenOverlay;

/** overlay for rendering alignment lines. */
public class AlignmentGuideRenderer implements ScreenOverlay {
  private List<AlignmentLine> lines = new ArrayList<>();

  public AlignmentGuideRenderer() {}

  public void setLines(List<AlignmentLine> lines) {
    this.lines = new ArrayList<>(lines);
  }

  public List<AlignmentLine> getLines() {
    return lines;
  }

  /**
   * renders the given alignment line.
   *
   * @param camera camera perspective to render from.
   * @param line line to render.
   * @param width screen width.
   * @param height screen height.
   */
  private void renderLine(Camera camera, AlignmentLine line, int width, int height) {
    int projectionRadius = Math.max(width, height) * 2;

    Raylib.Vector2 c = new Raylib.Vector2().x(width / 2f).y(height / 2f);

    Raylib.Vector2 l = camera.worldToScreen(line.x(), line.y());

    double angle = Math.toRadians(line.angle());

    // Direction vector of the line
    double dx = Math.cos(angle);
    double dy = Math.sin(angle);

    // Vector from circle center to line point
    double fx = l.x() - c.x();
    double fy = l.y() - c.y();

    // Quadratic coefficients
    double a = dx * dx + dy * dy;
    double b = 2 * (fx * dx + fy * dy);
    double c1 = fx * fx + fy * fy - projectionRadius * projectionRadius;

    // Discriminant
    double discriminant = b * b - 4 * a * c1;

    // No intersection (or only one tangent intersection)
    if (discriminant <= 0) {
      return;
    }

    double sqrtD = Math.sqrt(discriminant);

    // Two intersection distances along the line
    double t1 = (-b - sqrtD) / (2 * a);
    double t2 = (-b + sqrtD) / (2 * a);

    // Intersection points
    double x1 = l.x() + t1 * dx;
    double y1 = l.y() + t1 * dy;

    double x2 = l.x() + t2 * dx;
    double y2 = l.y() + t2 * dy;

    Raylib.Color color =
        Raylib.ColorLerp(GREEN, RED, 1f - Math.abs((line.angle() % 180f) / 90f - 1f));

    Raylib.DrawLine((int) x1, (int) y1, (int) x2, (int) y2, color);
  }

  @Override
  public void render(Camera camera, int width, int height) {
    if (lines.isEmpty()) return;

    for (AlignmentLine line : lines) {
      renderLine(camera, line, width, height);
    }
  }
}
