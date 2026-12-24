package com.flanks255.simplylight.test;

import com.flanks255.simplylight.SLBlocks;
import com.flanks255.simplylight.SimplyLightCommon;
import com.flanks255.simplylight.SimplyLightFabric;
import com.flanks255.simplylight.blocks.EdgeLight;
import com.flanks255.simplylight.blocks.LampBlock;
import com.flanks255.simplylight.blocks.LampPost;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.List;

public class SLGameTests {
    // Counts and ids are saved in worlds. If one of these changes, blocks already placed would disappear.
    private static final int BLOCKS = 160;
    private static final int RECIPES = 234;

    private static final BlockPos POS = new BlockPos(3, 2, 3);

    private static void check(GameTestHelper helper, boolean condition, String message) {
        helper.assertTrue(condition, Component.literal(message));
    }

    @GameTest
    public void everyBlockIsRegisteredAndDropsItself(GameTestHelper helper) {
        check(helper, SimplyLightFabric.BLOCKS.size() == BLOCKS, "expected " + BLOCKS + " blocks, got " + SimplyLightFabric.BLOCKS.size());
        for (Block block : SimplyLightFabric.BLOCKS) {
            var id = BuiltInRegistries.BLOCK.getKey(block);
            check(helper, block.asItem() != Items.AIR, id + " has no item");
            check(helper, block.asItem().getDescriptionId().equals(block.getDescriptionId()), id + " and its item have different names");
            var equippable = new ItemStack(block).get(DataComponents.EQUIPPABLE);
            check(helper, equippable != null && equippable.slot() == EquipmentSlot.HEAD, id + " can't be worn on the head");

            helper.setBlock(POS, block);
            BlockState state = helper.getBlockState(POS);
            List<ItemStack> drops = Block.getDrops(state, helper.getLevel(), helper.absolutePos(POS), null);
            check(helper, drops.size() == 1 && drops.getFirst().is(block.asItem()) && drops.getFirst().getCount() == 1, id + " drops " + drops);
        }
        helper.succeed();
    }

    @GameTest
    public void idsUsedInWorldsStillExist(GameTestHelper helper) {
        for (String id : List.of("edge_light", "edge_light_top", "edge_light_red", "edge_light_top_red", "lightbulb", "lightbulb_red",
                "rodlamp", "rodlamp_red", "wall_lamp", "wall_lamp_red", "illuminant_panel", "illuminant_panel_red", "illuminant_slab",
                "illuminant_slab_red", "illuminant_block", "illuminant_block_on", "illuminant_red_block", "illuminant_red_block_on",
                "lamp_post", "lamp_post_red"))
            check(helper, BuiltInRegistries.BLOCK.containsKey(SimplyLightCommon.SLRes(id)), "missing block " + id);
        helper.succeed();
    }

    @GameTest
    public void lightsGiveLight(GameTestHelper helper) {
        SLBlocks.EDGE_LIGHTS.forEach(reg -> check(helper, reg.get().defaultBlockState().getLightEmission() == 14, "edge light"));
        SLBlocks.EDGE_LIGHTS_TOP.forEach(reg -> check(helper, reg.get().defaultBlockState().getLightEmission() == 14, "top edge light"));
        SLBlocks.BULBS.forEach(reg -> check(helper, reg.get().defaultBlockState().getLightEmission() == 14, "bulb"));
        SLBlocks.RODS.forEach(reg -> check(helper, reg.get().defaultBlockState().getLightEmission() == 15, "rod"));
        SLBlocks.FIXTURES.forEach(reg -> check(helper, reg.get().defaultBlockState().getLightEmission() == 15, "fixture"));
        SLBlocks.PANELS.forEach(reg -> check(helper, reg.get().defaultBlockState().getLightEmission() == 15, "panel"));
        SLBlocks.SLABS.forEach(reg -> check(helper, reg.get().defaultBlockState().getLightEmission() == 15, "slab"));
        helper.succeed();
    }

    @GameTest
    public void edgeLightFollowsWalls(GameTestHelper helper) {
        helper.setBlock(POS.below(), Blocks.STONE);
        helper.setBlock(POS.north(), Blocks.STONE);
        helper.setBlock(POS.east(), Blocks.STONE);
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        helper.placeAt(player, new ItemStack(SLBlocks.EDGELAMP.getItem()), POS.below(), Direction.UP);

        helper.assertBlockPresent(SLBlocks.EDGELAMP.get(), POS);
        helper.assertBlockProperty(POS, EdgeLight.NORTH, true);
        helper.assertBlockProperty(POS, EdgeLight.EAST, true);
        helper.assertBlockProperty(POS, EdgeLight.SOUTH, false);
        helper.assertBlockProperty(POS, EdgeLight.WEST, false);

        // The shape is meant to stay when the wall goes.
        helper.setBlock(POS.north(), Blocks.AIR);
        helper.assertBlockProperty(POS, EdgeLight.NORTH, true);
        helper.succeed();
    }

    @GameTest
    public void edgeEditorOnlyWorksWithinReach(GameTestHelper helper) {
        helper.setBlock(POS, SLBlocks.EDGELAMP.get());
        BlockPos target = helper.absolutePos(POS);
        ServerPlayer player = helper.makeMockServerPlayerInLevel();

        player.setPos(target.getX() + 50, target.getY(), target.getZ());
        EdgeLight.handleEditorUpdate(player, target, (byte) 0b1111);
        helper.assertBlockProperty(POS, EdgeLight.NORTH, false);

        player.setPos(target.getX() + 1.5, target.getY(), target.getZ() + 0.5);
        EdgeLight.handleEditorUpdate(player, target, (byte) 0b0101);
        helper.assertBlockProperty(POS, EdgeLight.NORTH, true);
        helper.assertBlockProperty(POS, EdgeLight.EAST, false);
        helper.assertBlockProperty(POS, EdgeLight.SOUTH, true);
        helper.assertBlockProperty(POS, EdgeLight.WEST, false);
        player.discard();
        helper.succeed();
    }

    @GameTest
    public void bulbsAndFixturesPointAwayFromTheClickedFace(GameTestHelper helper) {
        helper.setBlock(POS, Blocks.STONE);
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        for (Item item : List.of(SLBlocks.LIGHTBULB.getItem(), SLBlocks.FIXTURE.getItem())) {
            for (Direction side : Direction.values()) {
                helper.setBlock(POS.relative(side), Blocks.AIR);
                helper.placeAt(player, new ItemStack(item), POS, side);
                helper.assertBlockProperty(POS.relative(side), BlockStateProperties.FACING, side);
            }
        }
        helper.succeed();
    }

    @GameTest
    public void redstoneSwitchesLamps(GameTestHelper helper) {
        BlockPos inverted = POS.east(2);
        helper.setBlock(POS, SLBlocks.ILLUMINANTBLOCK.get());
        helper.setBlock(inverted, SLBlocks.ILLUMINANTBLOCK_ON.get());
        helper.assertBlockProperty(POS, LampBlock.ON, false);
        helper.assertBlockProperty(inverted, LampBlock.ON, true);

        helper.setBlock(POS.east(), Blocks.REDSTONE_BLOCK);
        helper.assertBlockProperty(POS, LampBlock.ON, true);
        helper.assertBlockProperty(inverted, LampBlock.ON, false);

        helper.setBlock(POS.east(), Blocks.AIR);
        helper.assertBlockProperty(POS, LampBlock.ON, false);
        helper.assertBlockProperty(inverted, LampBlock.ON, true);
        helper.succeed();
    }

    @GameTest
    public void lampPostBreaksAsOne(GameTestHelper helper) {
        helper.setBlock(POS.below(), Blocks.STONE);
        var player = helper.makeMockPlayer(GameType.SURVIVAL);
        for (int broken = 0; broken < 3; broken++) {
            helper.placeAt(player, new ItemStack(SLBlocks.LAMP_POST.getItem()), POS.below(), Direction.UP);
            helper.assertBlockProperty(POS, LampPost.POSITION, LampPost.Position.BOTTOM);
            helper.assertBlockProperty(POS.above(), LampPost.POSITION, LampPost.Position.MIDDLE);
            helper.assertBlockProperty(POS.above(2), LampPost.POSITION, LampPost.Position.TOP);

            helper.getLevel().destroyBlock(helper.absolutePos(POS.above(broken)), true);
            for (int part = 0; part < 3; part++)
                helper.assertBlockPresent(Blocks.AIR, POS.above(part));
            helper.assertItemEntityCountIs(SLBlocks.LAMP_POST.getItem(), POS, 6, broken + 1);
        }
        helper.succeed();
    }

    @GameTest
    public void recipesLoadAndCraft(GameTestHelper helper) {
        var manager = helper.getLevel().getServer().getRecipeManager();
        long count = manager.getRecipes().stream().filter(r -> r.id().location().getNamespace().equals(SimplyLightCommon.MODID)).count();
        check(helper, count == RECIPES, "expected " + RECIPES + " recipes, got " + count);

        ItemStack stone = new ItemStack(Items.STONE), glow = new ItemStack(Items.GLOWSTONE), none = ItemStack.EMPTY;
        assertCrafts(helper, List.of(stone, none, stone, glow, glow, glow, stone, none, stone), SLBlocks.EDGELAMP.getItem(), 6);
        ItemStack edge = new ItemStack(SLBlocks.EDGELAMP.getItem()), dye = new ItemStack(Items.RED_DYE);
        assertCrafts(helper, List.of(edge, edge, edge, edge, dye, edge, edge, edge, edge), SLBlocks.EDGELAMP_RED.getItem(), 8);
        helper.succeed();
    }

    private static void assertCrafts(GameTestHelper helper, List<ItemStack> grid, Item expected, int count) {
        CraftingInput input = CraftingInput.of(3, 3, grid);
        var level = helper.getLevel();
        ItemStack result = level.getServer().getRecipeManager().getRecipeFor(RecipeType.CRAFTING, input, level)
                .map(recipe -> recipe.value().assemble(input, level.registryAccess())).orElse(ItemStack.EMPTY);
        check(helper, result.is(expected) && result.getCount() == count, "expected " + count + " " + expected + ", got " + result);
    }
}
