package se.chalmers.group7.core.input;

public interface Actionable {
  void evaluateInput(Input input);

  void addAction(Action action);

  void removeAction(Action action);
}
