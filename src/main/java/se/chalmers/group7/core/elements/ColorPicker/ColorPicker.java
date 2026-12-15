package se.chalmers.group7.core.elements.ColorPicker;

import static com.raylib.Colors.*;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.ColorPicker.ColorWheel.ColorWheel;
import se.chalmers.group7.core.elements.Spacer.Spacer;
import se.chalmers.group7.core.elements.UiValues;
import se.chalmers.group7.core.workspace.WorkspaceManager;

public class ColorPicker extends BoxBlock {
  private static final int PREVIEW_HEIGHT = 30;
  private static final int PALETTE_HEIGHT = 50; // 25 px / row
  private static final int SPACERS = 3;

  public ColorPicker(WorkspaceManager workspaceManager, int width, int height) {
    super(
        new BoxProperties()
            .setColor(UiValues.BACKGROUND_COLOR)
            .setBorderColor(UiValues.BORDER_COLOR)
            .setBorderSize(UiValues.DEFAULT_BORDER_SIZE)
            .setPaddingX(UiValues.PADDING_SMALL)
            .setPaddingY(UiValues.PADDING_SMALL)
            .setDirection(Direction.column),
        width,
        height);

    int innerWidth = width - 2 * (UiValues.DEFAULT_BORDER_SIZE + UiValues.PADDING_SMALL);
    int innerHeight = height - 2 * (UiValues.DEFAULT_BORDER_SIZE + UiValues.PADDING_SMALL);
    int wheelSize = innerWidth;

    int slidersHeight =
        innerHeight - PREVIEW_HEIGHT - PALETTE_HEIGHT - wheelSize - SPACERS * UiValues.SPACING_SMALL;

    BoxBlock preview =
        new BoxBlock(
            new BoxProperties()
                .setColor(GREEN)
                .setBorderColor(UiValues.BORDER_COLOR)
                .setBorderSize(UiValues.DEFAULT_BORDER_SIZE),
            innerWidth,
            PREVIEW_HEIGHT);

    addChild(preview);
    addChild(new Spacer(innerWidth, UiValues.SPACING_SMALL));
    addChild(new ColorSliders(innerWidth, slidersHeight));
    addChild(new Spacer(innerWidth, UiValues.SPACING_SMALL));
    addChild(new ColorPalette(workspaceManager, innerWidth, PALETTE_HEIGHT));
    addChild(new Spacer(innerWidth, UiValues.SPACING_SMALL));
    addChild(new ColorWheel(wheelSize, 64, wheelSize - 50f, 0f));
  }
}
