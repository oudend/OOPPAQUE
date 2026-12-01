package se.chalmers.group7.core.elements.CanvasBlock;

import static com.raylib.Colors.WHITE;
import static com.raylib.Raylib.DrawTextureRec;
import static com.raylib.Raylib.GetMouseWheelMove;

import com.raylib.Raylib;
import se.chalmers.group7.core.registries.rendering.BaseRenderStrategy;

public class CanvasRenderer extends BaseRenderStrategy<CanvasBlock> {
  @Override
  public void draw(CanvasBlock canvas, int xPos, int yPos) {
    Raylib.Rectangle srcRect =
        new Raylib.Rectangle()
            .x(0.0f)
            .y(0.0f)
            .width((float) canvas.getWidth())
            .height((float) -canvas.getHeight());

    DrawTextureRec(
        canvas.getCompositeTexture().texture(),
        srcRect,
        new Raylib.Vector2().x(xPos).y(yPos),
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
