package se.chalmers.group7.app;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import se.chalmers.group7.common.input.Input;
import se.chalmers.group7.editor.actionpanel.ActionPanel;
import se.chalmers.group7.editor.colorpicker.ColorPicker;
import se.chalmers.group7.editor.files.NativeFileDialogs;
import se.chalmers.group7.editor.help.HelpButton;
import se.chalmers.group7.editor.help.HelpPopup;
import se.chalmers.group7.editor.layerbar.LayerBar;
import se.chalmers.group7.editor.toolbar.ToolBar;
import se.chalmers.group7.editor.toolsettings.ToolSettings;
import se.chalmers.group7.editor.viewport.CanvasBlock.ACanvasInput;
import se.chalmers.group7.editor.viewport.CanvasBlock.CanvasBlock;
import se.chalmers.group7.ui.LayoutManager;
import se.chalmers.group7.ui.common.block.LayoutBlock;
import se.chalmers.group7.ui.common.layer.LayoutLayer;
import se.chalmers.group7.ui.components.box.BoxBlock;
import se.chalmers.group7.ui.components.box.BoxProperties;
import se.chalmers.group7.ui.components.box.Direction;
import se.chalmers.group7.ui.input.Action;
import se.chalmers.group7.viewport.camera.Camera;
import se.chalmers.group7.viewport.workspace.Workspace;
import se.chalmers.group7.viewport.workspace.WorkspaceFactory;
import se.chalmers.group7.viewport.workspace.WorkspaceManager;

/** Creates and runs the application */
public class App {
  private final boolean debug;

  private final int width;
  private final int height;

  private final LayoutManager layoutManager = new LayoutManager();
  private LayoutBlock root;
  private LayoutLayer popupLayer;

  private final WorkspaceManager workspaceManager;

  /**
   * Initializes the program
   *
   * @param width The width of the program window
   * @param height The height of the program window
   * @param debug Is used to determine weather the program should include debug features or not
   */
  public App(int width, int height, boolean debug) {
    NativeFileDialogs.initialize();

    this.debug = debug;

    this.width = width;
    this.height = height;

    InitWindow(this.width, this.height, "OOPAQUE");
    SetExitKey(KEY_NULL);

    int workspaceWidth = 1920; // width - 40;//1920;F
    int workspaceHeight = 1080; // height-99;//

    Workspace workspace =
        WorkspaceFactory.create(workspaceWidth, workspaceHeight, new Camera(0, 0, 0.5f));

    workspaceManager = new WorkspaceManager(workspace);

    SetTargetFPS(60);

    initializeLayout();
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
              if (IsKeyPressed(KEY_TAB)) {
                layoutManager.setDebug(true);
              } else if (IsKeyReleased(KEY_TAB)) {
                layoutManager.setDebug(false);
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
    CanvasBlock canvas = new CanvasBlock(width - 59 - 210 - 10, height - 70 - 10, workspaceManager);
    canvas.addAction(new ACanvasInput(canvas));
    canvasBox.addChild(canvas);

    return mainPanel;
  }

  private BoxBlock buildTopbar() {
    BoxBlock topbar = new BoxBlock(new BoxProperties().setDirection(Direction.row), width, 70);

    popupLayer = buildHelpPopUp();

    topbar.addChild(new ActionPanel(workspaceManager, width, height));
    topbar.addChild(new ToolSettings(workspaceManager, width - 467, height));
    topbar.addChild(new HelpButton(layoutManager, popupLayer, 120, 70));

    return topbar;
  }

  private BoxBlock buildOptionPanel() {
    BoxBlock optionPanel =
        new BoxBlock(new BoxProperties().setDirection(Direction.column), 210, height);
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
      BeginDrawing();
      layoutManager.update();
      EndDrawing();
    }
    NativeFileDialogs.dispose();
    CloseWindow();
  }
}
