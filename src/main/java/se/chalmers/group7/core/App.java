package se.chalmers.group7.core;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.BoxBlock.PropagationStrategy;
import se.chalmers.group7.core.elements.CanvasBlock.ACanvasInput;
import se.chalmers.group7.core.elements.CanvasBlock.CanvasBlock;
import se.chalmers.group7.core.elements.ColorPalette.ColorPalette;
import se.chalmers.group7.core.elements.HelpButton.HelpButton;
import se.chalmers.group7.core.elements.HelpPopup.HelpPopup;
import se.chalmers.group7.core.elements.LayerBar.LayerBar;
import se.chalmers.group7.core.elements.LayerBar.LayerBarObserver;
import se.chalmers.group7.core.elements.LayerBar.LayerSettings.LayerSettings;
import se.chalmers.group7.core.elements.LayerBar.LayerSettings.LayerSettingsObserver;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.elements.ToolBar.ToolBar;
import se.chalmers.group7.core.elements.ToolButton.ToolButton;
import se.chalmers.group7.core.elements.ToolButton.ToolButtonObserver;
import se.chalmers.group7.core.input.Action;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.registries.ContextlessRecursiveRegistry;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.workspace.Workspace;
import se.chalmers.group7.core.workspace.WorkspaceFactory;
import se.chalmers.group7.core.workspace.WorkspaceManager;
import se.chalmers.group7.utils.NativeFileDialogs;

public class App {
  private final boolean debug;

  private final int width;
  private final int height;

  private final LayoutManager layoutManager = new LayoutManager();
  private LayoutBlock root;
  private LayoutLayer popupLayer;

  private final WorkspaceManager workspaceManager;

  private final ContextlessRecursiveRegistry<LayoutBlock> layoutObservation =
      new ContextlessRecursiveRegistry<>("Layout-Observer");

  public App(int width, int height, boolean debug) {
    NativeFileDialogs.initialize();

    this.debug = debug;

    this.width = width;
    this.height = height;

    InitWindow(this.width, this.height, "Demo");

    int workspaceWidth = 751; // width - 40;//1920;
    int workspaceHeight = 1200; // height-99;//

    Workspace workspace =
        WorkspaceFactory.create(workspaceWidth, workspaceHeight, new Camera(0, 0, 0.5f));

    workspaceManager = new WorkspaceManager(workspace);

    SetTargetFPS(60);

    initializeLayout();

    // should probably be move somewhere else
    // this is just for a quick example
    layoutObservation.register(BoxBlock.class, new PropagationStrategy<>());
    layoutObservation.register(ToolButton.class, new ToolButtonObserver());
    layoutObservation.register(LayerBar.class, new LayerBarObserver());
    layoutObservation.register(LayerSettings.class, new LayerSettingsObserver());
  }

  private void initializeLayout() {
    BoxBlock rootBox =
        new BoxBlock(
            new BoxProperties().setColor(DARKGRAY).setDirection(Direction.column), width, height);

    // contains sidebar + canvasblock
    BoxBlock mainPanel =
        new BoxBlock(new BoxProperties().setDirection(Direction.row), width, height - 59);

    int layerBarWidth = 200;

    BoxBlock canvasBox =
        new BoxBlock(
            new BoxProperties().setBorderSize(5).setBorderColor(GRAY),
            width - 59 - layerBarWidth,
            height - 70);

    BoxBlock layerBar = new LayerBar(workspaceManager, layerBarWidth, height - 70);

    BoxBlock topBar = new BoxBlock(new BoxProperties().setDirection(Direction.row), width, 70);

    // also needs to account for borderSize * 2, hence the - 10
    CanvasBlock canvas =
        new CanvasBlock(width - 59 - 10 - layerBarWidth, height - 70 - 10, workspaceManager);
    canvas.addAction(new ACanvasInput(canvas));
    canvasBox.addChild(canvas);

    popupLayer = buildHelpPopUp();

    BoxBlock toolBar = buildToolBar();

    BoxBlock colorPalette = buildColorPalette();

    mainPanel.addChild(colorPalette);
    mainPanel.addChild(canvasBox);
    mainPanel.addChild(layerBar);

    topBar.addChild(toolBar);
    topBar.addChild(new HelpButton(layoutManager, popupLayer, 120, 70));

    rootBox.addChild(topBar);
    rootBox.addChild(mainPanel);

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

    layoutManager.addLayer(layer);
  }

  /**
   * helper method for building the Help popup
   *
   * @return the modal (along w/ text)
   */
  private LayoutLayer buildHelpPopUp() {
    return new HelpPopup(layoutManager, popupLayer, width, height);
  }

  /**
   * helper method for building toolbar (only for readability)
   *
   * @return the toolbar (along w/ tools)
   */
  private BoxBlock buildToolBar() {
    return new ToolBar(workspaceManager, width - 120, 70);
  }

  /**
   * helper method for building a color-palette
   *
   * @return The color palette (along w/ color-swatches)
   */
  private BoxBlock buildColorPalette() {
    int colorPalettePadding = 12;
    return new ColorPalette(workspaceManager, width, height, colorPalettePadding);
  }

  /** Start and run the program-loop. */
  public void run() {
    while (!WindowShouldClose()) {
      layoutManager.update();
      layoutObservation.dispatch(root);
    }
    NativeFileDialogs.dispose();
    CloseWindow();
  }
}
