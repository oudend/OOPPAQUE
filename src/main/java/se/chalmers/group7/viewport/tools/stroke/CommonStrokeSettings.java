package se.chalmers.group7.viewport.tools.stroke;

import com.raylib.Raylib;
import se.chalmers.group7.viewport.canvas.BlendingMode;
import se.chalmers.group7.viewport.tools.settings.SettingKey;

public class CommonStrokeSettings {
  public static final SettingKey<BlendingMode> BLEND_MODE =
      new SettingKey<>("blend mode", BlendingMode.class);
  public static final SettingKey<Float> SIZE = new SettingKey<>("size", Float.class);
  public static final SettingKey<Raylib.Color> COLOR =
      new SettingKey<>("color", Raylib.Color.class);
  public static final SettingKey<Float> OPACITY = new SettingKey<>("opacity", Float.class);
}
