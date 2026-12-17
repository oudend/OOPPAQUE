package se.chalmers.group7.common.registries;

/**
 * Dispatches an object using an explicitly specified type.
 *
 * @param <T> The base type of the objects.
 * @param <C> The execution context type.
 */
@FunctionalInterface
public interface TypedDispatcher<T, C> {

  <M extends T> void dispatch(Class<M> type, M m, C c);
}
