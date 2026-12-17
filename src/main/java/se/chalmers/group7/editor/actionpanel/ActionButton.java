package se.chalmers.group7.editor.actionpanel;

import com.raylib.Raylib;
import se.chalmers.group7.ui.components.box.BoxBlock;
import se.chalmers.group7.ui.components.box.BoxProperties;
import se.chalmers.group7.ui.components.image.ImageBlock;

public class ActionButton extends BoxBlock {
  public ActionButton(BoxProperties properties, int width, int height, Raylib.Image image) {
    super(properties, width, height);
    this.addChild(new ImageBlock(image, properties, width, height));
  }
}
