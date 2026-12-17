package se.chalmers.group7.core.registries;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.chalmers.group7.common.registries.NoOpStrategy;
import se.chalmers.group7.common.registries.StrategyRegistry;

public class StrategyRegistryTest {
  private StrategyRegistry<Animal, String> registry;

  // Test hierarchy
  private static class Animal {}

  private static class Dog extends Animal {}

  private static class GoldenRetriever extends Dog {}

  private static class Cat extends Animal {}

  @BeforeEach
  void setUp() {
    registry = new StrategyRegistry<>("TestRegistry");
  }

  @Test
  @DisplayName("Executes strategy registered for exact runtime type")
  void executesExactStrategy() {
    AtomicReference<String> result = new AtomicReference<>();
    registry.register(Dog.class, (dog, ctx) -> result.set("dog:" + ctx));

    registry.execute(new Dog(), "run");

    assertEquals("dog:run", result.get());
  }

  @Test
  @DisplayName("Falls back to nearest registered superclass strategy")
  void fallsBackToSuperclassStrategy() {
    AtomicBoolean called = new AtomicBoolean(false);
    registry.register(Dog.class, (dog, ctx) -> called.set(true));

    // GoldenRetriever has no registered strategy, should fall back to Dog
    registry.execute(new GoldenRetriever(), "fetch");

    assertTrue(called.get());
  }

  @Test
  @DisplayName("Throws IllegalArgumentException when no compatible strategy exists")
  void throwsWhenNoStrategyRegistered() {
    assertThrows(IllegalArgumentException.class, () -> registry.execute(new Cat(), "meow"));
  }

  @Test
  @DisplayName("Default strategy is executed when no specific strategy matches")
  void executesDefaultStrategy() {
    AtomicReference<String> result = new AtomicReference<>();
    registry.setDefaultStrategy((animal, ctx) -> result.set("default"));

    registry.execute(new Cat(), "sleep");

    assertEquals("default", result.get());
  }

  @Test
  @DisplayName("New registration overrides cached fallback resolution")
  void reRegistrationClearsCache() {
    AtomicReference<String> result = new AtomicReference<>();
    registry.register(Dog.class, (dog, ctx) -> result.set("dog"));

    registry.execute(new GoldenRetriever(), null);
    assertEquals("dog", result.get());

    // Registering specific strategy for subclass should invalidate cache
    registry.register(GoldenRetriever.class, (retriever, ctx) -> result.set("retriever"));
    registry.execute(new GoldenRetriever(), null);

    assertEquals("retriever", result.get());
  }

  @Test
  @DisplayName("NoOpStrategy executes without error")
  void noOpStrategyWorks() {
    registry.register(Dog.class, new NoOpStrategy<>());
    assertDoesNotThrow(() -> registry.execute(new Dog(), "context"));
  }

  @Test
  @DisplayName("Throws NullPointerException when object to execute is null")
  void throwsOnNullObject() {
    assertThrows(NullPointerException.class, () -> registry.execute(null, "context"));
  }
}
