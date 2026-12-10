package se.chalmers.group7.core.elements.ColorPicker.ColorWheel;

import static com.raylib.Raylib.*;

import com.raylib.Raylib;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Paths;
import org.bytedeco.javacpp.FloatPointer;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;

public class ColorWheel extends LayoutBlock {

  private int size;
  private final int triangleCount;
  private float innerSize;

  float currentAngle;

  Raylib.Shader shader;
  RenderTexture canvas;

  private int shaderMinSize;
  private int shaderMaxSize;

  private float saturation = 1.0f;
  private float value = 1.0f;

  public ColorWheel(int size, int triangleCount, float innerSize, float currentAngle) {
    this.size = size;
    this.triangleCount = triangleCount;
    this.innerSize = innerSize;

    setCurrentAngle(currentAngle);

    width = size;
    height = size;

    URL colorWheelFS = ColorWheel.class.getClassLoader().getResource("shaders/colorWheel.fs");
    URL colorWheelVS = ColorWheel.class.getClassLoader().getResource("shaders/base.vs");

    assert colorWheelVS != null;
    assert colorWheelFS != null;

    String fsPath;
    String vsPath;

    try {
      fsPath = Paths.get(colorWheelFS.toURI()).toAbsolutePath().toString();
      vsPath = Paths.get(colorWheelVS.toURI()).toAbsolutePath().toString();
    } catch (URISyntaxException e) {
      throw new RuntimeException(e);
    }

    shader = LoadShader(vsPath, fsPath);

    shaderMinSize = GetShaderLocation(shader, "minSize");
    shaderMaxSize = GetShaderLocation(shader, "maxSize");

    SetShaderValue(shader, shaderMaxSize, new FloatPointer(0.5f), SHADER_UNIFORM_FLOAT);

    setSize(size);
  }

  public float getSaturation() {
    return saturation;
  }

  public void setSaturation(float saturation) {
    this.saturation = Math.clamp(saturation, 0.0f, 1.0f);
  }

  public float getValue() {
    return value;
  }

  public void setValue(float value) {
    this.value = Math.clamp(value, 0.0f, 1.0f);
  }

  public Color getColor() {
    return ColorFromHSV(currentAngle, saturation, value);
  }

  public float getCurrentAngle() {
    return currentAngle;
  }

  public void setCurrentAngle(float currentAngle) {
    float fullRotation = (float) (Math.PI * 2);

    this.currentAngle = (currentAngle % fullRotation + fullRotation) % fullRotation;
  }

  public float getInnerSize() {
    return innerSize;
  }

  public void setInnerSize(float innerSize) {
    SetShaderValue(
        shader, shaderMinSize, new FloatPointer(innerSize * 0.5f / size), SHADER_UNIFORM_FLOAT);

    this.innerSize = innerSize;
  }

  public int getTriangleCount() {
    return triangleCount;
  }

  public int getSize() {
    return size;
  }

  public void setSize(int size) {
    canvas = LoadRenderTexture(size, size);
    SetShaderValue(
        shader, shaderMinSize, new FloatPointer(innerSize * 0.5f / size), SHADER_UNIFORM_FLOAT);

    this.size = size;
  }
}
