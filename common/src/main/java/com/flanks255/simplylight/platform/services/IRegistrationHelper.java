package com.flanks255.simplylight.platform.services;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Minecraft needs to know a block's or item's id before it is constructed,
 * so implementations hand the factories properties that already carry it.
 */
public interface IRegistrationHelper {
    <B extends Block> Supplier<B> registerBlock(String name, Function<BlockBehaviour.Properties, B> blockFactory);
    <I extends Item> Supplier<I> registerItem(String name, Function<Item.Properties, I> itemFactory);
}
