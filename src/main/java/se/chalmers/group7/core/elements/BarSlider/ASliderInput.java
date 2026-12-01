package se.chalmers.group7.core.elements.BarSlider;

import se.chalmers.group7.core.input.Action;
import se.chalmers.group7.core.input.Input;

public class ASliderInput implements Action {
  private final BarSlider slider;
  private final boolean debug;

  public ASliderInput(BarSlider slider) {
    this.slider = slider;
    debug = false;
  }

  public ASliderInput(BarSlider slider, boolean debug) {
    this.slider = slider;
    this.debug = debug;
  }

  public void executeAction(Input input) {
    slider.moveSliderBar(input);
  }
}
