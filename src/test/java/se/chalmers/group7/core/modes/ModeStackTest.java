package se.chalmers.group7.core.modes;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.chalmers.group7.ui.modes.ModeStack;

public class ModeStackTest {

  private List<String> events;
  private ModeStack<String> modeStack;

  @BeforeEach
  void setUp() {
    events = new ArrayList<>();
    modeStack = new ModeStack<>(mode -> events.add("begin:" + mode), () -> events.add("end"));
  }

  @Test
  @DisplayName("Initial stack is empty")
  void initialState() {
    assertTrue(modeStack.isEmpty());
    assertNull(modeStack.peek());
  }

  @Test
  @DisplayName("begin() starts mode on empty stack without prior disable")
  void beginSingleMode() {
    modeStack.begin("ModeA");

    assertFalse(modeStack.isEmpty());
    assertEquals("ModeA", modeStack.peek());
    assertEquals(List.of("begin:ModeA"), events);
  }

  @Test
  @DisplayName("Nested begin() disables previous mode before starting new mode")
  void nestedBeginDisablesPrevious() {
    modeStack.begin("ModeA");
    events.clear();

    modeStack.begin("ModeB");

    assertEquals("ModeB", modeStack.peek());
    // ModeA should be ended, then ModeB begun
    assertEquals(List.of("end", "begin:ModeB"), events);
  }

  @Test
  @DisplayName("end() exits current mode and restores previous mode")
  void endRestoresPreviousMode() {
    modeStack.begin("ModeA");
    modeStack.begin("ModeB");
    events.clear();

    modeStack.end();

    assertEquals("ModeA", modeStack.peek());
    // ModeB ended, then ModeA re-begun
    assertEquals(List.of("end", "begin:ModeA"), events);
  }

  @Test
  @DisplayName("end() on single item ends mode and leaves stack empty")
  void endLastItemLeavesStackEmpty() {
    modeStack.begin("ModeA");
    events.clear();

    modeStack.end();

    assertTrue(modeStack.isEmpty());
    assertEquals(List.of("end"), events);
  }

  @Test
  @DisplayName("end(), disable(), and enable() on empty stack are safe no-ops")
  void operationsOnEmptyStackDoNothing() {
    assertDoesNotThrow(() -> {
      modeStack.end();
      modeStack.disable();
      modeStack.enable();
    });

    assertTrue(events.isEmpty());
    assertTrue(modeStack.isEmpty());
  }

  @Test
  @DisplayName("disable() and enable() temporarily suspend and resume active mode")
  void disableAndEnable() {
    modeStack.begin("ModeA");
    events.clear();

    modeStack.disable();
    assertEquals(List.of("end"), events);
    assertEquals("ModeA", modeStack.peek()); // Context is preserved

    events.clear();
    modeStack.enable();
    assertEquals(List.of("begin:ModeA"), events);
    assertEquals("ModeA", modeStack.peek());
  }
}
