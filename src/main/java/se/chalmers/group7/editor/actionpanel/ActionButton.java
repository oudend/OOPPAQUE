package se.chalmers.group7.editor.actionpanel;

import com.raylib.Raylib;
import se.chalmers.group7.ui.components.box.BoxBlock;
import se.chalmers.group7.ui.components.box.BoxProperties;
import se.chalmers.group7.ui.components.image.ImageBlock;

/** Button with an image */
public class ActionButton extends BoxBlock {
  /**
   * Creates a button with, a given set of properties, a given width, height, and an image
   *
   * @param properties The properties of the button-component.
   * @param width The total width of the button-component.
   * @param height The total height of the button-component.
   * @param image The image to display on the button
   */
  public ActionButton(BoxProperties properties, int width, int height, Raylib.Image image) {
    super(properties, width, height);
    this.addChild(new ImageBlock(image, properties, width, height));
  }
}
