package se.chalmers.group7.editor.layerbar.layersettings;

import static com.raylib.Colors.BLACK;
import static com.raylib.Colors.WHITE;

import se.chalmers.group7.common.observer.Observer;
import se.chalmers.group7.ui.components.box.BoxBlock;
import se.chalmers.group7.ui.components.box.BoxProperties;
import se.chalmers.group7.ui.components.box.Direction;
import se.chalmers.group7.ui.components.slider.ASliderInput;
import se.chalmers.group7.ui.components.slider.BarSlider;
import se.chalmers.group7.ui.components.text.TextBlock;

public class LayerSettings extends BoxBlock {
  /**
   * Constructs an empty box block with the given properties and dimensions.
   *
   * @param width The total width of the block.
   * @param height The total height of the block.
   */
  public LayerSettings(
      se.chalmers.group7.viewport.layers.LayerSettings settings, int width, int height) {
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
