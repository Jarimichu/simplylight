package com.flanks255.simplylight.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class Generator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        var pack = fabricDataGenerator.createPack();

        pack.addProvider(SLLang::new);
        pack.addProvider(SLBlockTags::new);
        pack.addProvider(SLItemTags::new);
        pack.addProvider(SLBlockLoot::getProvider);
        pack.addProvider(SLRecipes::new);
        pack.addProvider(SLBlockStates::new);
    }
}
