package se.chalmers.group7.core.elements.ColorPicker.ColorWheel;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import se.chalmers.group7.core.layout.Bounds;
import se.chalmers.group7.core.modes.ShaderMode;
import se.chalmers.group7.core.registries.rendering.DrawContext;
import se.chalmers.group7.core.registries.rendering.RenderContext;
import se.chalmers.group7.core.registries.rendering.RenderStrategy;

// heavily inspired by this:
// https://www.raylib.com/examples/shapes/loader.html?name=shapes_rlgl_color_wheel
public class ColorWheelRenderer implements RenderStrategy<ColorWheel> {
  /**
   * {@inheritDoc}
   *
   * <p>Renders the image at the position specified by the rendering context, scaled to the
   * dimensions returned by the block.
   *
   * @param colorWheel The color wheel to render.
   * @param renderContext {@inheritDoc}
   */
  @Override
  public void execute(ColorWheel colorWheel, RenderContext renderContext) {
    DrawContext context = renderContext.getContext();

    Bounds bounds = context.getStoredBounds().apply(colorWheel);

    int xPos = bounds.x();
    int yPos = bounds.y();

    int size = colorWheel.getSize();

    Vector2 center = new Vector2().x(xPos + size * 0.5f).y(yPos + size * 0.5f);

    Shader shader = colorWheel.shader;

    ShaderMode.begin(shader);

    DrawTextureRec(
        colorWheel.canvas.texture(),
        new Rectangle().x(0).y(0).width(size).height(-size),
        new Vector2().x(xPos).y(yPos),
        WHITE);

    ShaderMode.end();

    double radiansDiff = PI * 2d / 3d;

    Vector2 point =
        new Vector2()
            .x((float) Math.cos(colorWheel.getCurrentAngle()))
            .y((float) Math.sin(colorWheel.getCurrentAngle()));
    Vector2 point2 =
        new Vector2()
            .x((float) Math.cos(colorWheel.getCurrentAngle() + radiansDiff))
            .y((float) Math.sin(colorWheel.getCurrentAngle() + radiansDiff));
    Vector2 point3 =
        new Vector2()
            .x((float) Math.cos(colorWheel.getCurrentAngle() - radiansDiff))
            .y((float) Math.sin(colorWheel.getCurrentAngle() - radiansDiff));

    float angleNonRadian = (float) ((colorWheel.getCurrentAngle() / (2.0f * PI)) * 360.0f);

    Vector2 worldPoint =
        new Vector2()
            .x(center.x() + point.x() * colorWheel.getInnerSize() * 0.5f)
            .y(center.y() - point.y() * colorWheel.getInnerSize() * 0.5f);
    Vector2 worldPoint2 =
        new Vector2()
            .x(center.x() + point2.x() * colorWheel.getInnerSize() * 0.5f)
            .y(center.y() - point2.y() * colorWheel.getInnerSize() * 0.5f);
    Vector2 worldPoint3 =
        new Vector2()
            .x(center.x() + point3.x() * colorWheel.getInnerSize() * 0.5f)
            .y(center.y() - point3.y() * colorWheel.getInnerSize() * 0.5f);

    Color color1 = ColorFromHSV(angleNonRadian, 1.0f, 1.0f);

    rlBegin(RL_TRIANGLES);
    rlColor4ub(color1.r(), color1.g(), color1.b(), color1.a());
    rlVertex2f(
        center.x() + point.x() * colorWheel.getInnerSize() * 0.5f,
        center.y() - point.y() * colorWheel.getInnerSize() * 0.5f);
    rlColor4f(0, 0, 0, 1.0f);
    rlVertex2f(
        center.x() + point2.x() * colorWheel.getInnerSize() * 0.5f,
        center.y() - point2.y() * colorWheel.getInnerSize() * 0.5f);
    rlColor4f(1, 1, 1, 1.0f);
    rlVertex2f(
        center.x() + point3.x() * colorWheel.getInnerSize() * 0.5f,
        center.y() - point3.y() * colorWheel.getInnerSize() * 0.5f);
    rlEnd();

    float colorCircleRadius = (colorWheel.getSize() - colorWheel.getInnerSize()) * 0.5f * 0.5f;
    float colorCircleDistance = colorWheel.getInnerSize() * 0.5f + colorCircleRadius;
    Vector2 colorCirclePoint =
        new Vector2()
            .x(center.x() + point.x() * colorCircleDistance)
            .y(center.y() - point.y() * colorCircleDistance);

    DrawCircleLinesEx(colorCirclePoint, colorCircleRadius, 3f, BLACK);
    DrawCircleLinesEx(colorCirclePoint, colorCircleRadius, 2f, WHITE);

    Vector2 triangleCirclePoint =
        Vector2Lerp(worldPoint, worldPoint3, 1.0f - colorWheel.getSaturation());

    triangleCirclePoint =
        Vector2Lerp(triangleCirclePoint, worldPoint2, 1.0f - colorWheel.getValue());

    DrawCircleLinesEx(triangleCirclePoint, colorCircleRadius, 3f, BLACK);
    DrawCircleLinesEx(triangleCirclePoint, colorCircleRadius, 2f, WHITE);
  }
}
