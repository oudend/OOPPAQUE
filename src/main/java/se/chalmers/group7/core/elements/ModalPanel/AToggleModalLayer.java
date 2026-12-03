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
    this.active = false;
    System.out.println("add method");
    System.out.println(layout);
    System.out.println(modal);
  }

  @Override
  public void onMouseLeftDown() {
    System.err.println("isactive");
    System.err.println(active);
    if (!active && !this.layout.equals(null)) {
      this.layout.addLayer(modal);
      this.active = true;
    } else if (active && !this.layout.equals(null)) {
      this.layout.removeLayer(modal);
      this.active = false;
    }
    System.out.println("toggle");
  }
}
