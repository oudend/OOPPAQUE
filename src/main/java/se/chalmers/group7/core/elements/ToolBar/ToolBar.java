package se.chalmers.group7.core.elements.ToolBar;

import static com.raylib.Colors.*;
import static com.raylib.Colors.ORANGE;
import static com.raylib.Colors.PINK;
import static com.raylib.Colors.RAYWHITE;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlock;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlockProperties;
import se.chalmers.group7.core.elements.ToolButton.AChangeTool;
import se.chalmers.group7.core.workspace.ToolID;
import se.chalmers.group7.core.workspace.Workspace;

public class ToolBar extends BoxBlock {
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
        new TextBoxBlock(
            new TextBoxBlockProperties(
                    new BoxProperties()
                        .setColor(RAYWHITE)
                        .setBorderColor(BLACK)
                        .setBorderSize(2)
                        .setPaddingY(10)
                        .setPaddingX(10))
                .setFontSize(25)
                .setTextColor(ORANGE),
            120,
            height - 10,
            "Brush");

    brushButton.addAction(new AChangeTool(workspace, ToolID.BRUSH));

    BoxBlock eraserButton =
        new TextBoxBlock(
            new TextBoxBlockProperties(
                    new BoxProperties()
                        .setColor(RAYWHITE)
                        .setBorderColor(BLACK)
                        .setBorderSize(2)
                        .setPaddingX(10)
                        .setPaddingY(10))
                .setFontSize(25)
                .setTextColor(PINK),
            120,
            height - 10,
            "Eraser");
    eraserButton.addAction(new AChangeTool(workspace, ToolID.ERASER));

    BoxBlock paintBucketButton =
        new TextBoxBlock(
            new TextBoxBlockProperties(
                    new BoxProperties()
                        .setColor(RAYWHITE)
                        .setBorderColor(BLACK)
                        .setBorderSize(2)
                        .setPaddingX(10)
                        .setPaddingY(10))
                .setFontSize(25)
                .setTextColor(BLACK),
            120,
            height - 10,
            "Bucket");
    paintBucketButton.addAction(new AChangeTool(workspace, ToolID.PAINT_BUCKET));

    BoxBlock panButton =
        new TextBoxBlock(
            new TextBoxBlockProperties(
                    new BoxProperties()
                        .setColor(RAYWHITE)
                        .setBorderColor(BLACK)
                        .setBorderSize(2)
                        .setPaddingX(10)
                        .setPaddingY(10))
                .setFontSize(25)
                .setTextColor(BLACK),
            120,
            height - 10,
            "Pan");
    panButton.addAction(new AChangeTool(workspace, ToolID.PAN));
    BoxBlock moveButton =
        new TextBoxBlock(
            new TextBoxBlockProperties(
                    new BoxProperties()
                        .setColor(RAYWHITE)
                        .setBorderColor(BLACK)
                        .setBorderSize(2)
                        .setPaddingX(10)
                        .setPaddingY(10))
                .setFontSize(25)
                .setTextColor(BLACK),
            120,
            height - 10,
            "Move");
    moveButton.addAction(new AChangeTool(workspace, ToolID.MOVE));

    addChild(brushButton);
    addChild(eraserButton);
    addChild(paintBucketButton);
    addChild(panButton);
    addChild(moveButton);
  }
}
