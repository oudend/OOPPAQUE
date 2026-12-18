package se.chalmers.group7.viewport.tools.stroke;

import static se.chalmers.group7.viewport.tools.stroke.CommonStrokeSettings.BLEND_MODE;

import com.raylib.Colors;
import java.util.List;
import se.chalmers.group7.viewport.camera.Camera;
import se.chalmers.group7.viewport.canvas.BlendingMode;
import se.chalmers.group7.viewport.layers.LayerManager;
import se.chalmers.group7.viewport.operations.OperationManager;
import se.chalmers.group7.viewport.tools.settings.BoundedFloatSetting;
import se.chalmers.group7.viewport.tools.settings.GenericSetting;
import se.chalmers.group7.viewport.tools.settings.ToolSettings;

public class LineTool extends StrokeTool {

  ToolSettings settings =
      new ToolSettings(
          List.of(
              new BoundedFloatSetting(CommonStrokeSettings.SIZE, 20f, 1f, 100f),
              new BoundedFloatSetting(CommonStrokeSettings.OPACITY, 1f, 0f, 1f),
              new GenericSetting<>(CommonStrokeSettings.COLOR, Colors.BLACK),
              new GenericSetting<>(CommonStrokeSettings.BLEND_MODE, BlendingMode.NORMAL)));

  public LineTool(OperationManager operationManager, LayerManager layerManager, Camera camera) {
    super(operationManager, layerManager, camera);
  }

  @Override
  protected StrokeParams getStrokeParams() {
    return new StrokeParams(
        settings.getSettingValue(CommonStrokeSettings.SIZE),
        settings.getSettingValue(CommonStrokeSettings.OPACITY),
        settings.getSettingValue(CommonStrokeSettings.COLOR),
        BlendingMode.REPLACE,
        settings.getSettingValue(BLEND_MODE));
  }

  /** redraws the whole line, don't update previousX and previousY. */
  @Override
  protected void drawStroke(float x, float y) {
    strokeCanvas.clear();
    drawLine(x, y);
  }

  @Override
  public ToolSettings getSettings() {
    return settings;
  }
}
