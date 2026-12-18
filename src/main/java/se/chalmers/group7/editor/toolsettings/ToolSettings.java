package se.chalmers.group7.editor.toolsettings;

import static com.raylib.Colors.BLACK;
import static com.raylib.Colors.LIGHTGRAY;

import java.util.ArrayList;
import se.chalmers.group7.common.observer.Observer;
import se.chalmers.group7.editor.UiValues;
import se.chalmers.group7.ui.common.block.LayoutBlock;
import se.chalmers.group7.ui.components.Spacer;
import se.chalmers.group7.ui.components.box.BoxBlock;
import se.chalmers.group7.ui.components.box.BoxProperties;
import se.chalmers.group7.ui.components.box.Direction;
import se.chalmers.group7.ui.components.slider.ASliderInput;
import se.chalmers.group7.ui.components.slider.BarSlider;
import se.chalmers.group7.ui.components.text.TextBoxBlock;
import se.chalmers.group7.ui.components.text.TextBoxBlockProperties;
import se.chalmers.group7.viewport.tools.PaintBucket;
import se.chalmers.group7.viewport.tools.Tool;
import se.chalmers.group7.viewport.tools.settings.BoundedFloatSetting;
import se.chalmers.group7.viewport.tools.settings.SettingKey;
import se.chalmers.group7.viewport.tools.stroke.CommonStrokeSettings;
import se.chalmers.group7.viewport.tools.stroke.StrokeTool;
import se.chalmers.group7.viewport.workspace.WorkspaceManager;

/**
 * ToolSettings
 *
 * <p>Element with tool-properties (sliders w/ brush-size, opacity, etc), updates contents whenever
 * a tool is changed
 */
public class ToolSettings extends BoxBlock {

  private final WorkspaceManager manager;

  private final ArrayList<BoxBlock> childElems = new ArrayList<>();

  public ToolSettings(WorkspaceManager manager, int width, int height) {
    super(
        new BoxProperties()
            .setColor(LIGHTGRAY)
            .setBorderColor(BLACK)
            .setDirection(Direction.row)
            .setBorderSize(3)
            .setPaddingY(12)
            .setPaddingX(12),
        width,
        height);

    this.manager = manager;

    this.rebuild();
  }

  private void reset() {
    this.observer = new Observer();

    // observe the selected tool and rebuild the ui element whenever changed
    this.observer.subscribe(
        this.manager.getWorkspace()::getActiveToolId,
        _value -> {
          this.rebuild();
        });

    for (LayoutBlock b : this.childElems) {
      this.removeChild(b);
    }

    this.childElems.clear();
  }

  /** Builds the Toolbar conditionally based on whatever tool is currently selected */
  private void rebuild() {
    reset();

    Tool currentTool = manager.getWorkspace().getActiveTool();

    if (currentTool instanceof StrokeTool) {
      this.childElems.add(sliderSetting("Opacity", CommonStrokeSettings.OPACITY));
      this.childElems.add(new Spacer(UiValues.SPACING_MEDIUM, height));
      this.childElems.add(sliderSetting("Size", CommonStrokeSettings.SIZE));
    } else if (currentTool instanceof PaintBucket) {
      this.childElems.add(sliderSetting("Opacity", CommonStrokeSettings.OPACITY));
    }

    for (BoxBlock b : this.childElems) {
      this.addChild(b);
    }
  }

  /**
   * Creates a Slider-element w/ text label for provided "settingID" - eg.
   * `CommonStrokeSettings.OPACITY`
   *
   * @param label The text to display
   * @param settingID The settingID to update/observe
   * @return A slidersetting group
   */
  private BoxBlock sliderSetting(String label, SettingKey<Float> settingID) {

    // Element containing text-label and slider element
    TextBoxBlock sliderGroup =
        new TextBoxBlock(
            new TextBoxBlockProperties(
                new BoxProperties()
                    .setColor(LIGHTGRAY)
                    .setDirection(Direction.column)
                    .setPaddingY(1)),
            200,
            height,
            label);

    BoundedFloatSetting floatSetting =
        (BoundedFloatSetting)
            manager.getWorkspace().getActiveTool().getSettings().getSetting(settingID).get();

    float min = floatSetting.getMin();
    float max = floatSetting.getMax();
    float initialValue = floatSetting.getValue();

    BarSlider sliderElement = new BarSlider(200, height - 30, min, max, initialValue);

    sliderElement.addAction(new ASliderInput(sliderElement));
    sliderGroup.addChild(sliderElement);

    // update the value of the tool whenever the sliders value is changed
    observer.subscribe(
        sliderElement::getValue,
        value -> {
          this.manager
              .getWorkspace()
              .getActiveTool()
              .getSettings()
              .updateSettingIfExists(settingID, _ -> value);
        });

    // update the value of the slider whenever the tool changes.
    observer.subscribe(
        () -> {
          return this.manager
              .getWorkspace()
              .getActiveTool()
              .getSettings()
              .getSettingValue(settingID, 0f);
        },
        value -> {
          if (sliderElement.getActive()) return;
          sliderElement.setValue(value);
        });

    return sliderGroup;
  }
}
