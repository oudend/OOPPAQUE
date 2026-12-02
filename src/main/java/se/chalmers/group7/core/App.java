package se.chalmers.group7.core;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import com.raylib.Raylib.Color;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.CanvasBlock.ACanvasInput;
import se.chalmers.group7.core.elements.CanvasBlock.AChangeColor;
import se.chalmers.group7.core.elements.CanvasBlock.CanvasBlock;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.elements.ModalPanel.AToggleModalLayer;
import se.chalmers.group7.core.elements.TextBlock.TextBlock;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlock;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlockProperties;
import se.chalmers.group7.core.elements.ToolButton.AChangeTool;
import se.chalmers.group7.core.input.Action;
import se.chalmers.group7.core.input.Input;
import se.chalmers.group7.core.input.InputManager;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.view.LayoutComposer;
import se.chalmers.group7.core.workspace.ToolID;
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

                // contains sidebar + canvasblock
                BoxBlock mainPanel = new BoxBlock(new BoxProperties().setDirection(Direction.row), width, height - 59);
                BoxBlock canvasBox = new BoxBlock(
                                new BoxProperties().setBorderSize(5).setBorderColor(GRAY).setMarginY(15).setMarginX(15),
                                width - 59,
                                height - 59);

                CanvasBlock canvas = new CanvasBlock(width - (59 + 40), height - 99, workspace);
                canvas.addAction(new ACanvasInput(canvas));
                canvasBox.addChild(canvas);

                BoxBlock toolBar = buildToolBar();

                BoxBlock colorPalette = buildColorPalette();

                BoxBlock modalPanel = buildModalLayer();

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
                LayoutLayer popupLayer = new LayoutLayer(modalPanel, -width / 4, height / 4, width, height);

                layoutComposer = new LayoutComposer();
                layoutComposer.addLayer(layer);
                layoutComposer.addLayer(popupLayer);
        }

        /**
         * helper method for building toolbar (only for readability)
         *
         * @return the toolbar (along w/ tools)
         */
        private BoxBlock buildModalLayer() {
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

                String[] commandsStrings = {
                                "B - Brush",
                                "E - Eraser"
                };

                for (String command : commandsStrings) {
                        TextBlock commandBlock = new TextBlock(command, 20, BLACK);
                        popupBlock.addChild(commandBlock);
                }

                return popupBlock;
        }

        /**
         * helper method for building toolbar (only for readability)
         *
         * @return the toolbar (along w/ tools)
         */
        private BoxBlock buildToolBar() {
                BoxBlock toolBar = new BoxBlock(
                                new BoxProperties()
                                                .setColor(LIGHTGRAY)
                                                .setBorderColor(BLACK)
                                                .setPaddingY(12)
                                                .setPaddingX(12),
                                width,
                                70);

                BoxBlock brushButton = new TextBoxBlock(
                                new TextBoxBlockProperties(
                                                new BoxProperties()
                                                                .setColor(RAYWHITE)
                                                                .setBorderColor(BLACK)
                                                                .setBorderSize(2)
                                                                .setPaddingY(10)
                                                                .setPaddingX(10))
                                                .setFontSize(25)
                                                .setTextColor(ORANGE),
                                120,
                                60,
                                "Brush");

                brushButton.addAction(new AChangeTool(workspace, ToolID.BRUSH));

                BoxBlock eraserButton = new TextBoxBlock(
                                new TextBoxBlockProperties(
                                                new BoxProperties()
                                                                .setColor(RAYWHITE)
                                                                .setBorderColor(BLACK)
                                                                .setBorderSize(2)
                                                                .setPaddingX(10)
                                                                .setPaddingY(10))
                                                .setFontSize(25)
                                                .setTextColor(PINK),
                                120,
                                60,
                                "Eraser");
                eraserButton.addAction(new AChangeTool(workspace, ToolID.ERASER));

                BoxBlock paintBucketButton = new TextBoxBlock(
                                new TextBoxBlockProperties(
                                                new BoxProperties()
                                                                .setColor(RAYWHITE)
                                                                .setBorderColor(BLACK)
                                                                .setBorderSize(2)
                                                                .setPaddingX(10)
                                                                .setPaddingY(10))
                                                .setFontSize(25)
                                                .setTextColor(BLACK),
                                120,
                                60,
                                "Bucket");
                paintBucketButton.addAction(new AChangeTool(workspace, ToolID.PAINT_BUCKET));

                BoxBlock panButton = new TextBoxBlock(
                                new TextBoxBlockProperties(
                                                new BoxProperties()
                                                                .setColor(RAYWHITE)
                                                                .setBorderColor(BLACK)
                                                                .setBorderSize(2)
                                                                .setPaddingX(10)
                                                                .setPaddingY(10))
                                                .setFontSize(25)
                                                .setTextColor(BLACK),
                                120,
                                60,
                                "Pan");
                panButton.addAction(new AChangeTool(workspace, ToolID.PAN));
                BoxBlock moveButton = new TextBoxBlock(
                                new TextBoxBlockProperties(
                                                new BoxProperties()
                                                                .setColor(RAYWHITE)
                                                                .setBorderColor(BLACK)
                                                                .setBorderSize(2)
                                                                .setPaddingX(10)
                                                                .setPaddingY(10))
                                                .setFontSize(25)
                                                .setTextColor(BLACK),
                                120,
                                60,
                                "Move");
                moveButton.addAction(new AChangeTool(workspace, ToolID.MOVE));
                BoxBlock helpButton = new TextBoxBlock(
                                new TextBoxBlockProperties(
                                                new BoxProperties()
                                                                .setColor(RAYWHITE)
                                                                .setBorderColor(BLACK)
                                                                .setBorderSize(2)
                                                                .setPaddingX(10)
                                                                .setPaddingY(10))
                                                .setFontSize(25)
                                                .setTextColor(BLACK),
                                120,
                                60,
                                "Help");
                moveButton.addAction(new AToggleModalLayer(null, null));

                toolBar.addChild(brushButton);
                toolBar.addChild(eraserButton);
                toolBar.addChild(paintBucketButton);
                toolBar.addChild(panButton);
                toolBar.addChild(moveButton);
                toolBar.addChild(helpButton);

                return toolBar;
        }

        /**
         * helper method for building a color-palette
         *
         * @return The color palette (along w/ color-swatches)
         */
        private BoxBlock buildColorPalette() {
                int colorPalettePadding = 12;
                BoxBlock colorPalette = new BoxBlock(
                                new BoxProperties()
                                                .setColor(LIGHTGRAY)
                                                .setBorderColor(BLACK)
                                                .setBorderSize(3)
                                                .setPaddingY(colorPalettePadding)
                                                .setDirection(Direction.column),
                                59,
                                height);

                Color[] colors = OopaqueColor.allColors();

                // trust the process
                int colorBlockSize = (height - 59 - 12) / colors.length;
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
                return colorPalette;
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
