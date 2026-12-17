package se.chalmers.group7.core.modes;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import se.chalmers.group7.ui.modes.ModeStack;

public class ConcreteModeTest {

  /**
   * Example concrete mode representing a color tint mode (like BlendMode or ShaderMode) that wraps
   * ModeStack with domain-specific logic.
   */
  private static class ColorTintManager {
    private String activeColor = "NONE";
    private final List<String> changeLog = new ArrayList<>();

    private final ModeStack<String> modeStack =
        new ModeStack<>(
            color -> {
              this.activeColor = color;
              changeLog.add("Applied tint: " + color);
            },
            () -> {
              this.activeColor = "NONE";
              changeLog.add("Reset tint to default");
            });

    public void begin(String color) {
      modeStack.begin(color);
    }

    public void end() {
      modeStack.end();
    }

    public String getActiveColor() {
      return activeColor;
    }

    public List<String> getChangeLog() {
      return changeLog;
    }
  }

  private ColorTintManager tintManager;

  @BeforeEach
  void setUp() {
    tintManager = new ColorTintManager();
  }

  @Test
  @DisplayName("Concrete mode begins with default state and applies first mode")
  void initialAndFirstMode() {
    assertEquals("NONE", tintManager.getActiveColor());

    tintManager.begin("RED");
    assertEquals("RED", tintManager.getActiveColor());
  }

  @Test
  @DisplayName("Nested concrete mode transitions and restores previous state sequentially")
  void nestedModeTransitionsAndRestores() {
    tintManager.begin("RED");
    assertEquals("RED", tintManager.getActiveColor());

    tintManager.begin("BLUE");
    assertEquals("BLUE", tintManager.getActiveColor());

    // Exit nested BLUE -> should restore RED
    tintManager.end();
    assertEquals("RED", tintManager.getActiveColor());

    // Exit root RED -> should return to NONE
    tintManager.end();
    assertEquals("NONE", tintManager.getActiveColor());
  }

  @Test
  @DisplayName("Concrete mode accurately logs all begin and end cycles")
  void executionLogMatchesExpectedLifecycle() {
    tintManager.begin("RED");
    tintManager.begin("GREEN");
    tintManager.end();
    tintManager.end();

    assertEquals(
        List.of(
            "Applied tint: RED",
            "Reset tint to default", // RED disabled for GREEN
            "Applied tint: GREEN",
            "Reset tint to default", // GREEN ended
            "Applied tint: RED", // RED restored
            "Reset tint to default" // RED ended
            ),
        tintManager.getChangeLog());
  }
}
