package se.chalmers.group7.core.elements.ModalPanel;

import se.chalmers.group7.core.LayoutManager;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.input.MouseAction;

public class AToggleModalLayer extends MouseAction {
  LayoutManager layout;
  LayoutLayer modal;
  Boolean active;

  public AToggleModalLayer(LayoutManager layout, LayoutLayer modal) {
    this.layout = layout;
    this.modal = modal;
    this.active = false;
  }

  @Override
  public void onMouseLeftDown() {
    if (!active && !this.layout.equals(null)) {
      this.layout.addLayer(modal);
      this.active = true;
    } else if (active && !this.layout.equals(null)) {
      this.layout.removeLayer(modal);
      this.active = false;
    }
  }
}
