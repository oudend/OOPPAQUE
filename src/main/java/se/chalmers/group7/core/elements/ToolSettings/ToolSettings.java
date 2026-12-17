package se.chalmers.group7.core.elements.ToolSettings;

import static com.raylib.Colors.BLACK;
import static com.raylib.Colors.LIGHTGRAY;

import java.util.ArrayList;
import se.chalmers.group7.core.elements.BarSlider.ASliderInput;
import se.chalmers.group7.core.elements.BarSlider.BarSlider;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.elements.Spacer.Spacer;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlock;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlockProperties;
import se.chalmers.group7.core.elements.UiValues;
import se.chalmers.group7.core.observer.Observer;
import se.chalmers.group7.core.tools.PaintBucket;
import se.chalmers.group7.core.tools.Tool;
import se.chalmers.group7.core.tools.settings.BoundedFloatSetting;
import se.chalmers.group7.core.tools.settings.SettingKey;
import se.chalmers.group7.core.tools.stroke.CommonStrokeSettings;
import se.chalmers.group7.core.tools.stroke.StrokeTool;
import se.chalmers.group7.core.workspace.WorkspaceManager;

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

  private BoxBlock sliderSetting(String label, SettingKey<Float> settingID) {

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
