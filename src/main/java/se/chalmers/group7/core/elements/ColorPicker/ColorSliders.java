package se.chalmers.group7.core.elements.ColorPicker;

import static com.raylib.Colors.BLACK;
import static com.raylib.Colors.LIGHTGRAY;

import com.raylib.Raylib;
import se.chalmers.group7.core.elements.BarSlider.ASliderInput;
import se.chalmers.group7.core.elements.BarSlider.BarSlider;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlock;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlockProperties;

public class ColorSliders extends BoxBlock {
  private static final int PADDING = 12;
  private static final int SLIDER_GAP = 15;
  private final BarSlider RSlider;
  private final BarSlider GSlider;
  private final BarSlider BSlider;

  private Raylib.Color color = new Raylib.Color();

  private boolean active = false;

  public ColorSliders(int width, int height) {

    super(
        new BoxProperties()
            .setColor(LIGHTGRAY)
            .setBorderColor(BLACK)
            .setDirection(Direction.column)
            .setPaddingY(PADDING)
            .setPaddingX(PADDING),
        width,
        height);

    int ROW_HEIGHT = (height - 2 * 12) / 3;

    RSlider = addColorSlider("R", width - 15, ROW_HEIGHT);
    GSlider = addColorSlider("G", width - 15, ROW_HEIGHT);
    BSlider = addColorSlider("B", width - 15, ROW_HEIGHT);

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
                        .setColor(LIGHTGRAY)
                        .setDirection(Direction.row)
                        .setMarginX(6))
                .setFontSize(height - 2 * 2),
            width,
            height,
            label);

    row.addChild(new BoxBlock(new BoxProperties(), SLIDER_GAP, height));
    BarSlider slider = new BarSlider(width - 32 - SLIDER_GAP, height - 2 * 2, 0f, 255f, 0f);
    slider.addAction(new ASliderInput(slider));
    row.addChild(slider);

    addChild(row);

    return slider;
  }
}
