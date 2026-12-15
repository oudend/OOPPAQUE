package se.chalmers.group7.core.view;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import java.util.List;
import se.chalmers.group7.core.elements.BarSlider.BarSlider;
import se.chalmers.group7.core.elements.BarSlider.BarSliderRenderer;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlockRenderer;
import se.chalmers.group7.core.elements.CanvasBlock.CanvasBlock;
import se.chalmers.group7.core.elements.CanvasBlock.CanvasRenderer;
import se.chalmers.group7.core.elements.ColorPicker.ColorWheel.ColorWheel;
import se.chalmers.group7.core.elements.ColorPicker.ColorWheel.ColorWheelRenderer;
import se.chalmers.group7.core.elements.ImageBlock.ImageBlock;
import se.chalmers.group7.core.elements.ImageBlock.ImageBlockRenderer;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayerRenderer;
import se.chalmers.group7.core.elements.SrollBox.ScrollBox;
import se.chalmers.group7.core.elements.SrollBox.ScrollBoxRenderer;
import se.chalmers.group7.core.elements.TextBlock.TextBlock;
import se.chalmers.group7.core.elements.TextBlock.TextBlockRenderer;
import se.chalmers.group7.core.registries.rendering.DrawContext;
import se.chalmers.group7.core.registries.rendering.LayoutRenderRegistry;

/** Draws the UI. */
public class LayoutComposer {
  private final LayoutRenderRegistry renderer;

  public LayoutComposer() {
    renderer = new LayoutRenderRegistry("VIEW");
    registerDefaultRenderers();
  }

  /**
   * Draws the given layers in ascending order.
   *
   * @param layers The layers to draw.
   */
  public void draw(List<LayoutLayer> layers) {
    BeginDrawing();
    ClearBackground(BLANK);
    for (LayoutLayer l : layers) {
      l.poll(); // temporary spot for polling
      renderer.dispatch(l, new DrawContext(0, 0));
    }
    EndDrawing();
  }

  private void registerDefaultRenderers() {
    renderer.register(BoxBlock.class, new BoxBlockRenderer<>());
    renderer.register(CanvasBlock.class, new CanvasRenderer());
    renderer.register(LayoutLayer.class, new LayoutLayerRenderer());
    renderer.register(BarSlider.class, new BarSliderRenderer());
    renderer.register(TextBlock.class, new TextBlockRenderer());
    renderer.register(BarSlider.class, new BarSliderRenderer());
    renderer.register(ImageBlock.class, new ImageBlockRenderer());
    renderer.register(ColorWheel.class, new ColorWheelRenderer());
    renderer.register(ScrollBox.class, new ScrollBoxRenderer());
  }
}
