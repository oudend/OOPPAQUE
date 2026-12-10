package se.chalmers.group7.core.elements.BarSlider;

import static com.raylib.Colors.BLACK;
import static com.raylib.Colors.WHITE;

import com.raylib.Raylib;
import com.raylib.Raylib.Rectangle;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.input.Input;

/**
 * Represents a horizontal slider for selecting a numerical value within a specified range.
 *
 * @see BarSliderRenderer
 * @see ASliderInput
 */
public class BarSlider extends LayoutBlock {
  private int topLeftX = 0;
  private int topLeftY = 0;
  int addPosX = 0;

  Raylib.Color sliderColor = BLACK;
  Raylib.Color buttonColor = WHITE;
  private Raylib.Color sliderOutlineColor = WHITE;
  boolean sliderOutline = false;

  private float min = 0;
  private float max = 1;
  private float value = min;

  private float divide;

  boolean active = false;

  Rectangle sliderButton;

  /**
   * Constructs a slider with the given dimensions, value range, and initial value.
   *
   * @param width The width of the slider.
   * @param height The height of the slider.
   * @param min The minimum selectable value.
   * @param max The maximum selectable value.
   * @param value The initial value.
   */
  public BarSlider(int width, int height, float min, float max, float value) {
    this.width = width;
    this.height = height;
    this.min = min;
    this.max = max;
    this.value = value;

    sliderButton = new Rectangle().width(25).height(height);
    this.divide = (float) (width - (int) sliderButton.width()) / (max - min);
    addPosX = (int) ((value - min) * divide);
  }

  /**
   * Sets the color of the slider track.
   *
   * @param sliderColor The track color.
   * @return This instance.
   */
  public BarSlider setSliderColor(Raylib.Color sliderColor) {
    this.sliderColor = sliderColor;
    return this;
  }

  /**
   * Sets the color of the slider button.
   *
   * @param buttonColor The button color.
   * @return This instance.
   */
  public BarSlider setButtonColor(Raylib.Color buttonColor) {
    this.buttonColor = buttonColor;
    return this;
  }

  /**
   * Enables or disables the slider outline.
   *
   * @param outlineActive Whether to display the outline.
   * @return This instance.
   */
  public BarSlider setSliderOutline(boolean outlineActive) {
    this.sliderOutline = outlineActive;
    return this;
  }

  /**
   * Sets the color of the slider outline.
   *
   * @param outlineColor The outline color.
   * @return This instance.
   */
  public BarSlider setSliderOutlineColor(Raylib.Color outlineColor) {
    this.sliderOutlineColor = outlineColor;
    return this;
  }

  public void setValue(float value) {
    this.value = Math.clamp(value, min, max);

    float normalized = (this.value - min) / (max - min);

    addPosX =
        Math.clamp((int) (topLeftX + normalized * width), 0, width - (int) sliderButton.width());
  }

  /**
   * Returns the currently selected value.
   *
   * @return The selected value.
   */
  public float getValue() {
    return value;
  }

  /**
   * Updates the slider position and selected value according to the input position while the left
   * mouse button is held down.
   *
   * @param input The input relative to the slider.
   */
  public void moveSliderBar(Input input) {
    if (input.mouseLeft().hold()) {
      addPosX = Math.clamp((int) input.xPos() - topLeftX, 0, width - (int) sliderButton.width());
      value = min + (float) addPosX / divide;
    }
  }

  public boolean getActive() {
    return active;
  }
}
