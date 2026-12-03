package se.chalmers.group7.core.elements.LayoutLayer;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;

public class LayoutLayer extends LayoutBlock {
  final int xPos;
  final int yPos;

  RenderTexture canvas;
  LayoutBlock root;

  public LayoutLayer(LayoutBlock root, int xPos, int yPos, int width, int height) {
    this.width = width;
    this.height = height;
    this.xPos = xPos;
    this.yPos = yPos;

    this.canvas = LoadRenderTexture(width, height);
    this.root = root;

    //    actions = new ArrayList<>();
  }

  RenderTexture getCanvas() {
    return canvas;
  }

  LayoutBlock getRoot() {
    return root;
  }

  public int getXpos() {
    return xPos;
  }

  public int getYpos() {
    return yPos;
  }
}
