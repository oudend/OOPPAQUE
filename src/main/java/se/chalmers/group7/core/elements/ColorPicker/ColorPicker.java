package se.chalmers.group7.core.elements.ColorPicker;

import static com.raylib.Colors.*;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.ColorPicker.ColorWheel.ColorWheel;
import se.chalmers.group7.core.elements.Spacer.Spacer;
import se.chalmers.group7.core.workspace.WorkspaceManager;

public class ColorPicker extends BoxBlock {
  private static final int BORDER = 3;
  private static final int PADDING = 6;

  private static final int PREVIEW_HEIGHT = 30;
  private static final int PREVIEW_BORDER = 2;
  private static final int PALETTE_HEIGHT = 50; // 25 px / row

  public ColorPicker(WorkspaceManager workspaceManager, int width, int height) {
    super(
        new BoxProperties()
            .setColor(LIGHTGRAY)
            .setBorderColor(BLACK)
            .setBorderSize(BORDER)
            .setPaddingX(PADDING)
            .setPaddingY(PADDING)
            .setDirection(Direction.column),
        width,
        height);

    int innerWidth = width - 2 * (BORDER + PADDING);
    int innerHeight = height - 2 * (BORDER + PADDING);
    int spacer = 6;

    int slidersHeight = innerHeight - PREVIEW_HEIGHT - PALETTE_HEIGHT - innerWidth - 3 * spacer;

    BoxBlock preview =
        new BoxBlock(
            new BoxProperties()
                .setColor(GREEN)
                .setBorderColor(DARKGRAY)
                .setBorderSize(PREVIEW_BORDER),
            innerWidth,
            PREVIEW_HEIGHT);

    addChild(preview);
    addChild(new Spacer(width, 6));
    addChild(new ColorSliders(innerWidth, slidersHeight));
    addChild(new Spacer(width, 6));
    addChild(new ColorPalette(workspaceManager, innerWidth, PALETTE_HEIGHT));
    addChild(new Spacer(width, 6));
    addChild(new ColorWheel(innerWidth, 64, innerWidth - 50f, 0f));
  }
}
