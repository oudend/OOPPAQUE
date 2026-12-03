package se.chalmers.group7.core.registries.observation;

import se.chalmers.group7.core.registries.RecursiveRegistry;

public class ObservationRegistry<T> extends RecursiveRegistry<T, Void, ObserverContext<T>> {
  public ObservationRegistry(String name) {
    super(name);
  }

  @Override
  public ObserverContext<T> createContext(Void c) {
    return new ObserverContext<>(c, this::executeR);
  }
}
