package se.chalmers.group7.core.elements.ToolButton;

import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlock;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlockProperties;
import se.chalmers.group7.core.observer.Observer;
import se.chalmers.group7.core.tools.Tool;

public class ToolButton extends TextBoxBlock {

  final Class<? extends Tool> toolClass;

  private final Observer observer = new Observer();

  public ToolButton(
      TextBoxBlockProperties properties,
      int width,
      int height,
      String label,
      Class<? extends Tool> toolClass) {
    super(properties, width, height, label);

    this.toolClass = toolClass;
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
