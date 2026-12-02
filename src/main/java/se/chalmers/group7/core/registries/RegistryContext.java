package se.chalmers.group7.core.registries;

import java.util.function.BiConsumer;

public class RegistryContext<T, C> {
  protected final C context;
  protected final BiConsumer<T, C> executor;

  public RegistryContext(C c, BiConsumer<T, C> e) {
    this.context = c;
    this.executor = e;
  }

  public void executeFromRegistry(T t, C c) {
    executor.accept(t, c);
  }

  public C getContext() {
    return context;
  }
}
