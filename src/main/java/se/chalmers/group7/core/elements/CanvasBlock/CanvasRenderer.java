package se.chalmers.group7.core.elements.CanvasBlock;

import static com.raylib.Colors.WHITE;
import static com.raylib.Raylib.DrawTextureRec;
import static com.raylib.Raylib.GetMouseWheelMove;

import com.raylib.Raylib;
import se.chalmers.group7.core.registries.rendering.RenderContext;
import se.chalmers.group7.core.registries.rendering.RenderStrategy;

public class CanvasRenderer implements RenderStrategy<CanvasBlock> {
  @Override
  public void execute(CanvasBlock canvas, RenderContext context) {
    Raylib.Rectangle srcRect =
        new Raylib.Rectangle()
            .x(0.0f)
            .y(0.0f)
            .width((float) canvas.getWidth())
            .height((float) -canvas.getHeight());

    DrawTextureRec(
        canvas.getCompositeTexture().texture(),
        srcRect,
        new Raylib.Vector2().x(context.getContext().xPos()).y(context.getContext().yPos()),
        WHITE);

    canvas
        .getCamera()
        .zoomAt(
            canvas.getWidth() / 2f,
            canvas.getHeight() / 2f,
            Math.clamp(
                canvas.getCamera().getZoom()
                    + GetMouseWheelMove() * 0.1f * canvas.getCamera().getZoom(),
                0.2f,
                1000.0f));
  }
}
