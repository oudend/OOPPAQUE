package se.chalmers.group7.core.input;

import static com.raylib.Raylib.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlockInput;
import se.chalmers.group7.core.elements.ColorPicker.ColorWheel.ColorWheel;
import se.chalmers.group7.core.elements.ColorPicker.ColorWheel.ColorWheelInput;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlockInput;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayerInput;
import se.chalmers.group7.core.elements.SrollBox.ScrollBox;
import se.chalmers.group7.core.elements.SrollBox.ScrollBoxInput;
import se.chalmers.group7.core.registries.input.InputHandlingRegistry;

/** Handles input. */
public class InputManager {
  Set<Integer> oldKeyCodes = new HashSet<>();

  InputHandlingRegistry registry;

  public InputManager() {
    registry = new InputHandlingRegistry("INPUT");
    registerDefaultHandlers();
  }

  /**
   * Registers input for the topmost layer that the mouse cursor is hovering over.
   *
   * @param layers The UI layers.
   */
  public void checkInput(List<LayoutLayer> layers) {
    Input input = getInput();
    for (LayoutLayer layer : layers.reversed()) {
      if (input.xPos() < layer.getXPos()
          | input.xPos() > layer.getXPos() + layer.getWidth()
          | input.yPos() < layer.getYPos()
          | input.yPos() > layer.getYPos() + layer.getHeight()) continue;
      registry.dispatch(layer, input);
      break;
    }
  }

  private Input getInput() {
    Set<Integer> keyCodes = new HashSet<>();

    int key = GetKeyPressed();
    while (key != 0) {
      keyCodes.add(key);
      key = GetKeyPressed();
    }
    for (int k : oldKeyCodes) {
      if (IsKeyDown(k)) keyCodes.add(k);
    }
    oldKeyCodes = keyCodes;

    Vector2 mouseDelta = GetMouseDelta();

    return new Input(
        GetMouseX(),
        GetMouseY(),
        GetMouseX(),
        GetMouseY(),
        keyCodes,
        mouseDelta.x(),
        mouseDelta.y(),
        new mouseButton(
            IsMouseButtonPressed(MOUSE_BUTTON_LEFT),
            IsMouseButtonDown(MOUSE_BUTTON_LEFT),
            IsMouseButtonReleased(MOUSE_BUTTON_LEFT)),
        new mouseButton(
            IsMouseButtonPressed(MOUSE_BUTTON_RIGHT),
            IsMouseButtonDown(MOUSE_BUTTON_RIGHT),
            IsMouseButtonReleased(MOUSE_BUTTON_RIGHT)),
        new mouseButton(
            IsMouseButtonPressed(MOUSE_BUTTON_MIDDLE),
            IsMouseButtonDown(MOUSE_BUTTON_MIDDLE),
            IsMouseButtonReleased(MOUSE_BUTTON_MIDDLE)));
  }

  private void registerDefaultHandlers() {
    registry.register(LayoutBlock.class, new LayoutBlockInput<>());
    registry.register(BoxBlock.class, new BoxBlockInput<>());
    registry.register(LayoutLayer.class, new LayoutLayerInput());
    registry.register(ScrollBox.class, new ScrollBoxInput());
    registry.register(ColorWheel.class, new ColorWheelInput());
  }
}
