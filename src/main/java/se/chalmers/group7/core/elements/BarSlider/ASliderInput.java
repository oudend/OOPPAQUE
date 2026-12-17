package se.chalmers.group7.core.elements.BarSlider;

import se.chalmers.group7.core.input.Action;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.input.InputType;

/** An action that updates the selected value of a {@link BarSlider} in response to input. */
public class ASliderInput implements Action {
  private final BarSlider slider;
  private final boolean debug;

  /**
   * Constructs a slider input action with debugging disabled.
   *
   * @param slider The slider to control.
   */
  public ASliderInput(BarSlider slider) {
    this.slider = slider;
    debug = false;
  }

  /**
   * Constructs a slider input action with the given debug setting.
   *
   * @param slider The slider to control.
   * @param debug Whether to enable debugging. Currently unused.
   */
  public ASliderInput(BarSlider slider, boolean debug) {
    this.slider = slider;
    this.debug = debug;
  }

  /**
   * {@inheritDoc}
   *
   * <p>Updates the associated slider according to the given input.
   *
   * @param input {@inheritDoc}
   */
  public void executeAction(Input input) {
    if (input.type() != InputType.hold) return;

    slider.active = input.mouseLeft().hold();
    slider.moveSliderBar(input);
  }
}
