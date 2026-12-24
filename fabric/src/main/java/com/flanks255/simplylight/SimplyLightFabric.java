package com.flanks255.simplylight;

import com.flanks255.simplylight.blocks.EdgeLight;
import com.flanks255.simplylight.network.OpenEdgeEditorPacket;
import com.flanks255.simplylight.network.UpdateEdgeLightPacket;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;

public class SimplyLightFabric implements ModInitializer {
    public static final List<Block> BLOCKS = new ArrayList<>();
    public static final List<Item> ITEMS = new ArrayList<>();

    public static final CreativeModeTab ITEM_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(SLBlocks.ILLUMINANTBLOCK_ON.getItem()))
            .title(Component.translatable("itemGroup.simplylight"))
            .displayItems(SimplyLightCommon.TAB_ITEMS)
            .build();

    @Override
    public void onInitialize() {
        SLBlocks.load();
        SimplyLightCommon.init();
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, SimplyLightCommon.SLRes("simplylight"), ITEM_GROUP);

        PayloadTypeRegistry.playS2C().register(OpenEdgeEditorPacket.TYPE, OpenEdgeEditorPacket.STREAM_CODEC);
        PayloadTypeRegistry.playC2S().register(UpdateEdgeLightPacket.TYPE, UpdateEdgeLightPacket.STREAM_CODEC);
        ServerPlayNetworking.registerGlobalReceiver(UpdateEdgeLightPacket.TYPE,  (packet, context) -> EdgeLight.handleEditorUpdate(context.player(), packet.pos(), packet.state()));

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> unlockRecipes(handler.getPlayer(), server));
    }

    /** The recipes have no unlock advancements, so everyone gets them all. Already known ones are skipped. */
    private static void unlockRecipes(ServerPlayer player, MinecraftServer server) {
        player.awardRecipes(server.getRecipeManager().getRecipes().stream()
                .filter(recipe -> recipe.id().location().getNamespace().equals(SimplyLightCommon.MODID))
                .toList());
    }
}
