package se.chalmers.group7.core.elements.LayoutBlock;

import java.util.Collections;
import java.util.List;
import se.chalmers.group7.core.input.Action;

public abstract class LayoutBlock {
  protected int width;
  protected int height;

  protected List<Action> actions;

  public void addAction(Action action) {
    actions.add(action);
  }

  public void removeAction(Action action) {
    actions.remove(action);
  }

  public int getWidth() {
    return width;
  }

  public int getHeight() {
    return height;
  }

  final List<Action> getActions() {
    if (actions == null) return Collections.emptyList();
    return actions;
  }
}
