package com.flanks255.simplylight.test;

import com.flanks255.simplylight.SimplyLightCommon;
import com.flanks255.simplylight.SimplyLightFabric;
import com.flanks255.simplylight.blocks.EdgeLight;
import com.flanks255.simplylight.gui.EdgeEditorGUI;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;

/** Opens a real world, checks every model and the edge light editor, and takes screenshots into build/run/clientGameTest/screenshots. */
@SuppressWarnings("UnstableApiUsage")
public class SLClientTests implements FabricClientGameTest {
    @Override
    public void runTest(ClientGameTestContext context) {
        // The library gives a world 1200 game ticks to load. Ask for less, or a slow machine can run out of them.
        context.runOnClient(client -> {
            client.options.renderDistance().set(2);
            client.options.simulationDistance().set(5);
            client.options.menuBackgroundBlurriness().set(0);
        });
        try (TestSingleplayerContext world = context.worldBuilder().create()) {
            TestServerContext server = world.getServer();
            world.getClientWorld().waitForChunksRender();

            checkModelsAndNames(context);
            checkRecipesUnlocked(server);
            buildRoom(server);
            context.waitTicks(40);
            world.getClientWorld().waitForChunksRender();
            context.runOnClient(client -> client.options.hideGui = true);
            context.takeScreenshot("room");
            context.runOnClient(client -> client.options.hideGui = false);
            checkEdgeEditor(context, server);
        }
    }

    private static void checkModelsAndNames(ClientGameTestContext context) {
        List<String> problems = context.computeOnClient(client -> {
            List<String> found = new ArrayList<>();
            var models = client.getModelManager();
            var missingBlock = models.getBlockModelShaper().getModelManager().getMissingBlockStateModel();
            var missingItem = models.getItemModel(SimplyLightCommon.SLRes("this_does_not_exist"));
            for (Block block : SimplyLightFabric.BLOCKS) {
                for (BlockState state : block.getStateDefinition().getPossibleStates())
                    if (models.getBlockModelShaper().getBlockModel(state) == missingBlock)
                        found.add("no model for " + state);
                if (!I18n.exists(block.getDescriptionId()))
                    found.add("no name for " + block);
            }
            for (Item item : SimplyLightFabric.ITEMS)
                if (models.getItemModel(BuiltInRegistries.ITEM.getKey(item)) == missingItem)
                    found.add("no item model for " + item);
            return found;
        });
        if (!problems.isEmpty())
            throw new AssertionError(problems.size() + " problems: " + problems);
    }

    private static void checkRecipesUnlocked(TestServerContext server) {
        boolean unlocked = server.computeOnServer(s -> s.getPlayerList().getPlayers().getFirst().getRecipeBook()
                .contains(ResourceKey.create(Registries.RECIPE, SimplyLightCommon.SLRes("edge_light"))));
        if (!unlocked)
            throw new AssertionError("joining did not unlock the recipes");
    }

    private static void buildRoom(TestServerContext server) {
        for (String command : List.of(
                "time set midnight",
                "fill 0 -61 0 14 -55 12 deepslate_tiles hollow",
                "fill 1 -61 1 13 -61 11 dark_oak_planks",
                // edge lights around the floor and ceiling
                "fill 1 -60 1 13 -60 1 simplylight:edge_light[north=true]",
                "fill 1 -60 1 1 -60 11 simplylight:edge_light[west=true]",
                "fill 13 -60 1 13 -60 11 simplylight:edge_light[east=true]",
                "setblock 1 -60 1 simplylight:edge_light[north=true,west=true]",
                "setblock 13 -60 1 simplylight:edge_light[north=true,east=true]",
                "fill 1 -56 1 13 -56 1 simplylight:edge_light_top_light_blue[north=true]",
                "fill 1 -56 1 1 -56 11 simplylight:edge_light_top_light_blue[west=true]",
                "fill 13 -56 1 13 -56 11 simplylight:edge_light_top_light_blue[east=true]",
                "setblock 1 -56 1 simplylight:edge_light_top_light_blue[north=true,west=true]",
                "setblock 13 -56 1 simplylight:edge_light_top_light_blue[north=true,east=true]",
                "setblock 3 -58 1 simplylight:lightbulb[facing=south]",
                "setblock 4 -58 1 simplylight:lightbulb_orange[facing=south]",
                "setblock 6 -58 1 simplylight:wall_lamp[facing=south]",
                "setblock 7 -58 1 simplylight:wall_lamp_red[facing=south]",
                "fill 9 -60 2 9 -56 2 simplylight:rodlamp[axis=y]",
                "fill 10 -60 2 10 -56 2 simplylight:rodlamp_magenta[axis=y]",
                "setblock 12 -60 3 simplylight:lamp_post[position=bottom]",
                "setblock 12 -59 3 simplylight:lamp_post[position=middle]",
                "setblock 12 -58 3 simplylight:lamp_post[position=top]",
                "setblock 2 -60 3 simplylight:illuminant_slab[facing=up]",
                "setblock 2 -60 4 simplylight:illuminant_panel_lime[facing=up]",
                "setblock 6 -60 3 simplylight:illuminant_block_on",
                "gamemode creative @a",
                "tp @a 7.5 -60 10.8 180 2"))
            server.runCommand(command);
    }

    private static void checkEdgeEditor(ClientGameTestContext context, TestServerContext server) {
        BlockPos pos = new BlockPos(7, -60, 6);
        server.runCommand("setblock 7 -60 6 simplylight:edge_light[south=true]");
        context.getInput().holdKey(options -> options.keyShift);
        context.waitTicks(10);
        server.runCommand("tp @a 7.5 -60 8.5 180 39");
        context.waitTicks(10);
        context.getInput().pressKey(options -> options.keyUse);
        context.waitForScreen(EdgeEditorGUI.class);
        context.getInput().releaseKey(options -> options.keyShift);
        context.waitTicks(5);
        context.clickScreenButton("simplylight.gui.north");
        context.waitTicks(10);
        context.takeScreenshot("edge_editor");

        boolean changed = server.computeOnServer(s -> {
            BlockState state = s.overworld().getBlockState(pos);
            return state.getValue(EdgeLight.NORTH) && state.getValue(EdgeLight.SOUTH) && !state.getValue(EdgeLight.EAST);
        });
        if (!changed)
            throw new AssertionError("the editor's change did not reach the server");
        context.setScreen(() -> null);
    }
}
