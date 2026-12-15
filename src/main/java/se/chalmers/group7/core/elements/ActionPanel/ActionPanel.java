package se.chalmers.group7.core.elements.ActionPanel;

import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxProperties;
import se.chalmers.group7.core.elements.BoxBlock.Direction;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlock;
import se.chalmers.group7.core.elements.TextBoxBlock.TextBoxBlockProperties;
import se.chalmers.group7.core.elements.ToolButton.ToolButton;
import se.chalmers.group7.core.elements.UiValues;
import se.chalmers.group7.core.workspace.WorkspaceManager;


public class ActionPanel extends BoxBlock {
    private static final int BUTTON_WIDTH = 20;
    private static final int BUTTON_COUNT = 5;
    public static final int WIDTH = BUTTON_COUNT * BUTTON_WIDTH + 2 * UiValues.PADDING_SMALL;

    public ActionPanel(WorkspaceManager workspaceManager, int width, int height) {
        super(
                new BoxProperties()
                        .setColor(UiValues.BACKGROUND_COLOR)
                        .setDirection(Direction.row)
                        .setPaddingX(UiValues.PADDING_SMALL)
                        .setPaddingY(UiValues.PADDING_SMALL),
                WIDTH,
                height);
    }
}


