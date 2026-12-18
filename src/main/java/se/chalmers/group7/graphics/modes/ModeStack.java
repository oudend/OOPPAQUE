package se.chalmers.group7.graphics.modes;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.function.Consumer;

/**
 * A generic stack-wrapper for switching Raylib-modes, which allows for recursive mode-calls.
 *
 * @param <T> Context-argument taken by the "begin"-method.
 */
final class ModeStack<T> {
  /** Stack storing each loaded context. */
  private final Deque<T> stack = new ArrayDeque<>();

  /** The begin method to use. */
  private final Consumer<T> begin;

  /** The end method to use. */
  private final Runnable end;

  /**
   * Creates a ModeStack that uses begin and end to change modes.
   *
   * @param begin A begin method, taking {@link T} as its parameter.
   * @param end An end method for the begin method.
   */
  public ModeStack(Consumer<T> begin, Runnable end) {
    this.begin = begin;
    this.end = end;
  }

  /**
   * Begin mode.
   *
   * @param t Begin-methods parameter/parameter-context.
   */
  public void begin(T t) {
    disable();
    begin.accept(t);
    stack.push(t);
  }

  /** End mode, and, if it exists, begin mode for the previous recursive mode-call. */
  public void end() {
    if (stack.isEmpty()) return;
    end.run();
    stack.pop();
    if (stack.isEmpty()) return;
    begin.accept(stack.peek());
  }

  /** Use to re-enable the mode after calling disable. */
  public void enable() {
    if (stack.isEmpty()) return;
    begin.accept(stack.peek());
  }

  /** Use to temporarily disable the mode. */
  public void disable() {
    if (stack.isEmpty()) return;
    end.run();
  }

  /**
   * See the context of the topmost item in the stack.
   *
   * @return Context of type {@link T} of the topmost mode-switch in the stack.
   */
  public T peek() {
    return stack.peek();
  }

  public boolean isEmpty() {
    return stack.isEmpty();
  }
}
