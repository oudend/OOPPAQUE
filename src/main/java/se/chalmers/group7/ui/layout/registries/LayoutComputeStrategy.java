package se.chalmers.group7.ui.layout.registries;

import se.chalmers.group7.common.registries.Strategy;
import se.chalmers.group7.ui.layout.block.LayoutBlock;

@FunctionalInterface
public interface LayoutComputeStrategy<T extends LayoutBlock>
    extends Strategy<T, LayoutStrategyContext> {}
