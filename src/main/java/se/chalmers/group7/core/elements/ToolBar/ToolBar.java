package se.chalmers.group7.core.elements.ToolBar;

import static com.raylib.Colors.*;

import com.raylib.Raylib;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.function.Consumer;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.ToolButton.AChangeTool;
import se.chalmers.group7.core.elements.ToolButton.AOnButtonInteraction;
import se.chalmers.group7.core.elements.ToolButton.ToolButton;
import se.chalmers.group7.core.tools.PaintBucket;
import se.chalmers.group7.core.tools.PanningTool;
import se.chalmers.group7.core.tools.ToolID;
import se.chalmers.group7.core.tools.move.MoveTool;
import se.chalmers.group7.core.tools.stroke.Brush;
import se.chalmers.group7.core.tools.stroke.Eraser;
import se.chalmers.group7.core.tools.stroke.LineTool;
import se.chalmers.group7.core.workspace.Workspace;
import se.chalmers.group7.core.workspace.WorkspaceListener;
import se.chalmers.group7.core.workspace.WorkspaceManager;

public class ToolBar extends BoxBlock implements WorkspaceListener {

  final ArrayList<ToolButton> toolButtons = new ArrayList<>();

  private Workspace workspace;

  public ToolBar(WorkspaceManager workspaceManager, int width, int height) {
    super(
        new BoxProperties()
            .setColor(LIGHTGRAY)
            .setBorderColor(BLACK)
            .setPaddingY(5)
            .setPaddingX(12),
        width,
        height);

    this.workspace = workspaceManager.getWorkspace();
    workspaceManager.addListener(this);

    toolButtons.add(brushButton(workspaceManager));
    toolButtons.add(eraserButton(workspaceManager));
    toolButtons.add(paintBucketButton(workspaceManager));
    toolButtons.add(lineButton(workspaceManager));
    toolButtons.add(panningButton(workspaceManager));
    toolButtons.add(moveButton(workspaceManager));

    for (ToolButton t : toolButtons) {
      addChild(t);
      // Action for updating UI after button was interracted with

      // tool is not used here even if it's suboptimal because now it just checks every tool button
      // but it is only a proof of concept.
      t.getObserver()
          .subscribe(() -> workspace.getActiveTool(), tool -> onToolButtonClicked().accept(t));
      t.addAction(new AOnButtonInteraction(t, onToolButtonClicked()));

      onToolButtonClicked().accept(t);
    }
  }

  public BoxProperties newButtonProps() {
    return new BoxProperties()
        .setColor(RAYWHITE)
        .setBorderColor(BLACK)
        .setBorderSize(2)
        .setPaddingX(10)
        .setPaddingY(10);
  }

  private Raylib.Image loadImage(String name, String extension) {
    try (InputStream input = ToolBar.class.getClassLoader().getResourceAsStream(name + extension)) {

      if (input == null) {
        throw new RuntimeException("Could not find " + name + extension);
      }

      byte[] imageBytes = input.readAllBytes();

      return Raylib.LoadImageFromMemory(extension, imageBytes, imageBytes.length);
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  private ToolButton brushButton(WorkspaceManager workspaceManager) {
    ToolButton brushButton =
        new ToolButton(
            newButtonProps(), height - 10, height - 10, loadImage("brush", ".png"), Brush.class);

    brushButton.addAction(new AChangeTool(workspaceManager, ToolID.BRUSH));

    return brushButton;
  }

  private ToolButton eraserButton(WorkspaceManager workspaceManager) {
    ToolButton eraserButton =
        new ToolButton(
            newButtonProps(), height - 10, height - 10, loadImage("eraser", ".png"), Eraser.class);
    eraserButton.addAction(new AChangeTool(workspaceManager, ToolID.ERASER));
    return eraserButton;
  }

  private ToolButton paintBucketButton(WorkspaceManager workspaceManager) {
    ToolButton paintBucketButton =
        new ToolButton(
            newButtonProps(),
            height - 10,
            height - 10,
            loadImage("bucket", ".png"),
            PaintBucket.class);
    paintBucketButton.addAction(new AChangeTool(workspaceManager, ToolID.PAINT_BUCKET));
    return paintBucketButton;
  }

  private ToolButton lineButton(WorkspaceManager workspaceManager) {
    ToolButton lineButton =
        new ToolButton(
            newButtonProps(), height - 10, height - 10, loadImage("line", ".png"), LineTool.class);
    lineButton.addAction(new AChangeTool(workspaceManager, ToolID.LINE));
    return lineButton;
  }

  private ToolButton panningButton(WorkspaceManager workspaceManager) {
    ToolButton panningButton =
        new ToolButton(
            newButtonProps(),
            height - 10,
            height - 10,
            loadImage("panning", ".png"),
            PanningTool.class);
    panningButton.addAction(new AChangeTool(workspaceManager, ToolID.PAN));
    return panningButton;
  }

  private ToolButton moveButton(WorkspaceManager workspaceManager) {
    ToolButton moveButton =
        new ToolButton(
            newButtonProps(), height - 10, height - 10, loadImage("move", ".png"), MoveTool.class);
    moveButton.addAction(new AChangeTool(workspaceManager, ToolID.MOVE));

    return moveButton;
  }

  /**
   * onToolButtonClicked
   *
   * <p>Returns a lambda which is meant to be ran whenever a tool is changed using a button
   *
   * @return
   */
  public Consumer<BoxBlock> onToolButtonClicked() {
    BoxProperties defaultProps = newButtonProps();

    int increasedBorderSize = 5;
    int defaultBorderSize = defaultProps.getBorderSize();

    return (BoxBlock target) -> {
      for (ToolButton t : toolButtons) {
        // if current tool matches class of clicked button
        //  -> make border bigger
        BoxProperties props = t.getProperties();
        if (t.getAssociatedToolClass() == workspace.getActiveTool().getClass()) {
          props.setBorderSize(increasedBorderSize);
        } else {
          props.setBorderSize(defaultBorderSize);
        }
      }
    };
  }

  @Override
  public void onWorkspaceChanged(Workspace oldWorkspace, Workspace newWorkspace) {
    this.workspace = newWorkspace;
  }
}
