package se.chalmers.group7.editor.toolbar;

import com.raylib.Raylib;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.function.Consumer;
import se.chalmers.group7.editor.UiValues;
import se.chalmers.group7.editor.toolbar.toolbutton.AChangeTool;
import se.chalmers.group7.editor.toolbar.toolbutton.AOnButtonInteraction;
import se.chalmers.group7.editor.toolbar.toolbutton.ToolButton;
import se.chalmers.group7.ui.components.box.BoxBlock;
import se.chalmers.group7.ui.components.box.BoxProperties;
import se.chalmers.group7.ui.components.box.Direction;
import se.chalmers.group7.viewport.tools.PaintBucket;
import se.chalmers.group7.viewport.tools.PanningTool;
import se.chalmers.group7.viewport.tools.ToolID;
import se.chalmers.group7.viewport.tools.bird.BirdTool;
import se.chalmers.group7.viewport.tools.move.MoveTool;
import se.chalmers.group7.viewport.tools.stroke.Brush;
import se.chalmers.group7.viewport.tools.stroke.Eraser;
import se.chalmers.group7.viewport.tools.stroke.LineTool;
import se.chalmers.group7.viewport.workspace.Workspace;
import se.chalmers.group7.viewport.workspace.WorkspaceListener;
import se.chalmers.group7.viewport.workspace.WorkspaceManager;

public class ToolBar extends BoxBlock implements WorkspaceListener {

  final ArrayList<ToolButton> toolButtons = new ArrayList<>();

  private Workspace workspace;
  private final int buttonSize;

  public ToolBar(WorkspaceManager workspaceManager, int width, int height) {
    super(
        new BoxProperties()
            .setColor(UiValues.BACKGROUND_COLOR)
            .setBorderColor(UiValues.BORDER_COLOR)
            .setPaddingY(UiValues.PADDING_MEDIUM)
            .setPaddingX(UiValues.PADDING_SMALL)
            .setDirection(Direction.column),
        width,
        height);

    this.workspace = workspaceManager.getWorkspace();
    workspaceManager.addListener(this);

    this.buttonSize = width - 2 * UiValues.PADDING_SMALL;

    toolButtons.add(brushButton(workspaceManager));
    toolButtons.add(eraserButton(workspaceManager));
    toolButtons.add(paintBucketButton(workspaceManager));
    toolButtons.add(lineButton(workspaceManager));
    toolButtons.add(panningButton(workspaceManager));
    toolButtons.add(moveButton(workspaceManager));
    toolButtons.add(birdButton(workspaceManager));

    for (ToolButton t : toolButtons) {
      addChild(t);
      // Action for updating UI after button was interracted with

      // tool is not used here even if it's suboptimal because now it just checks every tool button
      // but it is only a proof of concept.
      observer.subscribe(() -> workspace.getActiveTool(), tool -> onToolButtonClicked().accept(t));
      t.addAction(new AOnButtonInteraction(t, onToolButtonClicked()));

      onToolButtonClicked().accept(t);
    }
  }

  public BoxProperties newButtonProps() {
    return new BoxProperties()
        .setColor(UiValues.BUTTON_COLOR)
        .setBorderColor(UiValues.BORDER_COLOR)
        .setBorderSize(UiValues.DEFAULT_BORDER_SIZE)
        .setPaddingX(UiValues.PADDING_MEDIUM)
        .setPaddingY(UiValues.PADDING_MEDIUM);
  }

  private Raylib.Image loadImage(String name, String extension) {
    try (InputStream input = ToolBar.class.getClassLoader().getResourceAsStream(name + extension)) {

      if (input == null) {
        throw new RuntimeException("Could not find " + name + extension);
      }

      byte[] imageBytes = input.readAllBytes();

      Raylib.Image image = Raylib.LoadImageFromMemory(extension, imageBytes, imageBytes.length);

      Raylib.ImageFlipVertical(image);

      return image;
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  private ToolButton birdButton(WorkspaceManager workspaceManager) {
    ToolButton brushButton =
        new ToolButton(
            newButtonProps(), buttonSize, buttonSize, loadImage("red", ".png"), BirdTool.class);

    brushButton.addAction(new AChangeTool(workspaceManager, ToolID.BIRD));

    return brushButton;
  }

  private ToolButton brushButton(WorkspaceManager workspaceManager) {
    ToolButton brushButton =
        new ToolButton(
            newButtonProps(), buttonSize, buttonSize, loadImage("brush", ".png"), Brush.class);

    brushButton.addAction(new AChangeTool(workspaceManager, ToolID.BRUSH));

    return brushButton;
  }

  private ToolButton eraserButton(WorkspaceManager workspaceManager) {
    ToolButton eraserButton =
        new ToolButton(
            newButtonProps(), buttonSize, buttonSize, loadImage("eraser", ".png"), Eraser.class);
    eraserButton.addAction(new AChangeTool(workspaceManager, ToolID.ERASER));
    return eraserButton;
  }

  private ToolButton paintBucketButton(WorkspaceManager workspaceManager) {
    ToolButton paintBucketButton =
        new ToolButton(
            newButtonProps(),
            buttonSize,
            buttonSize,
            loadImage("bucket", ".png"),
            PaintBucket.class);
    paintBucketButton.addAction(new AChangeTool(workspaceManager, ToolID.PAINT_BUCKET));
    return paintBucketButton;
  }

  private ToolButton lineButton(WorkspaceManager workspaceManager) {

    ToolButton lineButton =
        new ToolButton(
            newButtonProps(), buttonSize, buttonSize, loadImage("line", ".png"), LineTool.class);
    lineButton.addAction(new AChangeTool(workspaceManager, ToolID.LINE));
    return lineButton;
  }

  private ToolButton panningButton(WorkspaceManager workspaceManager) {
    ToolButton panningButton =
        new ToolButton(
            newButtonProps(),
            buttonSize,
            buttonSize,
            loadImage("panning", ".png"),
            PanningTool.class);
    panningButton.addAction(new AChangeTool(workspaceManager, ToolID.PAN));
    return panningButton;
  }

  private ToolButton moveButton(WorkspaceManager workspaceManager) {
    ToolButton moveButton =
        new ToolButton(
            newButtonProps(), buttonSize, buttonSize, loadImage("move", ".png"), MoveTool.class);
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
    return (BoxBlock target) -> {
      for (ToolButton t : toolButtons) {
        // if current tool matches class of clicked button
        //  -> make border bigger
        BoxProperties props = t.getProperties();
        if (t.getAssociatedToolClass() == workspace.getActiveTool().getClass()) {
          props.setBorderSize(UiValues.INCREASED_BORDER_SIZE);
          props.setColor(UiValues.BUTTON_SELECTED_COLOR);
        } else {
          props.setBorderSize(UiValues.DEFAULT_BORDER_SIZE);
          props.setColor(UiValues.BUTTON_COLOR);
        }
      }
    };
  }

  @Override
  public void onWorkspaceChanged(Workspace oldWorkspace, Workspace newWorkspace) {
    this.workspace = newWorkspace;
  }
}
