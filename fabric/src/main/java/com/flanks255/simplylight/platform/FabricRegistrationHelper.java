package com.flanks255.simplylight.platform;

import com.flanks255.simplylight.SimplyLightCommon;
import com.flanks255.simplylight.SimplyLightFabric;
import com.flanks255.simplylight.platform.services.IRegistrationHelper;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;
import java.util.function.Supplier;

public class FabricRegistrationHelper implements IRegistrationHelper {

    @Override
    public <B extends Block> Supplier<B> registerBlock(String name, Function<BlockBehaviour.Properties, B> blockFactory) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, SimplyLightCommon.SLRes(name));
        B block = Registry.register(BuiltInRegistries.BLOCK, key, blockFactory.apply(BlockBehaviour.Properties.of().setId(key)));
        SimplyLightFabric.BLOCKS.add(block);
        return () -> block;
    }

    @Override
    public <I extends Item> Supplier<I> registerItem(String name, Function<Item.Properties, I> itemFactory) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, SimplyLightCommon.SLRes(name));
        I item = Registry.register(BuiltInRegistries.ITEM, key, itemFactory.apply(new Item.Properties().setId(key).useBlockDescriptionPrefix()));
        SimplyLightFabric.ITEMS.add(item);
        return () -> item;
    }
}
