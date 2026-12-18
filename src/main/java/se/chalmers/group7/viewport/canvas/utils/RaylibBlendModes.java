package se.chalmers.group7.viewport.canvas.utils;

import static com.raylib.Raylib.*;

import se.chalmers.group7.graphics.modes.BlendMode;
import se.chalmers.group7.viewport.canvas.BlendingMode;

public class RaylibBlendModes {
  public static void applyBlendMode(BlendingMode blendingMode) {
    switch (blendingMode) {
      case NORMAL:
        //        BeginBlendMode(BLEND_ALPHA);
        rlSetBlendFactorsSeparate(
            RL_SRC_ALPHA,
            RL_ONE_MINUS_SRC_ALPHA,
            RL_ONE,
            RL_ONE_MINUS_SRC_ALPHA,
            RL_FUNC_ADD,
            RL_FUNC_ADD);
        BlendMode.begin(BLEND_CUSTOM_SEPARATE);
        break;
      case REPLACE:
        // 1 * src + 0 * dst = exact copy of src (RGB and Alpha)
        rlSetBlendFactors(RL_ONE, RL_ZERO, RL_FUNC_ADD);
        BlendMode.begin(BLEND_CUSTOM);
        break;
      case LINEAR_SUBTRACTIVE_ERASE:
        rlSetBlendFactorsSeparate(
            RL_ZERO, RL_ONE, // RGB: keep destination RGB unchanged
            RL_ONE, RL_ONE, // Alpha: 1 * dstAlpha - 1 * srcAlpha
            RL_FUNC_ADD, RL_FUNC_REVERSE_SUBTRACT);
        BlendMode.begin(BLEND_CUSTOM_SEPARATE);
        break;
      case INVERT:
        rlSetBlendFactors(RL_ONE, RL_ONE, RL_FUNC_REVERSE_SUBTRACT);
        BeginBlendMode(BLEND_CUSTOM);
        break;
    }
  }
}
