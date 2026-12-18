package se.chalmers.group7.ui.input;

import se.chalmers.group7.common.input.Input;

/**
 * Represents an action evaluated in response to user input.
 *
 * @see Input
 */
@FunctionalInterface
public interface Action {
  /**
   * Perform an action using the given input.
   *
   * @param input The input to evaluate.
   */
  void executeAction(Input input);
}
