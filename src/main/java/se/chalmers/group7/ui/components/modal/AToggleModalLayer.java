package se.chalmers.group7.ui.components.modal;

import se.chalmers.group7.ui.input.MouseAction;
import se.chalmers.group7.ui.layout.LayoutManager;
import se.chalmers.group7.ui.layout.layer.LayoutLayer;

/** An action that toggles the visibility of a modal layer. */
public class AToggleModalLayer extends MouseAction {
  LayoutManager layout;
  LayoutLayer modal;
  Boolean active = false;

  /**
   * Constructs an action for toggling the given modal layer.
   *
   * @param layout The layout manager responsible for the layer.
   * @param modal The modal layer to toggle.
   */
  public AToggleModalLayer(LayoutManager layout, LayoutLayer modal) {
    this.layout = layout;
    this.modal = modal;
  }

  /**
   * {@inheritDoc}
   *
   * <p>Toggles the visibility of the associated modal layer.
   */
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
