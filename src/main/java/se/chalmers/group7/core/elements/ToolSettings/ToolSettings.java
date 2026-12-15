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
      this.childElems.add(opacityGroup());
      this.childElems.add(new Spacer(UiValues.SPACING_MEDIUM, height));
      this.childElems.add(sizeGroup());
    } else if (currentTool instanceof PaintBucket) {
      this.childElems.add(opacityGroup());
    }

    for (BoxBlock b : this.childElems) {
      this.addChild(b);
    }
  }

  private BoxBlock opacityGroup() {
    BoxBlock opacityGroup =
        new TextBoxBlock(
            new TextBoxBlockProperties(
                new BoxProperties()
                    .setColor(LIGHTGRAY)
                    .setDirection(Direction.column)
                    .setPaddingY(1)),
            200,
            height,
            "Opacity");
    BarSlider opacitySlider = new BarSlider(200, height - 30, 0f, 1f, 1f);
    opacitySlider.addAction(new ASliderInput(opacitySlider, true));
    opacityGroup.addChild(opacitySlider);

    observer.subscribe(
        opacitySlider::getValue,
        value -> {
          manager
              .getWorkspace()
              .getActiveTool()
              .getSettings()
              .updateSettingIfExists(CommonStrokeSettings.OPACITY, _old -> value);
        });
    return opacityGroup;
  }

  private BoxBlock sizeGroup() {
    TextBoxBlock sizeGroup =
        new TextBoxBlock(
            new TextBoxBlockProperties(
                new BoxProperties()
                    .setColor(LIGHTGRAY)
                    .setDirection(Direction.column)
                    .setPaddingY(1)),
            200,
            height,
            "Size");

    BoundedFloatSetting sizeSetting =
        (BoundedFloatSetting)
            manager
                .getWorkspace()
                .getActiveTool()
                .getSettings()
                .getSetting(CommonStrokeSettings.SIZE)
                .get();

    float min = sizeSetting.getMin();
    float max = sizeSetting.getMax();
    float initialValue = sizeSetting.getValue();

    BarSlider sizeSlider = new BarSlider(200, height - 30, min, max, initialValue);

    sizeSlider.addAction(new ASliderInput(sizeSlider, true));
    sizeGroup.addChild(sizeSlider);

    // update the value of the tool whenever the sliders value is changed
    observer.subscribe(
        sizeSlider::getValue,
        value -> {
          this.manager
              .getWorkspace()
              .getActiveTool()
              .getSettings()
              .updateSettingIfExists(CommonStrokeSettings.SIZE, _old -> value);
        });

    return sizeGroup;
  }
}
