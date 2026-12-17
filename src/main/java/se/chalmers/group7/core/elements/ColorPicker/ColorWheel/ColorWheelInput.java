package se.chalmers.group7.core.elements.ColorPicker.ColorWheel;

import se.chalmers.group7.core.elements.ColorPicker.ColorWheel.ColorWheel.DragMode;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlockInput;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.input.InputType;
import se.chalmers.group7.core.registries.input.InputStrategyContext;

public class ColorWheelInput extends LayoutBlockInput<ColorWheel> {

  @Override
  public void execute(ColorWheel wheel, InputStrategyContext context) {
    Input input = context.getContext().input();

    if (input.type() != InputType.hold) return;

    if (!input.mouseLeft().hold()) {
      wheel.dragMode = DragMode.NONE;
      return;
    }

    if (wheel.getSize() <= 0) {
      wheel.dragMode = DragMode.NONE;
      return;
    }

    Point mouse =
        new Point(input.xPos() / (float) wheel.getSize(), input.yPos() / (float) wheel.getSize());

    if (input.mouseLeft().down()) {
      wheel.dragMode = getDragMode(wheel, mouse);
    }

    switch (wheel.dragMode) {
      case HUE -> processHue(wheel, mouse);
      case TRIANGLE -> processTriangle(wheel, mouse);
      case NONE -> {}
    }
  }

  private DragMode getDragMode(ColorWheel wheel, Point mouse) {
    float distanceSquared = mouse.distanceSquared(new Point(0.5f, 0.5f));
    float innerRadius = wheel.getInnerSize() / (2f * wheel.getSize());

    if (distanceSquared > 0.25f) return DragMode.NONE;

    if (distanceSquared >= innerRadius * innerRadius) return DragMode.HUE;

    Triangle triangle = getTriangle(wheel);
    Weights weights = getWeights(triangle, mouse);

    return weights != null && weights.isInside() ? DragMode.TRIANGLE : DragMode.NONE;
  }

  private void processHue(ColorWheel wheel, Point mouse) {
    float dx = mouse.x() - 0.5f;
    float dy = 0.5f - mouse.y();

    // Hue is undefined at the center, so retain the current angle there.
    if (dx == 0f && dy == 0f) return;

    wheel.setCurrentAngle((float) Math.atan2(dy, dx));
  }

  private void processTriangle(ColorWheel wheel, Point mouse) {
    Triangle triangle = getTriangle(wheel);
    Weights weights = getWeights(triangle, mouse);

    if (weights == null) return;

    // Constrain the drag to the nearest point on the triangle.
    if (!weights.isInside()) {
      weights = getWeights(triangle, closestPointOnTriangle(triangle, mouse));
      if (weights == null) return;
    }

    float h = Math.max(0f, weights.hue());
    float b = Math.max(0f, weights.black());
    float w = Math.max(0f, weights.white());
    float total = h + b + w;

    if (total <= 0f) return;

    float value = (h + w) / total;
    float saturation = h + w > 0.000001f ? h / (h + w) : 0f;

    wheel.setSaturation(saturation);
    wheel.setValue(value);
  }

  private Triangle getTriangle(ColorWheel wheel) {
    float radius = wheel.getInnerSize() / (2f * wheel.getSize());
    double angle = wheel.getCurrentAngle();
    double diff = Math.PI * 2.0 / 3.0;

    return new Triangle(
        pointAtAngle(radius, angle),
        pointAtAngle(radius, angle + diff),
        pointAtAngle(radius, angle - diff));
  }

  private Point pointAtAngle(float radius, double angle) {
    return new Point(
        0.5f + (float) Math.cos(angle) * radius, 0.5f - (float) Math.sin(angle) * radius);
  }

  private Weights getWeights(Triangle triangle, Point point) {
    Point h = triangle.hue();
    Point b = triangle.black();
    Point w = triangle.white();

    float denominator = (b.y() - w.y()) * (h.x() - w.x()) + (w.x() - b.x()) * (h.y() - w.y());

    if (Math.abs(denominator) < 0.000001f) return null;

    float hue =
        ((b.y() - w.y()) * (point.x() - w.x()) + (w.x() - b.x()) * (point.y() - w.y()))
            / denominator;

    float black =
        ((w.y() - h.y()) * (point.x() - w.x()) + (h.x() - w.x()) * (point.y() - w.y()))
            / denominator;

    return new Weights(hue, black, 1f - hue - black);
  }

  private Point closestPointOnTriangle(Triangle triangle, Point point) {
    Point hb = closestPointOnSegment(triangle.hue(), triangle.black(), point);
    Point bw = closestPointOnSegment(triangle.black(), triangle.white(), point);
    Point wh = closestPointOnSegment(triangle.white(), triangle.hue(), point);

    Point closest = hb;
    if (bw.distanceSquared(point) < closest.distanceSquared(point)) closest = bw;
    if (wh.distanceSquared(point) < closest.distanceSquared(point)) closest = wh;
    return closest;
  }

  private Point closestPointOnSegment(Point a, Point b, Point point) {
    float dx = b.x() - a.x();
    float dy = b.y() - a.y();
    float lengthSquared = dx * dx + dy * dy;

    if (lengthSquared == 0f) return a;

    float t = ((point.x() - a.x()) * dx + (point.y() - a.y()) * dy) / lengthSquared;
    t = Math.clamp(t, 0f, 1f);

    return new Point(a.x() + t * dx, a.y() + t * dy);
  }

  private record Point(float x, float y) {
    float distanceSquared(Point other) {
      float dx = x - other.x();
      float dy = y - other.y();
      return dx * dx + dy * dy;
    }
  }

  private record Triangle(Point hue, Point black, Point white) {}

  private record Weights(float hue, float black, float white) {
    boolean isInside() {
      return hue >= -0.0001f && black >= -0.0001f && white >= -0.0001f;
    }
  }
}
