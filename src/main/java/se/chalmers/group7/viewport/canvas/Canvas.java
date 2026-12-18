package se.chalmers.group7.viewport.canvas;

import com.raylib.Raylib;

public interface Canvas {
  int getWidth();

  int getHeight();

  void dispose();

  void clear();

  /**
   * @return a new identical but separate canvas instance.
   */
  Canvas clone();

  Raylib.Texture getTexture();

  void drawCircle(float x, float y, float radius, Raylib.Color color, BlendingMode blendingMode);

  void drawLine(
      float startX,
      float startY,
      float endX,
      float endY,
      float diameter,
      Raylib.Color color,
      BlendingMode blendingMode);

  void drawTexture(
      Raylib.Texture texture,
      float x,
      float y,
      float width,
      float height,
      BlendingMode blendingMode);

  byte[] readPixels();
}
