package se.chalmers.group7.core.elements.ToolBar;

import static com.raylib.Colors.*;

import java.util.ArrayList;
import java.util.function.Consumer;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlockProperties;
import se.chalmers.group7.core.elements.ToolButton.AChangeTool;
import se.chalmers.group7.core.elements.ToolButton.ToolButton;
import se.chalmers.group7.core.tools.PaintBucket;
import se.chalmers.group7.core.tools.PanningTool;
import se.chalmers.group7.core.tools.move.MoveTool;
import se.chalmers.group7.core.tools.stroke.Brush;
import se.chalmers.group7.core.tools.stroke.Eraser;
import se.chalmers.group7.core.workspace.ToolID;
import se.chalmers.group7.core.workspace.Workspace;

public class ToolBar extends BoxBlock {

  private final ArrayList<ToolButton> toolButtons = new ArrayList<>();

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
      // add generic action here
      addChild(t);
    }
  }

  public TextBoxBlockProperties newButtonProps() {
    return new TextBoxBlockProperties(
            new BoxProperties()
                .setColor(RAYWHITE)
                .setBorderColor(BLACK)
                .setBorderSize(2)
                .setPaddingX(10)
                .setPaddingY(10))
        .setFontSize(25)
        .setTextColor(BLACK);
  }

  private ToolButton brushButton() {
    ToolButton brushButton =
        new ToolButton(
            newButtonProps().setTextColor(ORANGE), 120, height - 10, "Brush", Brush.class);

    brushButton.addAction(new AChangeTool(workspace, ToolID.BRUSH));

    return brushButton;
  }

  private ToolButton eraserButton() {
    ToolButton eraserButton =
        new ToolButton(
            newButtonProps().setTextColor(PINK), 120, height - 10, "Eraser", Eraser.class);
    eraserButton.addAction(new AChangeTool(workspace, ToolID.ERASER));
    return eraserButton;
  }

  private ToolButton paintBucketButton() {
    ToolButton paintBucketButton =
        new ToolButton(newButtonProps(), 120, height - 10, "Bucket", PaintBucket.class);
    paintBucketButton.addAction(new AChangeTool(workspace, ToolID.PAINT_BUCKET));
    return paintBucketButton;
  }

  private ToolButton panningButton() {
    ToolButton panningButton =
        new ToolButton(newButtonProps(), 120, height - 10, "Pan", PanningTool.class);
    panningButton.addAction(new AChangeTool(workspace, ToolID.PAN));
    return panningButton;
  }

  private ToolButton moveButton() {
    ToolButton moveButton =
        new ToolButton(newButtonProps(), 120, height - 10, "Move", MoveTool.class);
    moveButton.addAction(new AChangeTool(workspace, ToolID.MOVE));

    return moveButton;
  }

  public Consumer<BoxBlock> onToolButtonClicked(ToolButton target) {
    return (BoxBlock t) -> {
      // handle amazing button-resizing
    };
  }
}
