package se.chalmers.group7.editor.viewport.CanvasBlock;

import static com.raylib.Colors.WHITE;
import static com.raylib.Raylib.*;

import com.raylib.Raylib;
import java.util.HashMap;
import java.util.Map;
import se.chalmers.group7.ui.layout.Bounds;
import se.chalmers.group7.ui.rendering.registries.RenderContext;
import se.chalmers.group7.ui.rendering.registries.RenderStrategy;
import se.chalmers.group7.viewport.workspace.Workspace;
import se.chalmers.group7.viewport.workspace.WorkspaceRenderer;

/** Provides the rendering strategy for {@link CanvasBlock} instances. */
public class CanvasRenderer implements RenderStrategy<CanvasBlock> {
  private static final Map<Workspace, WorkspaceRenderer> renderers = new HashMap<>();

  /**
   * {@inheritDoc}
   *
   * <p>Renders the canvas and displays it at the position specified by the rendering context.
   * Nothing is drawn if no canvas texture is available.
   *
   * @param canvas The canvas block to render.
   * @param context {@inheritDoc}
   */
  @Override
  public void execute(CanvasBlock canvas, RenderContext context) {
    Bounds bounds = context.getContext().getStoredBounds().apply(canvas);

    WorkspaceRenderer renderer = renderers.get(canvas.getWorkspace());
    if (renderer == null) {
      renderer =
          new WorkspaceRenderer(canvas.getWorkspace(), canvas.getWidth(), canvas.getHeight());
      renderers.put(canvas.getWorkspace(), renderer);
    }
    renderer.render();
    Texture texture = renderer.getTexture();
    if (texture == null) return;

    Raylib.Rectangle srcRect =
        new Raylib.Rectangle()
            .x(0.0f)
            .y(0.0f)
            .width((float) canvas.getWidth())
            .height((float) -canvas.getHeight());

    DrawTextureRec(texture, srcRect, new Vector2().x(bounds.x()).y(bounds.y()), WHITE);
  }
}
