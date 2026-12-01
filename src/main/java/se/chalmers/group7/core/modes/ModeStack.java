package se.chalmers.group7.core.modes;

import java.util.Stack;
import java.util.function.Consumer;

final class ModeStack<T> {
  private final Stack<T> stack = new Stack<>();
  private final Consumer<T> begin;
  private final Runnable end;

  public ModeStack(Consumer<T> begin, Runnable end) {
    this.begin = begin;
    this.end = end;
  }

  public void begin(T t) {
    begin.accept(t);
    stack.add(t);
  }

  public void end() {
    end.run();
    stack.pop();
    if (stack.isEmpty()) return;
    begin.accept(stack.peek());
  }

  public T peek() {
    return stack.peek();
  }
}
