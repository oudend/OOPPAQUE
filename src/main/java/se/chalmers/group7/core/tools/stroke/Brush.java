package se.chalmers.group7.core.tools.stroke;

import com.raylib.Colors;
import java.util.List;
import java.util.Optional;
import se.chalmers.group7.core.canvas.BlendingMode;
import se.chalmers.group7.core.layers.LayerManager;
import se.chalmers.group7.core.operations.OperationManager;
import se.chalmers.group7.core.rendering.Camera;
import se.chalmers.group7.core.tools.settings.BoundedFloatSetting;
import se.chalmers.group7.core.tools.settings.GenericSetting;
import se.chalmers.group7.core.tools.settings.SettingKey;
import se.chalmers.group7.core.tools.settings.ToolSettings;

/**
 * tool for drawing to a layer.
 *
 * @see se.chalmers.group7.core.layers.Layer
 */
public class Brush extends StrokeTool {
  public static final SettingKey<BlendingMode> BLEND_MODE =
      new SettingKey<>("blend mode", BlendingMode.class);

  ToolSettings settings =
      new ToolSettings(
          List.of(
              new BoundedFloatSetting(CommonStrokeSettings.SIZE, 20f, 1f, 100f),
              new BoundedFloatSetting(CommonStrokeSettings.OPACITY, 1f, 0f, 1f),
              new GenericSetting<>(CommonStrokeSettings.COLOR, Colors.BLACK),
              new GenericSetting<>(BLEND_MODE, BlendingMode.NORMAL)));

  public Brush(OperationManager operationManager, LayerManager layerManager, Camera camera) {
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

  @Override
  public Optional<ToolSettings> getSettings() {
    return Optional.of(settings);
  }
}
