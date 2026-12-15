package se.chalmers.group7.core;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.BoxBlock.PropagationStrategy;
import se.chalmers.group7.core.elements.CanvasBlock.ACanvasInput;
import se.chalmers.group7.core.elements.CanvasBlock.CanvasBlock;
import se.chalmers.group7.core.elements.ColorPicker.ColorPicker;
import se.chalmers.group7.core.elements.HelpButton.HelpButton;
import se.chalmers.group7.core.elements.HelpPopup.HelpPopup;
import se.chalmers.group7.core.elements.LayerBar.LayerBar;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.elements.ToolBar.ToolBar;
import se.chalmers.group7.core.elements.ToolSettings.ToolSettings;
import se.chalmers.group7.core.elements.ToolSettings.ToolSettingsObserver;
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

    int workspaceWidth = 1920; // width - 40;//1920;F
    int workspaceHeight = 1080; // height-99;//

    Workspace workspace =
        WorkspaceFactory.create(workspaceWidth, workspaceHeight, new Camera(0, 0, 0.5f));

    workspaceManager = new WorkspaceManager(workspace);

    SetTargetFPS(60);

    initializeLayout();

    // should probably be move somewhere else
    // this is just for a quick example
    layoutObservation.register(BoxBlock.class, new PropagationStrategy<>());
    layoutObservation.register(ToolSettings.class, new ToolSettingsObserver());
  }

  private void initializeLayout() {
    BoxBlock window =
        new BoxBlock(
            new BoxProperties().setColor(DARKGRAY).setDirection(Direction.column), width, height);

    BoxBlock topbar = buildTopbar();
    BoxBlock mainPanel = buildMainPanel();

    window.addChild(topbar);
    window.addChild(mainPanel);

    root = window;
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

  private BoxBlock buildMainPanel() {

    BoxBlock mainPanel =
        new BoxBlock(new BoxProperties().setDirection(Direction.row), width, height - 59);

    BoxBlock canvasBox =
        new BoxBlock(
            new BoxProperties().setBorderSize(5).setBorderColor(GRAY),
            width - 59 - 210, // - toolBarWidth - optionPanelWidth
            height - 70);

    BoxBlock optionPanel = buildOptionPanel();

    BoxBlock toolBar = new ToolBar(workspaceManager, 59, height);

    mainPanel.addChild(toolBar);
    mainPanel.addChild(canvasBox);
    mainPanel.addChild(optionPanel);

    // also needs to account for borderSize * 2, hence the - 10
    CanvasBlock canvas = new CanvasBlock(width - 59 - 10, height - 70 - 10, workspaceManager);
    canvas.addAction(new ACanvasInput(canvas));
    canvasBox.addChild(canvas);

    return mainPanel;
  }

  private BoxBlock buildTopbar() {
    BoxBlock topbar = new BoxBlock(new BoxProperties().setDirection(Direction.row), width, 70);

    popupLayer = buildHelpPopUp();

    // hard coded
    BoxBlock toolSettings = new ToolSettings(workspaceManager, width - 120, height);
    topbar.addChild(toolSettings);
    topbar.addChild(new HelpButton(layoutManager, popupLayer, 120, 70));

    return topbar;
  }

  private BoxBlock buildOptionPanel() {
    BoxBlock optionPanel =
        new BoxBlock(
            new BoxProperties().setColor(DARKBLUE).setDirection(Direction.column), 210, height);
    BoxBlock colorPicker = new ColorPicker(workspaceManager, 210, 200 + 210);
    // 70 from topBar
    BoxBlock layerBar = new LayerBar(workspaceManager, 210, height - (200 + 210 + 70));

    optionPanel.addChild(colorPicker);
    optionPanel.addChild(layerBar);
    return optionPanel;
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
