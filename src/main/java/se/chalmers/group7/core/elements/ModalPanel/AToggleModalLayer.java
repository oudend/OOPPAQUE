package se.chalmers.group7.core.elements.ModalPanel;

import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.input.MouseAction;
import se.chalmers.group7.core.view.LayoutComposer;

public class AToggleModalLayer extends MouseAction {
    LayoutComposer layout;
    LayoutLayer modal;
    Boolean active;

    public AToggleModalLayer(LayoutComposer layout, LayoutLayer modal) {
        this.layout = layout;
        this.modal = modal;
    }

    @Override
    public void onMouseLeftDown() {
        if (active) {
            layout.addLayer(modal);
        } else {
            layout.removeLayer(modal);
        }
        System.err.println("toggle");
    }
}
