package se.chalmers.group7.core.elements.LayoutBlock;

import java.util.ArrayList;
import java.util.List;
import se.chalmers.group7.core.input.Action;
import se.chalmers.group7.core.observer.Observer;

/**
 * Abstract base class for layout blocks.
 *
 * <p>A layout block represents an element within a layout and defines its dimensions and associated
 * input actions.
 *
 * @see LayoutBlockInput
 */
public abstract class LayoutBlock {
  protected int width = 0;
  protected int height = 0;

  protected Observer observer = new Observer();

  protected final List<Action> actions = new ArrayList<>();

  /**
   * Registers an action to be executed when input is handled by the block.
   *
   * @param action The action to register.
   */
  public void addAction(Action action) {
    actions.add(action);
  }

  /**
   * Removes the first occurrence of the specified action from the block. If the action is not
   * registered, this method has no effect.
   *
   * @param action The action to remove.
   */
  public void removeAction(Action action) {
    actions.remove(action);
  }

  /**
   * Returns the width of the block.
   *
   * @return The width of the block.
   */
  public int getWidth() {
    return width;
  }

  /**
   * Returns the height of the block.
   *
   * @return The height of the block.
   */
  public int getHeight() {
    return height;
  }

  public void poll() {
    observer.poll();
  }

  /**
   * Returns the registered actions in registration order.
   *
   * <p>The returned list is the underlying mutable list of actions.
   *
   * @return The list of registered actions.
   */
  final List<Action> getActions() {
    return actions;
  }
}
