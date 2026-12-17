
# how to get formatting hooks

```bash
git config core.hooksPath .githooks
```

```bash
mvn spotless:install-git-pre-push-hook
```

# how to get format on save

IntelliJ IDEA: Install the Google Java Format plugin and configure it to format on save.

VS Code: The Spotless extension supports formatting on save using the Maven project's actual Spotless configuration. Spotless for Gradle and Maven.

src/
├── main/
│   ├── java/se/chalmers/group7/
│   │   ├── Main.java
│   │   │
│   │   ├── app/
│   │   │   └── App.java
│   │   │
│   │   ├── editor/
│   │   │   ├── viewport/
│   │   │   │   ├── CanvasBlock.java
│   │   │   │   ├── CanvasRenderer.java
│   │   │   │   └── ACanvasInput.java
│   │   │   │
│   │   │   ├── toolbar/
│   │   │   │   ├── ToolBar.java
│   │   │   │   ├── ToolButton.java
│   │   │   │   └── AChangeTool.java
│   │   │   │
│   │   │   ├── toolsettings/
│   │   │   │   └── ToolSettings.java
│   │   │   │
│   │   │   ├── colorpicker/
│   │   │   │   ├── ColorPicker.java
│   │   │   │   ├── ColorPalette.java
│   │   │   │   ├── ColorSliders.java
│   │   │   │   ├── AChangeColor.java
│   │   │   │   └── OopaqueColor.java
│   │   │   │
│   │   │   ├── layerpanel/
│   │   │   │   ├── LayerBar.java
│   │   │   │   ├── LayerControls.java
│   │   │   │   ├── LayerControlsUtils.java
│   │   │   │   ├── LayerEntry.java
│   │   │   │   ├── LayerSettings.java
│   │   │   │   ├── LayerSettingsObserver.java
│   │   │   │   ├── AAddLayer.java
│   │   │   │   ├── ARemoveLayer.java
│   │   │   │   ├── ASelectLayer.java
│   │   │   │   └── ASwapLayers.java
│   │   │   │
│   │   │   ├── actionpanel/
│   │   │   │   └── ActionPanel.java
│   │   │   │
│   │   │   ├── help/
│   │   │   │   ├── HelpButton.java
│   │   │   │   └── HelpPopup.java
│   │   │   │
│   │   │   ├── files/
│   │   │   │   ├── WorkspaceFile.java
│   │   │   │   └── NativeFileDialogs.java
│   │   │   │
│   │   │   └── style/
│   │   │       └── UiValues.java
│   │   │
│   │   ├── ui/
│   │   │   ├── layout/ x
│   │   │   │   ├── LayoutManager.java x
│   │   │   │   ├── LayoutComputer.java x
│   │   │   │   ├── Bounds.java x
│   │   │   │   ├── LayoutComputeStrategy.java x
│   │   │   │   ├── LayoutComputerRegistry.java x
│   │   │   │   ├── LayoutContext.java x
│   │   │   │   ├── LayoutStrategyContext.java x
│   │   │   │   │
│   │   │   │   ├── block/ x
│   │   │   │   │   ├── LayoutBlock.java
│   │   │   │   │   ├── LayoutBlockComputer.java
│   │   │   │   │   ├── LayoutBlockInput.java
│   │   │   │   │   ├── LayoutBlockDebugInput.java
│   │   │   │   │   └── ObserverStrategy.java
│   │   │   │   │
│   │   │   │   └── layer/ x
│   │   │   │       ├── LayoutLayer.java
│   │   │   │       ├── LayoutLayerComputer.java
│   │   │   │       ├── LayoutLayerInput.java
│   │   │   │       ├── LayoutLayerRenderer.java
│   │   │   │       ├── LayoutLayerDebugRenderer.java
│   │   │   │       └── LayerPropagationStrategy.java
│   │   │   │
│   │   │   ├── components/
│   │   │   │   ├── Spacer.java
│   │   │   │   │
│   │   │   │   ├── box/
│   │   │   │   │   ├── BoxBlock.java
│   │   │   │   │   ├── BoxBlockComputer.java
│   │   │   │   │   ├── BoxBlockRenderer.java
│   │   │   │   │   ├── BoxBlockInput.java
│   │   │   │   │   ├── BoxBlockDebugRenderer.java
│   │   │   │   │   ├── BoxProperties.java
│   │   │   │   │   ├── Direction.java
│   │   │   │   │   ├── Align.java
│   │   │   │   │   ├── Fill.java
│   │   │   │   │   └── PropagationStrategy.java
│   │   │   │   │
│   │   │   │   ├── button/
│   │   │   │   │   ├── ActionButton.java
│   │   │   │   │   ├── AActionButton.java
│   │   │   │   │   └── AOnButtonInteraction.java
│   │   │   │   │
│   │   │   │   ├── colorwheel/
│   │   │   │   │   ├── ColorWheel.java
│   │   │   │   │   ├── ColorWheelInput.java
│   │   │   │   │   └── ColorWheelRenderer.java
│   │   │   │   │
│   │   │   │   ├── image/
│   │   │   │   │   ├── ImageBlock.java
│   │   │   │   │   └── ImageBlockRenderer.java
│   │   │   │   │
│   │   │   │   ├── text/
│   │   │   │   │   ├── TextBlock.java
│   │   │   │   │   ├── TextBlockRenderer.java
│   │   │   │   │   ├── TextBoxBlock.java
│   │   │   │   │   └── TextBoxBlockProperties.java
│   │   │   │   │
│   │   │   │   ├── slider/
│   │   │   │   │   ├── BarSlider.java
│   │   │   │   │   ├── BarSliderRenderer.java
│   │   │   │   │   └── ASliderInput.java
│   │   │   │   │
│   │   │   │   └── scrollbox/
│   │   │   │       ├── ScrollBox.java
│   │   │   │       └── ScrollBoxComputer.java
│   │   │   │
│   │   │   ├── input/
│   │   │   │   ├── Action.java
│   │   │   │   ├── MouseAction.java
│   │   │   │   ├── InputManager.java
│   │   │   │   ├── InputHandlingRegistry.java
│   │   │   │   ├── InputHandlingStrategy.java
│   │   │   │   ├── InputContext.java
│   │   │   │   ├── InputStrategyContext.java
│   │   │   │   └── AToggleModalLayer.java
│   │   │   │
│   │   │   └── rendering/
│   │   │       ├── LayoutComposer.java
│   │   │       ├── LayoutRenderRegistry.java
│   │   │       ├── RenderStrategy.java
│   │   │       ├── RenderContext.java
│   │   │       └── DrawContext.java
│   │   │
│   │   ├── workspace/
│   │   │   ├── Workspace.java
│   │   │   ├── WorkspaceManager.java
│   │   │   ├── WorkspaceListener.java
│   │   │   ├── WorkspaceFactory.java
│   │   │   ├── WorkspaceToolFactory.java
│   │   │   ├── WorkspaceRenderer.java
│   │   │   ├── WorkspaceData.java
│   │   │   │
│   │   │   ├── camera/
│   │   │   │   ├── Camera.java
│   │   │   │   └── CameraData.java
│   │   │   │
│   │   │   ├── canvas/
│   │   │   │   ├── Canvas.java
│   │   │   │   ├── RaylibCanvas.java
│   │   │   │   ├── CanvasData.java
│   │   │   │   ├── BlendingMode.java
│   │   │   │   └── RaylibBlendModes.java
│   │   │   │
│   │   │   ├── layers/
│   │   │   │   ├── Layer.java
│   │   │   │   ├── PixelLayer.java
│   │   │   │   ├── LayerManager.java
│   │   │   │   ├── LayerData.java
│   │   │   │   ├── LayerSettings.java
│   │   │   │   ├── LayerTransform.java
│   │   │   │   └── LayerUtils.java
│   │   │   │
│   │   │   ├── operations/
│   │   │   │   ├── Operation.java
│   │   │   │   ├── OperationManager.java
│   │   │   │   ├── OperationNode.java
│   │   │   │   ├── OperationException.java
│   │   │   │   ├── CompositeOperation.java
│   │   │   │   ├── CanvasDrawOperation.java
│   │   │   │   ├── LayerTransformOperation.java
│   │   │   │   ├── CameraTransformOperation.java
│   │   │   │   ├── CreateLayerOperation.java
│   │   │   │   ├── TextureDiffUtil.java
│   │   │   │   └── ByteCompression.java
│   │   │   │
│   │   │   ├── tools/
│   │   │   │   ├── Tool.java
│   │   │   │   ├── ToolID.java
│   │   │   │   ├── ToolManager.java
│   │   │   │   ├── ToolOverlaySource.java
│   │   │   │   ├── PaintBucket.java
│   │   │   │   ├── PanningTool.java
│   │   │   │   │
│   │   │   │   ├── move/
│   │   │   │   │   ├── MoveTool.java
│   │   │   │   │   ├── MovingHelper.java
│   │   │   │   │   ├── MovingUtils.java
│   │   │   │   │   ├── ResizingHelper.java
│   │   │   │   │   ├── ResizingUtils.java
│   │   │   │   │   └── RotationHelper.java
│   │   │   │   │
│   │   │   │   ├── stroke/
│   │   │   │   │   ├── Brush.java
│   │   │   │   │   ├── Eraser.java
│   │   │   │   │   ├── LineTool.java
│   │   │   │   │   ├── StrokeTool.java
│   │   │   │   │   ├── StrokePreviewOverlay.java
│   │   │   │   │   ├── CommonStrokeSettings.java
│   │   │   │   │   └── StrokeParams.java
│   │   │   │   │
│   │   │   │   └── settings/
│   │   │   │       ├── BoundedFloatSetting.java
│   │   │   │       ├── GenericSetting.java
│   │   │   │       ├── Setting.java
│   │   │   │       ├── SettingKey.java
│   │   │   │       ├── SettingView.java
│   │   │   │       └── ToolSettings.java
│   │   │   │
│   │   │   ├── alignment/
│   │   │   │   ├── AlignmentLine.java
│   │   │   │   ├── AlignmentLineType.java
│   │   │   │   ├── AlignmentUtils.java
│   │   │   │   └── AlignmentGuideRenderer.java
│   │   │   │
│   │   │   ├── rendering/
│   │   │   │   ├── LayerRenderer.java
│   │   │   │   ├── LayerEntry.java
│   │   │   │   ├── LayerPreview.java
│   │   │   │   ├── SquarePatternRenderer.java
│   │   │   │   │
│   │   │   │   └── overlays/
│   │   │   │       ├── ScreenOverlay.java
│   │   │   │       ├── CompositeScreenOverlay.java
│   │   │   │       ├── ActiveLayerOverlay.java
│   │   │   │       └── LayerGuideRenderer.java
│   │   │   │
│   │   │   └── persistence/
│   │   │       └── WorkspaceSerializer.java
│   │   │
│   │   ├── graphics/
│   │   │   ├── RaylibUtils.java
│   │   │   │
│   │   │   └── modes/
│   │   │       ├── ModeStack.java
│   │   │       ├── Mode2D.java
│   │   │       ├── Mode2DManager.java
│   │   │       ├── Mode3D.java
│   │   │       ├── Mode3DManager.java
│   │   │       ├── BlendMode.java
│   │   │       ├── BlendModeManager.java
│   │   │       ├── ScissorMode.java
│   │   │       ├── ScissorModeManager.java
│   │   │       ├── ShaderMode.java
│   │   │       ├── ShaderModeManager.java
│   │   │       ├── TextureMode.java
│   │   │       └── TextureModeManager.java
│   │   │
│   │   └── common/
│   │       ├── registry/
│   │       │   ├── Strategy.java
│   │       │   ├── StrategyRegistry.java
│   │       │   ├── RecursiveRegistry.java
│   │       │   ├── RegistryContext.java
│   │       │   ├── TypedDispatcher.java
│   │       │   ├── ContextlessRecursiveRegistry.java
│   │       │   ├── ContextlessRegistryContext.java
│   │       │   └── NoOpStrategy.java
│   │       │
│   │       ├── observer/
│   │       │   └── Observer.java
│   │       │
│   │       └── input/
│   │           ├── Input.java
│   │           ├── InputType.java
│   │           └── Button.java
│   │
│   └── resources/
│       ├── brush.png
│       ├── bucket.png
│       ├── eraser.png
│       ├── line.png
│       ├── move.png
│       ├── panning.png
│       ├── undo.png
│       ├── redo.png
│       ├── load-workspace.png
│       ├── load-image.png
│       ├── save.png
│       ├── export-image.png
│       │
│       ├── layerControls/
│       │   ├── addLayer.png
│       │   ├── arrow-up.png
│       │   └── removeLayer.png
│       │
│       └── shaders/
│           ├── base.vs
│           └── colorWheel.fs
│
└── test/
└── java/se/chalmers/group7/
├── graphics/
│   └── modes/
│       ├── ConcreteModeTest.java
│       └── ModeStackTest.java
│
├── workspace/
│   └── operations/
│       ├── CompositeOperationTest.java
│       ├── OperationManagerTest.java
│       └── OperationTest.java
│
└── common/
├── observer/
│   └── ObserverTest.java
│
└── registry/
├── ContextlessRecursiveRegistryTest.java
├── RecursiveRegistryTest.java
└── StrategyRegistryTest.java