package se.chalmers.group7.core.elements.ToolBar;

import static com.raylib.Colors.*;

import java.util.ArrayList;
import java.util.function.Consumer;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlock;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlockProperties;
import se.chalmers.group7.core.elements.ToolButton.AChangeTool;
import se.chalmers.group7.core.elements.ToolButton.ToolButton;
import se.chalmers.group7.core.tools.stroke.Brush;
import se.chalmers.group7.core.workspace.ToolID;
import se.chalmers.group7.core.workspace.Workspace;

public class ToolBar extends BoxBlock {

  private static final ArrayList<ToolButton> toolbuttons = new ArrayList<>();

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

  public Consumer<BoxBlock> onToolButtonClicked(Workspace workspace, ToolButton target) {
    return (BoxBlock t) -> {
        //handle amazing button-resizing
    };
  }

  public ToolBar(Workspace workspace, int width, int height) {
    super(
        new BoxProperties()
            .setColor(LIGHTGRAY)
            .setBorderColor(BLACK)
            .setPaddingY(5)
            .setPaddingX(12),
        width,
        height);

    BoxBlock brushButton =
        new ToolButton(
            newButtonProps().setTextColor(ORANGE), 120, height - 10, "Brush", Brush.class);

    brushButton.addAction(new AChangeTool(workspace, ToolID.BRUSH));

    BoxBlock eraserButton =
        new TextBoxBlock(newButtonProps().setTextColor(PINK), 120, height - 10, "Eraser");
    eraserButton.addAction(new AChangeTool(workspace, ToolID.ERASER));

    BoxBlock paintBucketButton = new TextBoxBlock(newButtonProps(), 120, height - 10, "Bucket");
    paintBucketButton.addAction(new AChangeTool(workspace, ToolID.PAINT_BUCKET));

    BoxBlock panButton = new TextBoxBlock(newButtonProps(), 120, height - 10, "Pan");
    panButton.addAction(new AChangeTool(workspace, ToolID.PAN));
    BoxBlock moveButton = new TextBoxBlock(newButtonProps(), 120, height - 10, "Move");
    moveButton.addAction(new AChangeTool(workspace, ToolID.MOVE));

    addChild(brushButton);
    addChild(eraserButton);
    addChild(paintBucketButton);
    addChild(panButton);
    addChild(moveButton);
  }
}
