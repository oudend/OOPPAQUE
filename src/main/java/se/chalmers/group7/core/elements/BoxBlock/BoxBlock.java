package se.chalmers.group7.core.elements.BoxBlock;

import static com.raylib.Raylib.*;

import java.util.ArrayList;
import java.util.List;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.ui.controller.Input;

public class BoxBlock extends LayoutBlock {
  List<LayoutBlock> children;
  BoxProperties properties;

  public BoxBlock(BoxProperties properties, int width, int height) {
    super();

    children = new ArrayList<>();
    this.properties = properties;
    this.width = width;
    this.height = height;
    this.actions = new ArrayList<>();
  }

  @Override
  public void evaluateInput(Input input) {}

  int getInputPos(Input input) {
    if (properties.getDirection() == Direction.row) {
      return input.xPos()
          - properties.getMarginX()
          - properties.getBorderSize()
          - properties.getPaddingX();
    } else {
      return input.yPos()
          - properties.getMarginY()
          - properties.getBorderSize()
          - properties.getPaddingY();
    }
  }

  List<List<Integer>> getChildPositions() {
    List<List<Integer>> positions = new ArrayList<>();

    int currentX = 0;
    int currentY = 0;

    for (LayoutBlock child : children) {
      positions.add(List.of(currentX, currentY));

      if (properties.getDirection() == Direction.row) {
        currentX += child.getWidth();
      } else {
        currentY += child.getHeight();
      }
    }

    return positions;
  }

  public void addChild(LayoutBlock child) {
    children.add(child);
  }

  public void removeChild(LayoutBlock child) {
    children.remove(child);
  }

  boolean isOutsideOuterBounds(int xPos, int yPos) {
    return xPos < properties.getMarginX()
        || yPos < properties.getMarginY()
        || xPos >= width - properties.getMarginX()
        || yPos >= height - properties.getMarginY();
  }

  boolean isInInnerBounds(int xPos, int yPos) {
    return xPos > properties.getMarginX() + properties.getBorderSize()
        && yPos > properties.getMarginY() + properties.getBorderSize()
        && xPos < width - (properties.getMarginX() + properties.getBorderSize())
        && yPos < height - (properties.getMarginY() + properties.getBorderSize());
  }

  int getChildCount() {
    return children.size();
  }

  Direction getDirection() {
    return properties.getDirection();
  }

  LayoutBlock getChildAtIndex(int index) {
    return children.get(index);
  }

  BoxProperties getProperties() {
    return properties;
  }

  List<LayoutBlock> getChildren() {
    return children;
  }
}
