package se.chalmers.group7.core.elements.BarSlider;

import static com.raylib.Colors.WHITE;
import static com.raylib.Raylib.*;

import se.chalmers.group7.core.registries.rendering.RenderContext;
import se.chalmers.group7.core.registries.rendering.RenderStrategy;

/** Provides the rendering strategy for {@link BarSlider} instances. */
public class BarSliderRenderer implements RenderStrategy<BarSlider> {
  /**
   * {@inheritDoc}
   *
   * <p>Renders the slider with its button positioned according to the selected value and an outline
   * if enabled.
   *
   * @param slider The slider to render.
   * @param context {@inheritDoc}
   */
  @Override
  public void execute(BarSlider slider, RenderContext context) {
    int width = slider.getWidth();
    int height = slider.getHeight();
    // addPosX = Math.clamp((int) xPos, topLeftX, topLeftX + width - (int)
    // sliderButton.width());
    int currPos = context.getContext().xPos() + slider.addPosX;

    DrawRectangle(
        context.getContext().xPos(),
        context.getContext().yPos(),
        width,
        height,
        slider.sliderColor);
    DrawRectangleRec(
        slider.sliderButton.x(currPos).y(context.getContext().yPos()), slider.buttonColor);
    if (slider.sliderOutline) {
      DrawRectangleLinesEx(
          new Rectangle()
              .x(context.getContext().xPos())
              .y(context.getContext().yPos())
              .width(width)
              .height(height),
          1,
          WHITE);
    }
  }
}
