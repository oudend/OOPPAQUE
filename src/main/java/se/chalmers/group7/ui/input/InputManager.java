package se.chalmers.group7.ui.input;

import static com.raylib.Raylib.*;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import se.chalmers.group7.common.input.Button;
import se.chalmers.group7.common.input.Input;
import se.chalmers.group7.common.input.InputType;
import se.chalmers.group7.editor.colorpicker.colorwheel.ColorWheel;
import se.chalmers.group7.editor.colorpicker.colorwheel.ColorWheelInput;
import se.chalmers.group7.ui.common.block.LayoutBlock;
import se.chalmers.group7.ui.common.block.LayoutBlockDebugInput;
import se.chalmers.group7.ui.common.block.LayoutBlockInput;
import se.chalmers.group7.ui.common.layer.LayoutLayer;
import se.chalmers.group7.ui.common.layer.LayoutLayerInput;
import se.chalmers.group7.ui.components.box.BoxBlock;
import se.chalmers.group7.ui.components.box.BoxBlockInput;
import se.chalmers.group7.ui.input.registries.InputContext;
import se.chalmers.group7.ui.input.registries.InputHandlingRegistry;
import se.chalmers.group7.ui.layout.Bounds;

/** Handles input. */
public class InputManager {
  private static final Button INACTIVE = new Button(false, false, false);

  private Set<Integer> oldKeyCodes = new HashSet<>();
  private final Map<Integer, Target> heldTargets = new LinkedHashMap<>();
  private Target previousTarget;

  private record Position(int x, int y) {}

  private record Target(LayoutLayer layer, Position position) {}

  InputHandlingRegistry registry;

  public InputManager() {
    registry = new InputHandlingRegistry("INPUT");
    registerDefaultHandlers();
  }

  /**
   * Registers input at the current mouse position and at previously captured targets.
   *
   * @param layers The UI layers.
   * @param getStoredBounds A getter for computed bounds.
   */
  public void checkInput(List<LayoutLayer> layers, Function<LayoutBlock, Bounds> getStoredBounds) {
    Input input = getInput();
    Position currentPosition = new Position(input.globalX(), input.globalY());
    LayoutLayer currentLayer = findLayer(currentPosition, layers, getStoredBounds);
    Target currentTarget = currentLayer == null ? null : new Target(currentLayer, currentPosition);

    updateHeldTarget(MOUSE_BUTTON_LEFT, input.mouseLeft(), currentTarget);
    updateHeldTarget(MOUSE_BUTTON_RIGHT, input.mouseRight(), currentTarget);
    updateHeldTarget(MOUSE_BUTTON_MIDDLE, input.mouseMiddle(), currentTarget);

    if (previousTarget != null && !previousTarget.equals(currentTarget)) {
      dispatchInput(
          previousTarget,
          withDispatchPosition(input, InputType.previous, previousTarget.position()),
          layers,
          getStoredBounds);
    }

    dispatchInput(currentTarget, input, layers, getStoredBounds);

    heldTargets.values().removeIf(target -> !isAvailable(target, layers, getStoredBounds));
    for (Target target : new LinkedHashSet<>(heldTargets.values())) {
      dispatchInput(target, withHeldTarget(input, target), layers, getStoredBounds);
    }

    // Keep a captured target until its release has been dispatched.
    if (!input.mouseLeft().hold()) heldTargets.remove(MOUSE_BUTTON_LEFT);
    if (!input.mouseRight().hold()) heldTargets.remove(MOUSE_BUTTON_RIGHT);
    if (!input.mouseMiddle().hold()) heldTargets.remove(MOUSE_BUTTON_MIDDLE);

    previousTarget = currentTarget;
  }

  private LayoutLayer findLayer(
      Position position, List<LayoutLayer> layers, Function<LayoutBlock, Bounds> getStoredBounds) {
    for (LayoutLayer layer : layers.reversed()) {
      Bounds bounds = getStoredBounds.apply(layer);
      if (bounds != null && bounds.isInside(position.x(), position.y())) return layer;
    }
    return null;
  }

  private boolean isAvailable(
      Target target, List<LayoutLayer> layers, Function<LayoutBlock, Bounds> getStoredBounds) {
    return target != null
        && layers.contains(target.layer())
        && getStoredBounds.apply(target.layer()) != null;
  }

  private void dispatchInput(
      Target target,
      Input input,
      List<LayoutLayer> layers,
      Function<LayoutBlock, Bounds> getStoredBounds) {
    if (!isAvailable(target, layers, getStoredBounds)) return;
    registry.dispatch(target.layer(), new InputContext(input, getStoredBounds));
  }

  private void updateHeldTarget(int button, Button state, Target currentTarget) {
    if (state.down()) {
      if (currentTarget == null) heldTargets.remove(button);
      else heldTargets.put(button, currentTarget);
    } else if (!state.hold() && !state.released()) {
      heldTargets.remove(button);
    }
  }

  private Input withDispatchPosition(Input input, InputType type, Position position) {
    return withDispatchPosition(
        input, type, position, input.mouseLeft(), input.mouseRight(), input.mouseMiddle());
  }

  private Input withHeldTarget(Input input, Target target) {
    return withDispatchPosition(
        input,
        InputType.hold,
        target.position(),
        target.equals(heldTargets.get(MOUSE_BUTTON_LEFT)) ? input.mouseLeft() : INACTIVE,
        target.equals(heldTargets.get(MOUSE_BUTTON_RIGHT)) ? input.mouseRight() : INACTIVE,
        target.equals(heldTargets.get(MOUSE_BUTTON_MIDDLE)) ? input.mouseMiddle() : INACTIVE);
  }

  private Input withDispatchPosition(
      Input input, InputType type, Position position, Button left, Button right, Button middle) {
    return new Input(
        type,
        position.x(),
        position.y(),
        input.xPos(),
        input.yPos(),
        input.globalX(),
        input.globalY(),
        input.keys(),
        input.deltaX(),
        input.deltaY(),
        input.frameTime(),
        input.scroll(),
        left,
        right,
        middle);
  }

  private Input getInput() {
    Map<Integer, Button> keys = getKeys();

    int mouseX = GetMouseX();
    int mouseY = GetMouseY();
    Vector2 mouseDelta = GetMouseDelta();

    Button mouseLeft = getMouseButton(MOUSE_BUTTON_LEFT);
    Button mouseRight = getMouseButton(MOUSE_BUTTON_RIGHT);
    Button mouseMiddle = getMouseButton(MOUSE_BUTTON_MIDDLE);

    return new Input(
        InputType.normal,
        mouseX,
        mouseY,
        mouseX,
        mouseY,
        mouseX,
        mouseY,
        keys,
        mouseDelta.x(),
        mouseDelta.y(),
        GetFrameTime(),
        GetMouseWheelMove(),
        mouseLeft,
        mouseRight,
        mouseMiddle);
  }

  private Map<Integer, Button> getKeys() {
    Set<Integer> keyCodes = new HashSet<>(oldKeyCodes);

    int key = GetKeyPressed();
    while (key != 0) {
      keyCodes.add(key);
      key = GetKeyPressed();
    }

    Map<Integer, Button> keys = new HashMap<>();
    Set<Integer> heldKeyCodes = new HashSet<>();

    for (int k : keyCodes) {
      Button state = new Button(IsKeyPressed(k), IsKeyDown(k), IsKeyReleased(k));

      if (state.down() || state.hold() || state.released()) {
        keys.put(k, state);
      }

      if (state.hold()) {
        heldKeyCodes.add(k);
      }
    }

    oldKeyCodes = heldKeyCodes;
    return Map.copyOf(keys);
  }

  private Button getMouseButton(int button) {
    return new Button(
        IsMouseButtonPressed(button), IsMouseButtonDown(button), IsMouseButtonReleased(button));
  }

  private void registerDefaultHandlers() {
    registry.register(LayoutBlock.class, new LayoutBlockInput<>());
    registry.register(BoxBlock.class, new BoxBlockInput<>());
    registry.register(LayoutLayer.class, new LayoutLayerInput());
    registry.register(ColorWheel.class, new ColorWheelInput());
  }

  private void registerDebugHandlers() {
    registry.register(LayoutBlock.class, new LayoutBlockDebugInput<>());
  }

  public void setDebug(boolean debugEnable) {
    if (debugEnable) {
      registerDebugHandlers();
    } else {
      registerDefaultHandlers();
    }
  }
}
