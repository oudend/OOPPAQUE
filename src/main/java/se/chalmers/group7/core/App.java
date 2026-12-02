package se.chalmers.group7.core;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.CanvasBlock.ACanvasInput;
import se.chalmers.group7.core.elements.CanvasBlock.AChangeColor;
import se.chalmers.group7.core.elements.CanvasBlock.CanvasBlock;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.input.Action;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.input.InputManager;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.view.LayoutComposer;
import se.chalmers.group7.core.workspace.Workspace;
import se.chalmers.group7.core.workspace.WorkspaceFactory;

public class App {
  private final boolean debug;

  private final int width;
  private final int height;

  private final InputManager inputManager = new InputManager();
  private LayoutComposer layoutComposer;
  private LayoutBlock root;

  private final Workspace workspace;

  public App(int width, int height, boolean debug) {
    this.debug = debug;

    this.width = width;
    this.height = height;

    InitWindow(this.width, this.height, "Demo");

    int workspaceWidth = 1920; // width - 40;//1920;F
    int workspaceHeight = 1080; // height-99;//

    workspace = WorkspaceFactory.create(workspaceWidth, workspaceHeight, new Camera(0, 0, 0.5f));

    SetTargetFPS(60);

    initializeLayout();
  }

  private void initializeLayout() {
    BoxBlock rootBox = new BoxBlock(
        new BoxProperties().setColor(DARKGRAY).setDirection(Direction.column), width, height);

    BoxBlock popupBlock = new BoxBlock(
        new BoxProperties().setColor(DARKGRAY).setBorderSize(2).setBorderColor(WHITE).setDirection(Direction.column),
        width / 2, height / 2);

    BoxBlock canvasBox = new BoxBlock(
        new BoxProperties().setBorderSize(5).setBorderColor(GRAY).setMarginY(15).setMarginX(15),
        width,
        height - 59);

    CanvasBlock canvas = new CanvasBlock(width - 40, height - 99, workspace);
    canvas.addAction(new ACanvasInput(canvas));
    canvasBox.addChild(canvas);

    BoxBlock colorPalette = new BoxBlock(
        new BoxProperties().setColor(LIGHTGRAY).setBorderColor(BLACK).setPaddingY(12),
        width,
        59);

    Color[] colors = {
        BLACK, WHITE, RED, GREEN, BLUE, YELLOW, DARKBLUE, DARKGREEN, PURPLE, PINK, ORANGE, BROWN,
        DARKBROWN, RAYWHITE, LIGHTGRAY, GRAY, DARKGRAY
    };
    // trust the process
    int colorBlockSize = 35;
    int colorSpacing = (width - (colorBlockSize * colors.length)) / (2 * (colors.length - 1));
    for (Color color : colors) {
      LayoutBlock colorBlock = new BoxBlock(
          new BoxProperties()
              .setColor(color)
              .setBorderColor(BLACK)
              .setBorderSize(5)
              .setMarginX(colorSpacing),
          colorBlockSize + 2 * colorSpacing,
          colorBlockSize);

      colorBlock.addAction(new AChangeColor(workspace, color));

      colorPalette.addChild(colorBlock);
    }

    // Generate Command table.

    String[] commands = { "M - Move Tool", "A - Draw Tool", "Ctrl + Z - Undo", "Ctrl + Y - Redo" };
    for (String command : commands) {
      LayoutBlock commandDescriptionBlock = new BoxBlock(
          new BoxProperties()
              .setColor(BEIGE)
              .setMarginX(8)
              .setMarginY(8),
          popupBlock.getWidth(),
          popupBlock.getHeight() / 4);

      popupBlock.addChild(commandDescriptionBlock);
    }
    ;

    rootBox.addChild(colorPalette);
    rootBox.addChild(canvasBox);

    root = rootBox;
    if (debug) {
      root.addAction(
          new Action() {
            @Override
            public void executeAction(Input input) {
              if (IsKeyDown(KEY_M)) {
                rlCheckErrors();
              }
            }
          });
    }
    LayoutLayer layer = new LayoutLayer(root, 0, 0, width, height);
    LayoutLayer popupLayer = new LayoutLayer(popupBlock, -width / 4, height / 4, width, height);

    layoutComposer = new LayoutComposer();
    layoutComposer.addLayer(layer);
    layoutComposer.addLayer(popupLayer);
  }

  public void run() {
    while (!WindowShouldClose()) {
      inputManager.evaluateInput(root);

      if (debug) {
        layoutComposer.drawWithFPS();
      } else {
        layoutComposer.draw();
      }
    }
    CloseWindow();
  }
}
