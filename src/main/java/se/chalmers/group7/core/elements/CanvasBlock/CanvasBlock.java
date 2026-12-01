package se.chalmers.group7.core.elements.CanvasBlock;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import com.raylib.Raylib;
import java.util.ArrayList;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.tools.*;
import se.chalmers.group7.core.ui.model.LayoutBlock;
import se.chalmers.group7.core.workspace.Workspace;
import se.chalmers.group7.core.workspace.WorkspaceRenderer;

public class CanvasBlock extends LayoutBlock {
  private final WorkspaceRenderer renderer;

  public CanvasBlock(int width, int height, Workspace workspace) {
    this.actions = new ArrayList<>();
    this.width = width;
    this.height = height;
    this.renderer = new WorkspaceRenderer(workspace, width, height);

    resetView(workspace);
  }

  public void resetView(Workspace workspace) {
    // this feels a little cheaty but it's
    Camera camera = workspace.getCamera();

    camera.reset();
    camera.setX((workspace.getWidth() - width) * 0.5f);
    camera.setY((workspace.getHeight() - height) * 0.5f);

    // computes the minimum zoom so make sure the entire workspace is in view, regardless of aspect
    // ratio.
    float zoom =
        Math.min(
            (float) width / (float) workspace.getWidth(),
            (float) height / (float) workspace.getHeight());

    camera.zoomAt(width / 2f, height / 2f, zoom);

    render(); // render immediately so it draws initially without the input handler.

    // this renderer needs to be resized when the canvas is resized with this:
    //    this.renderer.resize(width, height);
  }

  public void render() {
    renderer.render();
  }

  public Texture getWorkspaceRender() {
    return renderer.getWorkspaceRender();
  }

  public void draw(int xPos, int yPos) {
    Texture texture = renderer.getTexture();
    if (texture == null) return;

    Raylib.Rectangle srcRect =
        new Raylib.Rectangle().x(0.0f).y(0.0f).width((float) width).height((float) -height);

    DrawTextureRec(texture, srcRect, new Vector2().x(xPos).y(yPos), WHITE);
  }
}
