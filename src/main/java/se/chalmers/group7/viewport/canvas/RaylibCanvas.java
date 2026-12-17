package se.chalmers.group7.viewport.canvas;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;
import static se.chalmers.group7.viewport.canvas.utils.RaylibBlendModes.applyBlendMode;
import static se.chalmers.group7.viewport.operations.utils.TextureDiffUtil.writePixels;

import com.raylib.Raylib;
import org.bytedeco.javacpp.BytePointer;
import se.chalmers.group7.graphics.modes.BlendMode;
import se.chalmers.group7.graphics.modes.TextureMode;

/** canvas. */
public class RaylibCanvas implements Canvas {
  RenderTexture renderTexture;

  private final int width;
  private final int height;

  /**
   * @param width width of the canvas. (pixels per row)
   * @param height height of the canvas. (pixels per column)
   */
  public RaylibCanvas(int width, int height) {
    this.width = width;
    this.height = height;

    renderTexture = LoadRenderTexture(this.width, this.height);
  }

  public CanvasData getData() {
    return new CanvasData(width, height, readPixels());
  }

  public static RaylibCanvas fromData(CanvasData data) {
    Raylib.Image image = GenImageColor(data.width(), data.height(), BLANK);

    Raylib.Texture texture = LoadTextureFromImage(image);

    UnloadImage(image);

    writePixels(texture, data.textureBytes());

    RaylibCanvas canvas = RaylibCanvas.fromTexture(texture);

    UnloadTexture(texture);

    return canvas;
  }

  /**
   * creates a new canvas from provided texture.
   *
   * @param texture texture to create canvas from.
   * @return canvas
   */
  public static RaylibCanvas fromTexture(Texture texture) {
    RaylibCanvas canvas = new RaylibCanvas(texture.width(), texture.height());
    canvas.drawTexture(texture, 0, 0, texture.width(), texture.height(), BlendingMode.REPLACE);

    return canvas;
  }

  /**
   * creates a new canvas from provided image.
   *
   * @param image image to create canvas from.
   * @return canvas
   */
  public static RaylibCanvas fromImage(Image image) {
    ImageFlipVertical(image);
    Texture texture = LoadTextureFromImage(image);

    RaylibCanvas canvas = fromTexture(texture);
    UnloadTexture(texture);

    return canvas;
  }

  @Override
  public Texture getTexture() {
    return renderTexture.texture();
  }

  @Override
  public Canvas clone() {
    Canvas clone = new RaylibCanvas(this.width, this.height);
    clone.drawTexture(renderTexture.texture(), 0, 0, this.width, this.height, BlendingMode.REPLACE);
    return clone;
  }

  @Override
  public void dispose() {
    renderTexture.deallocate(); // maybe causing weird black screen bug?
  }

  @Override
  public void clear() {
    TextureMode.begin(renderTexture);
    ClearBackground(BLANK);
    TextureMode.end();
  }

  @Override
  public int getWidth() {
    return width;
  }

  @Override
  public int getHeight() {
    return height;
  }

  @Override
  public void drawCircle(float x, float y, float radius, Color color, BlendingMode blendingMode) {
    TextureMode.begin(renderTexture);
    applyBlendMode(blendingMode);
    DrawCircleV(new Vector2().x(x).y(y), radius, color);
    BlendMode.end();
    TextureMode.end();
  }

  @Override
  public void drawLine(
      float startX,
      float startY,
      float endX,
      float endY,
      float diameter,
      Color color,
      BlendingMode blendingMode) {
    TextureMode.begin(renderTexture);
    applyBlendMode(blendingMode);
    DrawLineEx(new Vector2().x(startX).y(startY), new Vector2().x(endX).y(endY), diameter, color);
    BlendMode.end();
    TextureMode.end();
  }

  @Override
  public void drawTexture(
      Texture texture, float x, float y, float width, float height, BlendingMode blendingMode) {
    TextureMode.begin(renderTexture);
    applyBlendMode(blendingMode);
    DrawTexturePro(
        texture,
        new Rectangle().x(0).y(0).width(texture.width()).height(-texture.height()),
        new Rectangle().x(x).y(y).width(width).height(height),
        new Vector2().x(0).y(0),
        0,
        WHITE);
    BlendMode.end();
    TextureMode.end();
  }

  @Override
  public byte[] readPixels() {
    Image img = LoadImageFromTexture(renderTexture.texture());
    if (img.data() == null || img.data().isNull()) {
      throw new IllegalStateException(
          "LoadImageFromTexture failed for texture id=" + renderTexture.texture().id());
    }
    byte[] pixels =
        new byte[renderTexture.texture().width() * renderTexture.texture().height() * 4];
    new BytePointer(img.data()).get(pixels);
    UnloadImage(img);
    return pixels;
  }
}
