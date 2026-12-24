package com.flanks255.simplylight.datagen;

import com.flanks255.simplylight.SLBlocks;
import com.flanks255.simplylight.SimplyLightCommon;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class SLItemTags extends FabricTagProvider.ItemTagProvider {

    public SLItemTags(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        SLBlocks.LAMPBLOCKS_ON.forEach(lamp -> valueLookupBuilder(SimplyLightCommon.ANY_ON_LAMP).add(lamp.getItem()));
        SLBlocks.LAMPBLOCKS_OFF.forEach( lamp -> valueLookupBuilder(SimplyLightCommon.ANY_OFF_LAMP).add(lamp.getItem()));
        SLBlocks.SLABS.forEach( slab -> valueLookupBuilder(SimplyLightCommon.ANY_SLAB).add(slab.getItem()));
        SLBlocks.PANELS.forEach( panel -> valueLookupBuilder(SimplyLightCommon.ANY_PANEL).add(panel.getItem()));
        SLBlocks.RODS.forEach( rod -> valueLookupBuilder(SimplyLightCommon.ANY_ROD).add(rod.getItem()));
        SLBlocks.BULBS.forEach( bulb -> valueLookupBuilder(SimplyLightCommon.ANY_BULB).add(bulb.getItem()));
        SLBlocks.FIXTURES.forEach( fixture -> valueLookupBuilder(SimplyLightCommon.ANY_FIXTURE).add(fixture.getItem()));
        SLBlocks.POSTS.forEach( post -> valueLookupBuilder(SimplyLightCommon.ANY_POST).add(post.getItem()));
        SLBlocks.EDGE_LIGHTS.forEach( edge -> valueLookupBuilder(SimplyLightCommon.ANY_EDGE_LIGHT).add(edge.getItem()));
        SLBlocks.EDGE_LIGHTS_TOP.forEach( edge -> valueLookupBuilder(SimplyLightCommon.ANY_EDGE_LIGHT_TOP).add(edge.getItem()));
    }
}
