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
  private final BoxProperties previewProperties;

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

    previewProperties =
        new BoxProperties()
            .setColor(copyColor(activeColor.get()))
            .setBorderColor(DARKGRAY)
            .setBorderSize(PREVIEW_BORDER);

    BoxBlock preview = new BoxBlock(previewProperties, innerWidth, PREVIEW_HEIGHT);

    colorWheel = new ColorWheel(innerWidth, 64, innerWidth - 50f, 0f);

    // 1. Wheel -> Workspace: Push color ONLY when the user is actively using the wheel
    colorWheel.addAction(input -> {
      if (colorWheel.isActive()) {
        Raylib.Color wheelColor = colorWheel.getColor();

        // Create a defensive copy and preserve alpha
        Raylib.Color newColor =
            new Raylib.Color()
                .r(wheelColor.r())
                .g(wheelColor.g())
                .b(wheelColor.b())
                .a(activeColor.get().a());

        setColor.accept(newColor);
      }
    });

    // 2. Workspace -> Preview & Wheel: Observe workspace changes
    observer.subscribe(activeColor, this::colorChanged, ColorPicker::sameRgba);

    addChild(preview);
    addChild(new ColorSliders(innerWidth, slidersHeight));
    addChild(new ColorPalette(workspaceManager, innerWidth, PALETTE_HEIGHT));
    addChild(colorWheel);
  }

  private void colorChanged(Raylib.Color color) {
    previewProperties.setColor(color);

    // Only update the wheel from an external source if:
    // 1. The user is not currently dragging the wheel.
    // 2. The wheel does not already represent this RGB color (prevents HSV rounding drift).
    if (!colorWheel.isActive() && !sameRgb(colorWheel.getColor(), color)) {
      colorWheel.fromColor(color);
    }
  }

  private static Raylib.Color copyColor(Raylib.Color c) {
    return new Raylib.Color().r(c.r()).g(c.g()).b(c.b()).a(c.a());
  }

  private static boolean sameRgba(Raylib.Color a, Raylib.Color b) {
    return sameRgb(a, b) && a.a() == b.a();
  }

  private static boolean sameRgb(Raylib.Color a, Raylib.Color b) {
    return a.r() == b.r() && a.g() == b.g() && a.b() == b.b();
  }
}
