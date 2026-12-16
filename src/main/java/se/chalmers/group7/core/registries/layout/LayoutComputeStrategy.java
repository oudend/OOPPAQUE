package se.chalmers.group7.core.registries.layout;

import se.chalmers.group7.core.elements.LayoutBlock.LayoutBlock;
import se.chalmers.group7.core.registries.Strategy;

@FunctionalInterface
public interface LayoutComputeStrategy<T extends LayoutBlock>
    extends Strategy<T, LayoutRegistryContext> {}
