package se.chalmers.group7.core;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.CanvasBlock.ACanvasInput;
import se.chalmers.group7.core.elements.CanvasBlock.CanvasBlock;
import se.chalmers.group7.core.elements.ColorPalette.ColorPalette;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.elements.ModalPanel.AToggleModalLayer;
import se.chalmers.group7.core.elements.TextBlock.TextBlock;
import se.chalmers.group7.core.elements.ToolBar.ToolBar;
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
    private LayoutLayer popupLayer;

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

        layoutComposer = new LayoutComposer();

        BoxBlock rootBox = new BoxBlock(
                new BoxProperties().setColor(DARKGRAY).setDirection(Direction.column), width, height);

        // contains sidebar + canvasblock
        BoxBlock mainPanel = new BoxBlock(new BoxProperties().setDirection(Direction.row), width, height - 59);
        BoxBlock canvasBox = new BoxBlock(
                new BoxProperties().setBorderSize(5).setBorderColor(GRAY), width - 59, height - 70);

        CanvasBlock canvas = new CanvasBlock(width, height, workspace);
        canvas.addAction(new ACanvasInput(canvas));
        canvasBox.addChild(canvas);

        popupLayer = buildModalLayer();

        BoxBlock toolBar = buildToolBar();

        BoxBlock colorPalette = buildColorPalette();

        mainPanel.addChild(colorPalette);
        mainPanel.addChild(canvasBox);

        rootBox.addChild(toolBar);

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
        layoutComposer.addLayer(layer);
        // layoutComposer.addLayer(modalPanelLayer);
    }

    /**
     * helper method for building toolbar (only for readability)
     *
     * @return the toolbar (along w/ tools)
     */
    private LayoutLayer buildModalLayer() {
        BoxBlock popupBlock = new BoxBlock(
                new BoxProperties()
                        .setColor(DARKGRAY)
                        .setBorderSize(2)
                        .setBorderColor(WHITE)
                        .setDirection(Direction.column)
                        .setPaddingX(8)
                        .setPaddingY(4),
                width / 2,
                height / 2);

        String[] commandsStrings = { "B - Brush", "E - Eraser" };

        for (String command : commandsStrings) {
            TextBlock commandBlock = new TextBlock(command, 20, BLACK);
            popupBlock.addChild(commandBlock);
        }

        LayoutLayer popupLayer = new LayoutLayer(popupBlock, -width / 4, height / 4, width, height);
        return popupLayer;
    }

    /**
     * helper method for building toolbar (only for readability)
     *
     * @return the toolbar (along w/ tools)
     */
    private BoxBlock buildToolBar() {
        return new ToolBar(workspace, width, 70);
    }

    /**
     * helper method for building a color-palette
     *
     * @return The color palette (along w/ color-swatches)
     */
    private BoxBlock buildColorPalette() {
        int colorPalettePadding = 12;
        return new ColorPalette(workspace, width, height, colorPalettePadding);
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
