package se.chalmers.group7.common.registries;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

/**
 * A registry that selects and executes strategies based on the runtime type of an object.
 *
 * <p>If no strategy is registered for the exact runtime type, the nearest superclass with a
 * registered strategy is used.
 *
 * @param <T> Base type of the objects handled by this registry.
 * @param <C> Type for the execution context.
 */
public class StrategyRegistry<T, C> {
  private final Logger logger;

  /** Stores explicitly registered type-strategy mappings. */
  private final Map<Class<?>, Strategy<T, C>> registry = new HashMap<>();

  /**
   * Caches resolved strategies by runtime type, including strategies inherited from registered
   * superclasses.
   */
  private final Map<Class<?>, Strategy<T, C>> cachedStrategies = new HashMap<>();

  /**
   * Creates a strategy registry with a named logger.
   *
   * @param name Registry name used to identify its log messages.
   */
  public StrategyRegistry(String name) {
    logger = Logger.getLogger("[" + name + "]");
  }

  /**
   * Registers a strategy for the given type, replacing any previously registered strategy for that
   * type. Invalidates the strategy resolution cache.
   *
   * @param type Class representing the type to register.
   * @param strategy Strategy operating on the given type or one of its supertypes.
   * @param <M> Type being registered.
   */
  public <M extends T> void register(Class<M> type, Strategy<? super M, C> strategy) {
    registry.put(type, (t, c) -> strategy.execute(type.cast(t), c));
    cachedStrategies.clear();
  }

  /**
   * Sets a default strategy to use if no explicit strategy is provided for a given type.
   *
   * @param strategy Strategy operating on the given type or one of its supertypes.
   */
  public void setDefaultStrategy(Strategy<? super T, C> strategy) {
    registry.put(Object.class, strategy::execute);
    cachedStrategies.clear();
  }

  /**
   * Resolves and executes the strategy for the runtime type of the given object.
   *
   * @param t Object to act upon.
   * @param c Execution context.
   * @throws IllegalArgumentException If no compatible strategy is registered.
   * @throws NullPointerException If {@code t} is null.
   */
  public void execute(T t, C c) {
    getStrategy(t.getClass()).execute(t, c);
  }

  /**
   * Executes the strategy corresponding to the specified type.
   *
   * @param type The type to resolve a strategy for.
   * @param m The object to act upon.
   * @param c The execution context.
   * @param <M> The type to dispatch as.
   */
  public <M extends T> void execute(Class<M> type, M m, C c) {
    getStrategy(type).execute(m, c);
  }

  /**
   * Resolves the strategy for the given type, using a cached strategy if available.
   *
   * <p>If no strategy is registered for the exact type, traverses its superclass hierarchy until a
   * registered strategy is found. Warns about the lack of an explicit strategy, and caches the
   * resolved strategy for subsequent lookups.
   *
   * @param type Type to resolve a strategy for.
   * @return Strategy registered for the given type or its nearest registered superclass.
   * @throws IllegalArgumentException If no compatible strategy is registered.
   */
  protected Strategy<T, C> getStrategy(Class<?> type) {
    if (cachedStrategies.containsKey(type)) return cachedStrategies.get(type);

    Class<?> currentType = type;

    while (currentType != null) {
      Strategy<T, C> strategy = registry.get(currentType);

      if (strategy != null) {
        // log a warning if the object has no explicitly registered strategy
        if (currentType != type) {
          logger.info(
              "No operation registered for "
                  + type.getSimpleName()
                  + ". Falling back to "
                  + currentType.getSimpleName());
        }

        cachedStrategies.put(type, strategy);
        return strategy;
      }

      currentType = currentType.getSuperclass();
    }

    throw new IllegalArgumentException("No compatible operation registered for " + type.getName());
  }
}
