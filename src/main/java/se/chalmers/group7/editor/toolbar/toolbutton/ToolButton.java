package se.chalmers.group7.editor.toolbar.toolbutton;

import com.raylib.Raylib;
import se.chalmers.group7.ui.components.box.BoxBlock;
import se.chalmers.group7.ui.components.box.BoxProperties;
import se.chalmers.group7.ui.components.image.ImageBlock;
import se.chalmers.group7.viewport.tools.Tool;

/** A button for changing tools */
public class ToolButton extends BoxBlock {

  final Class<? extends Tool> toolClass;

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
}
