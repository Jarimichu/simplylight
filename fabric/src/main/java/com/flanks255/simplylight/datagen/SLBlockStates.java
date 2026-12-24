package com.flanks255.simplylight.datagen;

import com.flanks255.simplylight.SimplyLightFabric;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelLocationUtils;

/** Block states and models are hand-made files. Only the item definitions pointing at them are generated. */
public class SLBlockStates extends FabricModelProvider {
    public SLBlockStates(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generator) {
    }

    @Override
    public void generateItemModels(ItemModelGenerators generator) {
        SimplyLightFabric.ITEMS.forEach(item ->
                generator.itemModelOutput.accept(item, ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(item))));
    }
}
