package se.chalmers.group7.core.registries;

public abstract class RecursiveRegistry<T, C, R extends RegistryContext<T, C>>
    extends StrategyRegistry<T, R> {
  public RecursiveRegistry(String name) {
    super(name);
  }

  protected abstract R createContext(C c);

  public void executeR(T t, C c) {
    this.execute(t, createContext(c));
  }
}
