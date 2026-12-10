package se.chalmers.group7.core.elements.ColorPicker;

import static com.raylib.Colors.*;

import com.raylib.Raylib;
import java.util.function.Consumer;
import java.util.function.Supplier;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.ColorWheel.ColorWheel;
import se.chalmers.group7.core.tools.stroke.CommonStrokeSettings;
import se.chalmers.group7.core.workspace.WorkspaceManager;

public class ColorPicker extends BoxBlock {
  private static final int BORDER = 3;
  private static final int PADDING = 6;

  private static final int PREVIEW_HEIGHT = 30;
  private static final int PREVIEW_BORDER = 2;
  private static final int PALETTE_HEIGHT = 50; // 25 px / row
  private final ColorWheel colorWheel;

  BoxProperties previewProperties;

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

    int slidersHeight = innerHeight - PREVIEW_HEIGHT - PALETTE_HEIGHT - innerWidth;

    Supplier<Raylib.Color> activeColor =
        () ->
            workspaceManager
                .getWorkspace()
                .getActiveTool()
                .getSettings()
                .getSettingValue(CommonStrokeSettings.COLOR, WHITE);

    Consumer<Raylib.Color> setColor =
        color ->
            workspaceManager
                .getWorkspace()
                .getActiveTool()
                .getSettings()
                .updateSettingIfExists(CommonStrokeSettings.COLOR, _ -> color);

    observer.subscribe(activeColor, this::colorChanged);

    previewProperties =
        new BoxProperties()
            .setColor(activeColor.get())
            .setBorderColor(DARKGRAY)
            .setBorderSize(PREVIEW_BORDER);

    BoxBlock preview = new BoxBlock(previewProperties, innerWidth, PREVIEW_HEIGHT);

    colorWheel = new ColorWheel(innerWidth, 64, innerWidth - 50f, 0f);

    // ! This can create a feedback loop, especially because the color wheel does not have any alpha
    // for color
    observer.subscribe(colorWheel::getColor, setColor);

    addChild(preview);
    addChild(new ColorSliders(innerWidth, slidersHeight));
    addChild(new ColorPalette(workspaceManager, innerWidth, PALETTE_HEIGHT));
    addChild(colorWheel);
  }

  private void colorChanged(Raylib.Color color) {
    previewProperties.setColor(color);
    if (!colorWheel.isActive()) colorWheel.fromColor(color);
  }
}
