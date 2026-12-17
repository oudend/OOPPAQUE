package se.chalmers.group7.ui.components;

import se.chalmers.group7.ui.components.box.BoxBlock;
import se.chalmers.group7.ui.components.box.BoxProperties;

/**
 * An empty, transparent {@link BoxBlock} used to add space between other blocks.
 *
 * <p>Has no color, border, margin or padding. It only takes up the given width and height.
 */
public class Spacer extends BoxBlock {

  /**
   * Creates a spacer with the given size.
   *
   * @param width The width of the space.
   * @param height The height of the space.
   */
  public Spacer(int width, int height) {
    super(new BoxProperties(), width, height);
  }
}
