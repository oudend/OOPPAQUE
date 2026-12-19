package se.chalmers.group7.editor.viewport.CanvasBlock;

import se.chalmers.group7.ui.common.block.LayoutBlock;
import se.chalmers.group7.viewport.camera.Camera;
import se.chalmers.group7.viewport.workspace.*;

/** main canvas for rendering the current workspace. */
public class CanvasBlock extends LayoutBlock implements WorkspaceListener {
  private WorkspaceManager manager;
  private Workspace workspace;

  public CanvasBlock(int width, int height, WorkspaceManager workspaceManager) {
    this.width = width;
    this.height = height;

    manager = workspaceManager;
    workspaceManager.addListener(this);
    setWorkspace(workspaceManager.getWorkspace());

    resetView();
  }

  private void setWorkspace(Workspace workspace) {
    this.workspace = workspace;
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
  }

  public Workspace getWorkspace() {
    return workspace;
  }

  public void setWorkspaceData(WorkspaceData data) {
    manager.setWorkspace(WorkspaceFactory.fromData(data));
  }
}
