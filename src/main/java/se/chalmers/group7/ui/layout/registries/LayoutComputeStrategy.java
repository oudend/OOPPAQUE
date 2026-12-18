package se.chalmers.group7.ui.layout.registries;

import se.chalmers.group7.common.registries.Strategy;
import se.chalmers.group7.ui.common.block.LayoutBlock;

@FunctionalInterface
public interface LayoutComputeStrategy<T extends LayoutBlock>
    extends Strategy<T, LayoutStrategyContext> {}
