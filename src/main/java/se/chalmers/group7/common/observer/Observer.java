package se.chalmers.group7.common.observer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Supplier;

/** Polling based observer */
public class Observer {
  private final List<Observed<?>> observations = new ArrayList<>();

  /**
   * default observation with shallow reference checking.
   *
   * @param supplier The observed value
   * @param consumer What to run if the observation succeeds
   * @param <T> Type of the observed value
   */
  public <T> void subscribe(Supplier<T> supplier, Consumer<T> consumer) {
    observations.add(new Observed<T>(supplier, consumer, Object::equals));
  }

  /**
   * default observation with shallow reference checking.
   *
   * @param supplier The observed value
   * @param consumer What to run if the observation succeeds
   * @param equality Function for custom equality checking
   * @param <T> Type of the observed value
   */
  public <T> void subscribe(
      Supplier<T> supplier, Consumer<T> consumer, BiPredicate<T, T> equality) {
    observations.add(new Observed<T>(supplier, consumer, equality));
  }

  // not implemented right now.
  //    public <T> void unsubscribe()

  /** Polls the observer */
  public void poll() {
    for (Observed<?> observation : observations) {
      observation.poll();
    }
  }

  static class Observed<T> {
    private final Supplier<T> supplier;
    private final Consumer<T> consumer;
    private final BiPredicate<T, T> equality;

    private T previous;

    Observed(Supplier<T> supplier, Consumer<T> consumer, BiPredicate<T, T> equality) {
      this.supplier = supplier;
      this.consumer = consumer;
      this.equality = equality;
      previous = supplier.get();
    }

    void poll() {
      T current = supplier.get();

      if (previous == null) previous = current;

      if (!equality.test(previous, current)) {
        consumer.accept(current);

        previous = current;
      }
    }
  }
}
