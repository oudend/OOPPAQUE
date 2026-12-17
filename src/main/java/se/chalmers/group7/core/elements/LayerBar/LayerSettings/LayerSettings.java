package se.chalmers.group7.core.elements.LayerBar.LayerSettings;

import static com.raylib.Colors.BLACK;
import static com.raylib.Colors.WHITE;

import se.chalmers.group7.core.elements.BarSlider.ASliderInput;
import se.chalmers.group7.core.elements.BarSlider.BarSlider;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.TextBlock.TextBlock;
import se.chalmers.group7.core.observer.Observer;

public class LayerSettings extends BoxBlock {

  private final Observer observer = new Observer();

  /**
   * Constructs an empty box block with the given properties and dimensions.
   *
   * @param width The total width of the block.
   * @param height The total height of the block.
   */
  public LayerSettings(
      se.chalmers.group7.core.layers.LayerSettings settings, int width, int height) {
    super(new BoxProperties().setDirection(Direction.row).setColor(WHITE), width, height);

    addChild(new TextBlock(settings.getBlendingMode().toString(), 16, BLACK));

    var text = new TextBlock(Float.toString(settings.getOpacity()), 16, BLACK);
    addChild(text);
    var slider = new BarSlider(86, 8, 0f, 1f, settings.getOpacity());

    slider.addAction(new ASliderInput(slider));

    observer.subscribe(
        settings::getOpacity,
        value -> {
          text.setText(Float.toString(value));
        });

    observer.subscribe(slider::getValue, settings::setOpacity);

    addChild(slider);
  }

  public Observer getObserver() {
    return observer;
  }
}
