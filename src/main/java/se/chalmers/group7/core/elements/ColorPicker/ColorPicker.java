// package se.chalmers.group7.core.elements.ColorPicker;
//
// import static com.raylib.Colors.*;
//
// import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
// import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
// import se.chalmers.group7.core.elements.BoxBlock.Direction;
// import se.chalmers.group7.core.elements.ColorPicker.ColorWheel.ColorWheel;
// import se.chalmers.group7.core.elements.Spacer.Spacer;
// import se.chalmers.group7.core.elements.UiValues;
// import se.chalmers.group7.core.workspace.WorkspaceManager;
//
// public class ColorPicker extends BoxBlock {
//  private static final int PREVIEW_HEIGHT = 30;
//  private static final int PALETTE_HEIGHT = 50; // 25 px / row
//  private static final int SPACERS = 3;
//
//  public ColorPicker(WorkspaceManager workspaceManager, int width, int height) {
//    super(
//        new BoxProperties()
//            .setColor(UiValues.BACKGROUND_COLOR)
//            .setBorderColor(UiValues.BORDER_COLOR)
//            .setBorderSize(UiValues.DEFAULT_BORDER_SIZE)
//            .setPaddingX(UiValues.PADDING_SMALL)
//            .setPaddingY(UiValues.PADDING_SMALL)
//            .setDirection(Direction.column),
//        width,
//        height);
//
//    int innerWidth = width - 2 * (UiValues.DEFAULT_BORDER_SIZE + UiValues.PADDING_SMALL);
//    int innerHeight = height - 2 * (UiValues.DEFAULT_BORDER_SIZE + UiValues.PADDING_SMALL);
//    int wheelSize = innerWidth;
//
//    int slidersHeight =
//        innerHeight - PREVIEW_HEIGHT - PALETTE_HEIGHT - wheelSize - SPACERS * UiValues.SPACING;
//
//    BoxBlock preview =
//        new BoxBlock(
//            new BoxProperties()
//                .setColor(GREEN)
//                .setBorderColor(UiValues.BORDER_COLOR)
//                .setBorderSize(UiValues.DEFAULT_BORDER_SIZE),
//            innerWidth,
//            PREVIEW_HEIGHT);
//
//    addChild(preview);
//    addChild(new Spacer(innerWidth, UiValues.SPACING));
//    addChild(new ColorSliders(innerWidth, slidersHeight));
//    addChild(new Spacer(innerWidth, UiValues.SPACING));
//    addChild(new ColorPalette(workspaceManager, innerWidth, PALETTE_HEIGHT));
//    addChild(new Spacer(innerWidth, UiValues.SPACING));
//    addChild(new ColorWheel(wheelSize, 64, wheelSize - 50f, 0f));
//  }
// }

package se.chalmers.group7.core.elements.ColorPicker;

import static com.raylib.Colors.*;

import com.raylib.Raylib;
import java.util.function.Consumer;
import java.util.function.Supplier;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.ColorPicker.ColorWheel.ColorWheel;
import se.chalmers.group7.core.elements.Spacer.Spacer;
import se.chalmers.group7.core.elements.UiValues;
import se.chalmers.group7.core.tools.stroke.CommonStrokeSettings;
import se.chalmers.group7.core.workspace.WorkspaceManager;

public class ColorPicker extends BoxBlock {
  private static final int PREVIEW_HEIGHT = 30;
  private static final int PREVIEW_BORDER = 2;
  private static final int PALETTE_HEIGHT = 50; // 25 px / row
  private static final int SPACERS = 3;

  private final ColorWheel colorWheel;
  private final ColorSliders sliders;

  BoxProperties previewProperties;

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
        innerHeight - PREVIEW_HEIGHT - PALETTE_HEIGHT - wheelSize - SPACERS * UiValues.SPACING;

    previewProperties =
        new BoxProperties()
            .setColor(GREEN)
            .setBorderColor(UiValues.BORDER_COLOR)
            .setBorderSize(UiValues.DEFAULT_BORDER_SIZE);

    BoxBlock preview = new BoxBlock(previewProperties, innerWidth, PREVIEW_HEIGHT);

    //    addChild(preview);
    //    addChild(new Spacer(innerWidth, UiValues.SPACING));
    //    addChild(new ColorSliders(innerWidth, slidersHeight));
    //    addChild(new Spacer(innerWidth, UiValues.SPACING));
    //    addChild(new ColorPalette(workspaceManager, innerWidth, PALETTE_HEIGHT));
    //    addChild(new Spacer(innerWidth, UiValues.SPACING));
    //    addChild(new ColorWheel(wheelSize, 64, wheelSize - 50f, 0f));
    //
    //    int innerWidth = width - 2 * (BORDER + PADDING);
    //    int innerHeight = height - 2 * (BORDER + PADDING);
    //
    //    int slidersHeight = innerHeight - PREVIEW_HEIGHT - PALETTE_HEIGHT - innerWidth;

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

    observer.subscribe(activeColor, this::colorChanged, ColorPicker::sameRgba);

    //    BoxBlock preview = new BoxBlock(previewProperties, innerWidth, PREVIEW_HEIGHT);

    colorWheel = new ColorWheel(innerWidth, 64, innerWidth - 50f, 0f);

    observer.subscribe(
        colorWheel::getColor,
        color -> {
          if (sameRgb(activeColor.get(), color)) return;
          color.a(activeColor.get().a());
          setColor.accept(color);
        },
        ColorPicker::sameRgb);

    sliders = new ColorSliders(innerWidth, slidersHeight);

    observer.subscribe(
        sliders::getColor,
        color -> {
          if (sameRgb(activeColor.get(), color)) return;
          color.a(activeColor.get().a());
          setColor.accept(color);
        },
        ColorPicker::sameRgb);

    addChild(preview);
    addChild(new Spacer(innerWidth, UiValues.SPACING));
    addChild(sliders);
    addChild(new Spacer(innerWidth, UiValues.SPACING));
    addChild(new ColorPalette(workspaceManager, innerWidth, PALETTE_HEIGHT));
    addChild(new Spacer(innerWidth, UiValues.SPACING));
    addChild(colorWheel);
  }

  private static boolean sameRgba(Raylib.Color a, Raylib.Color b) {
    return sameRgb(a, b) && a.a() == b.a();
  }

  private static boolean sameRgb(Raylib.Color a, Raylib.Color b) {
    return a.r() == b.r() && a.g() == b.g() && a.b() == b.b();
  }

  private void colorChanged(Raylib.Color color) {
    previewProperties.setColor(color);
    colorWheel.fromColor(color);
    sliders.fromColor(color);
  }
}
