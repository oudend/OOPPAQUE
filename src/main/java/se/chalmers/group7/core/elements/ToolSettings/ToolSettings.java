package se.chalmers.group7.core.elements.ToolSettings;

import static com.raylib.Colors.BLACK;
import static com.raylib.Colors.LIGHTGRAY;

import se.chalmers.group7.core.elements.BarSlider.ASliderInput;
import se.chalmers.group7.core.elements.BarSlider.BarSlider;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlock;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlockProperties;
import se.chalmers.group7.core.workspace.WorkspaceManager;

/**
 * ToolSettings
 *
 * <p>Element with tool-properties (sliders w/ brush-size, opacity, etc)
 */
public class ToolSettings extends BoxBlock {

  public ToolSettings(WorkspaceManager manager, int width, int height) {
    super(
        new BoxProperties()
            .setColor(LIGHTGRAY)
            .setBorderColor(BLACK)
            .setDirection(Direction.row)
            .setBorderSize(3)
            .setPaddingY(12)
            .setPaddingX(12),
        width,
        height);

    TextBoxBlock opacityGroup =
        new TextBoxBlock(
            new TextBoxBlockProperties(
                new BoxProperties()
                    .setColor(LIGHTGRAY)
                    .setDirection(Direction.column)
                    .setPaddingY(1)),
            100,
            height,
            "Opacity");
    BarSlider opacitySlider = new BarSlider(100, height - 30, 0f, 1f, 1f);
    opacitySlider.addAction(new ASliderInput(opacitySlider, true));

    opacityGroup.addChild(opacitySlider);

    TextBoxBlock sizeGroup =
        new TextBoxBlock(
            new TextBoxBlockProperties(
                new BoxProperties()
                    .setColor(LIGHTGRAY)
                    .setDirection(Direction.column)
                    .setPaddingY(1)
                    .setMarginX(30)),
            130,
            height,
            "Size");
    BarSlider sizeSlider = new BarSlider(100, height - 30, 1f, 200f, 15f);
    sizeSlider.addAction(new ASliderInput(sizeSlider, true));
    sizeGroup.addChild(sizeSlider);

    this.addChild(opacityGroup);
    this.addChild(sizeGroup);
  }
}
