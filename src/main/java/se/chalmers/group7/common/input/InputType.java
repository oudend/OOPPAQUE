package se.chalmers.group7.common.input;

/**
 * enum for the different types of input that can be created
 *
 * @see Input
 */
public enum InputType {
  /** Used for normally dispatched input events */
  normal,
  /** Used for input events that ghost the previously sent out input event */
  previous,
  /** Used for hold input catching */
  hold
}
