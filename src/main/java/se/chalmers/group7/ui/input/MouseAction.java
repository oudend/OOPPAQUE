package se.chalmers.group7.ui.input;

import se.chalmers.group7.common.input.Input;
import se.chalmers.group7.common.input.InputType;

/** Action wrapper handling different kinds of mouse clicks. */
public abstract class MouseAction implements Action {
  /**
   * {@inheritDoc}
   *
   * @param input {@inheritDoc}
   */
  @Override
  public final void executeAction(Input input) {
    if (input.type() != InputType.normal) return;

    if (input.mouseLeft().down()) {
      onMouseLeftDown();
    }
    if (input.mouseRight().down()) {
      onMouseRightDown();
    }
    if (input.mouseMiddle().down()) {
      onMouseMiddleDown();
    }

    if (input.mouseLeft().hold()) {
      onMouseLeftHold();
    }
    if (input.mouseRight().hold()) {
      onMouseRightHold();
    }
    if (input.mouseMiddle().hold()) {
      onMouseMiddleHold();
    }

    if (input.mouseLeft().released()) {
      onMouseLeftUp();
    }
    if (input.mouseRight().released()) {
      onMouseRightUp();
    }
    if (input.mouseMiddle().released()) {
      onMouseMiddleUp();
    }
  }

  protected void onMouseLeftDown() {}

  protected void onMouseRightDown() {}

  protected void onMouseMiddleDown() {}

  protected void onMouseLeftHold() {}

  protected void onMouseRightHold() {}

  protected void onMouseMiddleHold() {}

  protected void onMouseLeftUp() {}

  protected void onMouseRightUp() {}

  protected void onMouseMiddleUp() {}
}
