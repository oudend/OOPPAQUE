package se.chalmers.group7.core.registries.observation;

import java.util.function.BiConsumer;
import se.chalmers.group7.core.registries.RegistryContext;

public class ObserverContext<T> extends RegistryContext<T, Void> {
  public ObserverContext(Void v, BiConsumer<T, Void> e) {
    super(v, e);
  }
}
