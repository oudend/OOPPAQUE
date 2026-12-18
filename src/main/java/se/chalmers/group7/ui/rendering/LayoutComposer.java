package se.chalmers.group7.ui.rendering;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

import java.util.List;
import java.util.function.Function;
import se.chalmers.group7.editor.colorpicker.colorwheel.ColorWheel;
import se.chalmers.group7.editor.colorpicker.colorwheel.ColorWheelRenderer;
import se.chalmers.group7.editor.viewport.CanvasBlock.CanvasBlock;
import se.chalmers.group7.editor.viewport.CanvasBlock.CanvasRenderer;
import se.chalmers.group7.ui.components.box.BoxBlock;
import se.chalmers.group7.ui.components.box.BoxBlockDebugRenderer;
import se.chalmers.group7.ui.components.box.BoxBlockRenderer;
import se.chalmers.group7.ui.components.image.ImageBlock;
import se.chalmers.group7.ui.components.image.ImageBlockRenderer;
import se.chalmers.group7.ui.components.slider.BarSlider;
import se.chalmers.group7.ui.components.slider.BarSliderRenderer;
import se.chalmers.group7.ui.components.text.TextBlock;
import se.chalmers.group7.ui.components.text.TextBlockRenderer;
import se.chalmers.group7.ui.layout.Bounds;
import se.chalmers.group7.ui.layout.block.LayoutBlock;
import se.chalmers.group7.ui.layout.layer.LayoutLayer;
import se.chalmers.group7.ui.layout.layer.LayoutLayerDebugRenderer;
import se.chalmers.group7.ui.layout.layer.LayoutLayerRenderer;
import se.chalmers.group7.ui.rendering.registries.DrawContext;
import se.chalmers.group7.ui.rendering.registries.LayoutRenderRegistry;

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
  public void draw(List<LayoutLayer> layers, Function<LayoutBlock, Bounds> getStoredBounds) {
    ClearBackground(BLANK);
    for (LayoutLayer l : layers) {
      renderer.dispatch(l, new DrawContext(getStoredBounds));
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
