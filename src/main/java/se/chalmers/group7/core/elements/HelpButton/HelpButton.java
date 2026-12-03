package se.chalmers.group7.core.elements.HelpButton;

import static com.raylib.Colors.*;

import se.chalmers.group7.core.LayoutManager;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.elements.ModalPanel.AToggleModalLayer;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlock;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlockProperties;
import se.chalmers.group7.core.view.LayoutComposer;

public class HelpButton extends BoxBlock {
  public HelpButton(LayoutManager layoutManager, LayoutLayer popUp, int width, int height) {
    super(
        new BoxProperties().setColor(BLACK).setBorderColor(BLACK).setPaddingY(5).setPaddingX(12),
        width,
        height);

    BoxBlock helpButton =
        new TextBoxBlock(
            new TextBoxBlockProperties(
                    new BoxProperties()
                        .setColor(RAYWHITE)
                        .setBorderColor(BLACK)
                        .setBorderSize(2)
                        .setPaddingX(10)
                        .setPaddingY(10))
                .setFontSize(25)
                .setTextColor(BLACK),
            120,
            height - 10,
            "Help");
    helpButton.addAction(new AToggleModalLayer(layoutManager, popUp));
    addChild(helpButton);
  }
}
