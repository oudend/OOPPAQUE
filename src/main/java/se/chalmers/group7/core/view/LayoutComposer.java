package se.chalmers.group7.core.view;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import java.util.List;
import java.util.Map;
import se.chalmers.group7.core.elements.BarSlider.BarSlider;
import se.chalmers.group7.core.elements.BarSlider.BarSliderRenderer;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlock;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlockDebugRenderer;
import se.chalmers.group7.core.elements.BoxBlock.BoxBlockRenderer;
import se.chalmers.group7.core.elements.CanvasBlock.CanvasBlock;
import se.chalmers.group7.core.elements.CanvasBlock.CanvasRenderer;
import se.chalmers.group7.core.elements.ColorPicker.ColorWheel.ColorWheel;
import se.chalmers.group7.core.elements.ColorPicker.ColorWheel.ColorWheelRenderer;
import se.chalmers.group7.core.elements.ImageBlock.ImageBlock;
import se.chalmers.group7.core.elements.ImageBlock.ImageBlockRenderer;
import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayer;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayerDebugRenderer;
import se.chalmers.group7.core.elements.LayoutLayer.LayoutLayerRenderer;
import se.chalmers.group7.core.elements.TextBlock.TextBlock;
import se.chalmers.group7.core.elements.TextBlock.TextBlockRenderer;
import se.chalmers.group7.core.layout.Bounds;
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
  public void draw(List<LayoutLayer> layers, Map<LayoutBlock, Bounds> storedBounds) {
    ClearBackground(BLANK);
    for (LayoutLayer l : layers) {
      renderer.dispatch(l, new DrawContext(storedBounds));
      l.poll(); // temporary spot for polling
    }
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
  }

  private void registerDebugRenderers() {
    renderer.register(BoxBlock.class, new BoxBlockDebugRenderer());
    renderer.register(LayoutLayer.class, new LayoutLayerDebugRenderer());
  }

  /**
   * Switches between using standard or debug renderers.
   *
   * @param debugEnable
   */
  public void setDebug(boolean debugEnable) {
    if (debugEnable) {
      registerDebugRenderers();
    } else {
      registerDefaultRenderers();
    }
  }
}
