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
import se.chalmers.group7.core.tools.move.MoveTool;
import se.chalmers.group7.core.tools.stroke.Brush;
import se.chalmers.group7.core.tools.stroke.Eraser;
import se.chalmers.group7.core.workspace.ToolID;
import se.chalmers.group7.core.workspace.Workspace;

public class ToolBar extends BoxBlock {

  final ArrayList<ToolButton> toolButtons = new ArrayList<>();

  private final Workspace workspace;

  public ToolBar(Workspace workspace, int width, int height) {
    super(
        new BoxProperties()
            .setColor(LIGHTGRAY)
            .setBorderColor(BLACK)
            .setPaddingY(5)
            .setPaddingX(12),
        width,
        height);

    this.workspace = workspace;

    toolButtons.add(brushButton());
    toolButtons.add(eraserButton());
    toolButtons.add(paintBucketButton());
    toolButtons.add(panningButton());
    toolButtons.add(moveButton());

    for (ToolButton t : toolButtons) {
      addChild(t);
      // Action for updating UI after button was interracted with

      // tool is not used here even if it's suboptimal because now it just checks every tool button
      // but it is only a proof of concept.
      t.getObserver().subscribe(workspace::getActiveTool, tool -> onToolButtonClicked().accept(t));
      t.addAction(new AOnButtonInteraction(t, onToolButtonClicked()));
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

      Raylib.Image image = Raylib.LoadImageFromMemory(extension, imageBytes, imageBytes.length);

      Raylib.ImageFlipVertical(image);

      return image;
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  private ToolButton brushButton() {
    ToolButton brushButton =
        new ToolButton(
            newButtonProps(), height - 10, height - 10, loadImage("brush", ".png"), Brush.class);

    brushButton.addAction(new AChangeTool(workspace, ToolID.BRUSH));

    return brushButton;
  }

  private ToolButton eraserButton() {
    ToolButton eraserButton =
        new ToolButton(
            newButtonProps(), height - 10, height - 10, loadImage("eraser", ".png"), Eraser.class);
    eraserButton.addAction(new AChangeTool(workspace, ToolID.ERASER));
    return eraserButton;
  }

  private ToolButton paintBucketButton() {
    ToolButton paintBucketButton =
        new ToolButton(
            newButtonProps(),
            height - 10,
            height - 10,
            loadImage("bucket", ".png"),
            PaintBucket.class);
    paintBucketButton.addAction(new AChangeTool(workspace, ToolID.PAINT_BUCKET));
    return paintBucketButton;
  }

  private ToolButton panningButton() {
    ToolButton panningButton =
        new ToolButton(
            newButtonProps(),
            height - 10,
            height - 10,
            loadImage("panning", ".png"),
            PanningTool.class);
    panningButton.addAction(new AChangeTool(workspace, ToolID.PAN));
    return panningButton;
  }

  private ToolButton moveButton() {
    ToolButton moveButton =
        new ToolButton(
            newButtonProps(), height - 10, height - 10, loadImage("move", ".png"), MoveTool.class);
    moveButton.addAction(new AChangeTool(workspace, ToolID.MOVE));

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
}
