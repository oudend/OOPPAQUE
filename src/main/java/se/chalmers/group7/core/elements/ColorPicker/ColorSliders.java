package se.chalmers.group7.core.elements.ColorPicker;

import static com.raylib.Colors.BLACK;
import static com.raylib.Colors.LIGHTGRAY;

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

        addChild(colorSlider("R", width - 15, ROW_HEIGHT));
        addChild(colorSlider("G", width - 15, ROW_HEIGHT));
        addChild(colorSlider("B", width - 15, ROW_HEIGHT));
    }

    private BoxBlock colorSlider(String label, int width, int height) {
        TextBoxBlock row =
                new TextBoxBlock(
                        new TextBoxBlockProperties(
                                new BoxProperties().setColor(LIGHTGRAY).setDirection(Direction.row).setMarginX(6))
                                .setFontSize(height - 2 * 2),
                        width,
                        height,
                        label);

        row.addChild(new BoxBlock(new BoxProperties(), SLIDER_GAP, height));
        BarSlider slider = new BarSlider(width - 32 - SLIDER_GAP, height - 2 * 2, 0f, 255f, 0f);
        slider.addAction(new ASliderInput(slider));
        row.addChild(slider);

        return row;
    }
}
