package com.flanks255.simplylight.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class SLRecipes extends FabricRecipeProvider {
    public SLRecipes(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected @NotNull RecipeProvider createRecipeProvider(HolderLookup.@NotNull Provider registries, @NotNull RecipeOutput output) {
        return new CommonRecipes(registries, output, ConventionalItemTags.STONES, ConventionalItemTags.GLOWSTONE_DUSTS, ConventionalItemTags.REDSTONE_DUSTS);
    }

    @Override
    public @NotNull String getName() {
        return "Simply Light Recipes";
    }
}
