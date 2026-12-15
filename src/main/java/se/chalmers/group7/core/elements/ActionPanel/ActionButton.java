package se.chalmers.group7.core.elements.ActionPanel;

import com.raylib.Raylib;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.ImageBlock.ImageBlock;

public class ActionButton extends BoxBlock {
    public ActionButton(BoxProperties properties, int width, int height, Raylib.Image image) {
        super(properties, width, height);
        this.addChild(new ImageBlock(image, properties, width, height));
    }
}