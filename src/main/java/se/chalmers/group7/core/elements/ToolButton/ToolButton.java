package se.chalmers.group7.core.elements.ToolButton;

import com.raylib.Raylib;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.ImageBlock.ImageBlock;
import se.chalmers.group7.core.observer.Observer;
import se.chalmers.group7.core.tools.Tool;

/** A button for changing tools */
public class ToolButton extends BoxBlock {

  final Class<? extends Tool> toolClass;

  private final Observer observer = new Observer();

  public ToolButton(
      BoxProperties properties,
      int width,
      int height,
      Raylib.Image image,
      Class<? extends Tool> toolClass) {
    super(properties, width, height);

    this.toolClass = toolClass;

    this.addChild(new ImageBlock(image, properties, width, height));
  }

  public Class<? extends Tool> getAssociatedToolClass() {
    return this.toolClass;
  }

  public String getToolID() {
    return this.toolClass.descriptorString();
  }

  public Observer getObserver() {
    return observer;
  }
}
