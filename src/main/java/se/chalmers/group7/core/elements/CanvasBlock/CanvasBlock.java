package se.chalmers.group7.core.elements.CanvasBlock;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.tools.*;
import se.chalmers.group7.core.workspace.*;

/** main canvas for rendering the current workspace. */
public class CanvasBlock extends LayoutBlock implements WorkspaceListener {
  private WorkspaceRenderer renderer;
  private WorkspaceManager manager;
  private Workspace workspace;

  public CanvasBlock(int width, int height, WorkspaceManager workspaceManager) {
    this.width = width;
    this.height = height;

    //    this.workspace = workspace;
    //    this.renderer = new WorkspaceRenderer(workspace, width, height);

    manager = workspaceManager;
    workspaceManager.addListener(this);
    setWorkspace(workspaceManager.getWorkspace());

    resetView();
  }

  private void setWorkspace(Workspace workspace) {
    this.workspace = workspace;
    this.renderer = new WorkspaceRenderer(workspace, width, height);

    render();
  }

  @Override
  public void onWorkspaceChanged(Workspace oldWorkspace, Workspace newWorkspace) {
    setWorkspace(newWorkspace);
  }

  public void resetView() {
    // this feels a little cheaty but it's
    Camera camera = workspace.getCamera();

    camera.reset();
    //    Vector2 position = camera.screenToWorld(width*0.5f, height*0.5f);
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

  WorkspaceRenderer getRenderer() {
    return renderer;
  }

  public Workspace getWorkspace() {
    return workspace;
  }

  public void setWorkspaceData(WorkspaceData data) {
    manager.setWorkspace(WorkspaceFactory.fromData(data));
  }
}
