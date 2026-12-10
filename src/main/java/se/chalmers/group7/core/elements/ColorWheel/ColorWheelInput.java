package se.chalmers.group7.core.elements.ColorWheel;

import static com.raylib.Raylib.*;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlockInput;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.registries.input.InputContext;

public class ColorWheelInput extends LayoutBlockInput<ColorWheel> {

  @Override
  public void execute(ColorWheel wheel, InputContext context) {
    Input input = context.getContext();

    if (!input.mouseLeft().hold()) {
      wheel.isActive = false;
      return;
    }

    float mouseX = input.xPos();
    float mouseY = input.yPos();

    float center = wheel.getSize() * 0.5f;
    float radius = wheel.getSize() * 0.5f;

    float dx = mouseX - center;
    float dy = center - mouseY;

    float distance = (float) Math.sqrt(dx * dx + dy * dy);

    // Check whether the mouse is inside the circular wheel.
    if (distance > radius) {
      return;
    }

    wheel.isActive = true;

    if (distance < wheel.getInnerSize() * 0.5f) {
      processTriangle(wheel, mouseX, mouseY);
      return;
    }

    float angle = (float) Math.atan2(dy, dx);

    wheel.setCurrentAngle(angle);
  }

  // ai math
  private void processTriangle(ColorWheel wheel, float x, float y) {
    float size = wheel.getSize();

    // Mouse position in normalized wheel coordinates.
    float px = x / size;
    float py = y / size;

    float radius = wheel.getInnerSize() / (2.0f * size);

    double angle = wheel.getCurrentAngle();
    double diff = Math.PI * 2.0 / 3.0;

    // Hue vertex
    float hx = 0.5f + (float) Math.cos(angle) * radius;
    float hy = 0.5f - (float) Math.sin(angle) * radius;

    // Black vertex
    float bx = 0.5f + (float) Math.cos(angle + diff) * radius;
    float by = 0.5f - (float) Math.sin(angle + diff) * radius;

    // White vertex
    float wx = 0.5f + (float) Math.cos(angle - diff) * radius;
    float wy = 0.5f - (float) Math.sin(angle - diff) * radius;

    // Calculate barycentric coordinates.
    float denominator = (by - wy) * (hx - wx) + (wx - bx) * (hy - wy);

    if (Math.abs(denominator) < 0.000001f) {
      return;
    }

    float h = ((by - wy) * (px - wx) + (wx - bx) * (py - wy)) / denominator;

    float b = ((wy - hy) * (px - wx) + (hx - wx) * (py - wy)) / denominator;

    float w = 1.0f - h - b;

    // Only process points inside the triangle.
    if (h < -0.0001f || b < -0.0001f || w < -0.0001f) {
      return;
    }

    // Remove small floating-point errors.
    h = Math.max(0.0f, h);
    b = Math.max(0.0f, b);
    w = Math.max(0.0f, w);

    float value = h + w;
    float saturation = value > 0.000001f ? h / value : 0.0f;

    wheel.setSaturation(saturation);
    wheel.setValue(value);
  }
}
