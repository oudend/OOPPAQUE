package se.chalmers.group7.core.registries;

public abstract class RecursiveRegistry<T, C> extends StrategyRegistry<T, RegistryContext<T, C>> {
  public RecursiveRegistry(String name) {
    super(name);
  }

  public void executeR(T t, C c) {
    this.execute(t, new RegistryContext<>(c, this::executeR));
  }
}
