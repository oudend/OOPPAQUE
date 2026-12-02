package se.chalmers.group7.core.elements.CanvasBlock;

import static com.raylib.Colors.WHITE;
import static com.raylib.Raylib.*;

import com.raylib.Raylib;
import se.chalmers.group7.core.modes.ScissorMode;
import se.chalmers.group7.core.registries.rendering.RenderContext;
import se.chalmers.group7.core.registries.rendering.RenderStrategy;

public class CanvasRenderer implements RenderStrategy<CanvasBlock> {
  @Override
  public void execute(CanvasBlock canvas, RenderContext context) {
    ScissorMode.disable();
    canvas.render();
    ScissorMode.enable();
    Texture texture = canvas.getRenderer().getTexture();
    if (texture == null) return;

    Raylib.Rectangle srcRect =
        new Raylib.Rectangle()
            .x(0.0f)
            .y(0.0f)
            .width((float) canvas.getWidth())
            .height((float) -canvas.getHeight());

    DrawTextureRec(
        texture,
        srcRect,
        new Vector2().x(context.getContext().xPos()).y(context.getContext().yPos()),
        WHITE);
  }
}
