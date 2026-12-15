// package se.chalmers.group7.core.elements.ColorPicker;
//
// import se.chalmers.group7.core.elements.BarSlider.ASliderInput;
// import se.chalmers.group7.core.elements.BarSlider.BarSlider;
// import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
// import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
// import se.chalmers.group7.core.elements.BoxBlock.Direction;
// import se.chalmers.group7.core.elements.Spacer.Spacer;
// import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlock;
// import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlockProperties;
// import se.chalmers.group7.core.elements.UiValues;
//
// public class ColorSliders extends BoxBlock {
//  private static final int SLIDER_SPACING = 15;
//  private static final int ROW_GAP = 5;
//  private static final int VERTICAL_INSET = 2;
//  private static final int TEXT_WIDTH = 32;
//
//  public ColorSliders(int width, int height) {
//
//    super(
//        new BoxProperties()
//            .setColor(UiValues.BACKGROUND_COLOR)
//            .setBorderColor(UiValues.BORDER_COLOR)
//            .setMarginX(UiValues.SPACING)
//            .setDirection(Direction.column),
//        width,
//        height);
//
//    int rowHeight = (height - 2 * ROW_GAP) / 3; // 3 rows
//
//    addChild(colorSlider("R", width - SLIDER_SPACING, rowHeight));
//    addChild(new Spacer(width, ROW_GAP));
//    addChild(colorSlider("G", width - SLIDER_SPACING, rowHeight));
//    addChild(new Spacer(width, ROW_GAP));
//    addChild(colorSlider("B", width - SLIDER_SPACING, rowHeight));
//  }
//
//  private BoxBlock colorSlider(String label, int width, int height) {
//    TextBoxBlock row =
//        new TextBoxBlock(
//            new TextBoxBlockProperties(
//                    new BoxProperties()
//                        .setColor(UiValues.BACKGROUND_COLOR)
//                        .setDirection(Direction.row))
//                .setFontSize(height - 2 * VERTICAL_INSET),
//            width,
//            height,
//            label);
//
//    row.addChild(new Spacer(SLIDER_SPACING, height));
//    BarSlider slider =
//        new BarSlider(
//            width - TEXT_WIDTH - SLIDER_SPACING, height - 2 * VERTICAL_INSET, 0f, 255f, 0f);
//    slider.addAction(new ASliderInput(slider));
//    row.addChild(slider);
//
//    return row;
//  }
// }

package se.chalmers.group7.core.elements.ColorPicker;

import com.raylib.Raylib;
import se.chalmers.group7.core.elements.BarSlider.ASliderInput;
import se.chalmers.group7.core.elements.BarSlider.BarSlider;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.Spacer.Spacer;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlock;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlockProperties;
import se.chalmers.group7.core.elements.UiValues;

public class ColorSliders extends BoxBlock {
  //  private static final int PADDING = 12;
  //  private static final int SLIDER_GAP = 15;

  private static final int SLIDER_SPACING = 15;
  private static final int ROW_GAP = 5;
  private static final int VERTICAL_INSET = 2;
  private static final int TEXT_WIDTH = 32;

  private final BarSlider RSlider;
  private final BarSlider GSlider;
  private final BarSlider BSlider;

  private Raylib.Color color = new Raylib.Color();

  private boolean active = false;

  public ColorSliders(int width, int height) {

    super(
        new BoxProperties()
            .setColor(UiValues.BACKGROUND_COLOR)
            .setBorderColor(UiValues.BORDER_COLOR)
            .setMarginX(UiValues.SPACING)
            .setDirection(Direction.column),
        width,
        height);

    //    int ROW_HEIGHT = (height - 2 * 12) / 3;
    int rowHeight = (height - 2 * ROW_GAP) / 3; // 3 rows

    RSlider = addColorSlider("R", width - SLIDER_SPACING, rowHeight);
    addChild(new Spacer(width, ROW_GAP));
    GSlider = addColorSlider("G", width - SLIDER_SPACING, rowHeight);
    addChild(new Spacer(width, ROW_GAP));
    BSlider = addColorSlider("B", width - SLIDER_SPACING, rowHeight);

    RSlider.addAction(
        (input -> {
          active = input.mouseLeft().hold();
        }));
    GSlider.addAction(
        (input -> {
          active = active || input.mouseLeft().hold();
        }));
    BSlider.addAction(
        (input -> {
          active = active || input.mouseLeft().hold();
        }));

    observer.subscribe(RSlider::getValue, r -> color.r(r.byteValue()));
    observer.subscribe(GSlider::getValue, g -> color.g(g.byteValue()));
    observer.subscribe(BSlider::getValue, b -> color.b(b.byteValue()));

    //    addChild(RSlider);
    //    addChild(new Spacer(width, ROW_GAP));
    //    addChild(GSlider);
    //    addChild(new Spacer(width, ROW_GAP));
    //    addChild(BSlider);
  }

  public Raylib.Color getColor() {
    return new Raylib.Color()
        .r((byte) RSlider.getValue())
        .g((byte) GSlider.getValue())
        .b((byte) BSlider.getValue());
  }

  public void fromColor(Raylib.Color color) {
    if (RSlider.getActive() || GSlider.getActive() || BSlider.getActive()) return;

    RSlider.setValue(Byte.toUnsignedInt(color.r()));
    GSlider.setValue(Byte.toUnsignedInt(color.g()));
    BSlider.setValue(Byte.toUnsignedInt(color.b()));
  }

  private BarSlider addColorSlider(String label, int width, int height) {
    TextBoxBlock row =
        new TextBoxBlock(
            new TextBoxBlockProperties(
                    new BoxProperties()
                        .setColor(UiValues.BACKGROUND_COLOR)
                        .setDirection(Direction.row))
                .setFontSize(height - 2 * VERTICAL_INSET),
            width,
            height,
            label);

    row.addChild(new Spacer(SLIDER_SPACING, height));
    BarSlider slider =
        new BarSlider(
            width - TEXT_WIDTH - SLIDER_SPACING, height - 2 * VERTICAL_INSET, 0f, 255f, 0f);
    slider.addAction(new ASliderInput(slider));
    row.addChild(slider);

    addChild(row);

    return slider;
  }
}
