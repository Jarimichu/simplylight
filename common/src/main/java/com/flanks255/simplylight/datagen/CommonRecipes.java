package com.flanks255.simplylight.datagen;

import com.flanks255.simplylight.SLBlockReg;
import com.flanks255.simplylight.SLBlocks;
import com.flanks255.simplylight.SimplyLightCommon;
import com.flanks255.simplylight.blocks.BaseBlockItem;
import com.flanks255.simplylight.blocks.LampBlock;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.ImpossibleTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CommonRecipes extends RecipeProvider {
    // Never fires, and NoAdvancements drops it anyway. The builders just refuse to save without one.
    private static final Criterion<ImpossibleTrigger.TriggerInstance> TRIGGER = CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance());

    private final TagKey<Item> stoneTag;
    private final TagKey<Item> glowstoneTag;
    private final TagKey<Item> redstoneTag;

    public CommonRecipes(HolderLookup.@NotNull Provider registries, @NotNull RecipeOutput output, @NotNull TagKey<Item> stoneTag, @NotNull TagKey<Item> glowstoneTag, @NotNull TagKey<Item> redstoneTag) {
        super(registries, new NoAdvancements(output));
        this.stoneTag = stoneTag;
        this.glowstoneTag = glowstoneTag;
        this.redstoneTag = redstoneTag;
    }

    @Override
    public void buildRecipes() {
        // Illuminant Block (Off)
        shapedRecipe(SLBlocks.ILLUMINANTBLOCK.getItem(), 4)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .define('a', stoneTag)
                .define('b', Items.GLOWSTONE)
                .define('c', redstoneTag)
                .save(output, recipeKey("illuminant_block"));

        // Illuminant Block (On)
        shapedRecipe(SLBlocks.ILLUMINANTBLOCK_ON.getItem(), 4)
                .pattern("aba")
                .pattern("bcb")
                .pattern("aba")
                .define('a', stoneTag)
                .define('b', Items.GLOWSTONE)
                .define('c', Items.REDSTONE_TORCH)
                .save(output, recipeKey("illuminant_block_on"));

        // Bulbs
        shapedRecipe(SLBlocks.LIGHTBULB.getItem(), 8)
                .pattern(" b ")
                .pattern("aaa")
                .define('a', stoneTag)
                .define('b', Items.GLOWSTONE)
                .save(output, recipeKey("bulb"));

        // Edge light
        shapedRecipe(SLBlocks.EDGELAMP.getItem(), 6)
                .pattern("b b")
                .pattern("aaa")
                .pattern("b b")
                .define('a', Items.GLOWSTONE)
                .define('b', stoneTag)
                .save(output, recipeKey("edge_light"));

        // Top Edge light from bottom
        shapelessRecipe(SLBlocks.EDGELAMP_TOP.getItem())
                .requires(SLBlocks.EDGELAMP.getItem())
                .save(output, recipeKey("edge_light_top"));

        // Bottom Edge light from top
        shapelessRecipe(SLBlocks.EDGELAMP.getItem())
                .requires(SLBlocks.EDGELAMP_TOP.getItem())
                .save(output, recipeKey("edge_light_bottom_from_top"));

        // Slabs
        shapedRecipe(SLBlocks.ILLUMINANT_SLAB.getItem(), 6)
                .pattern("bbb")
                .pattern("aaa")
                .define('a', stoneTag)
                .define('b', Items.GLOWSTONE)
                .save(output, recipeKey("illuminant_slab"));

        panelSlabRecipe(SLBlocks.ILLUMINANT_PANEL.getItem(), SLBlocks.ILLUMINANT_SLAB.getItem());
        panelSlabRecipe(SLBlocks.ILLUMINANT_PANEL_ORANGE.getItem(), SLBlocks.ILLUMINANT_SLAB_ORANGE.getItem());
        panelSlabRecipe(SLBlocks.ILLUMINANT_PANEL_MAGENTA.getItem(), SLBlocks.ILLUMINANT_SLAB_MAGENTA.getItem());
        panelSlabRecipe(SLBlocks.ILLUMINANT_PANEL_LIGHT_BLUE.getItem(), SLBlocks.ILLUMINANT_SLAB_LIGHT_BLUE.getItem());
        panelSlabRecipe(SLBlocks.ILLUMINANT_PANEL_YELLOW.getItem(), SLBlocks.ILLUMINANT_SLAB_YELLOW.getItem());
        panelSlabRecipe(SLBlocks.ILLUMINANT_PANEL_LIME.getItem(), SLBlocks.ILLUMINANT_SLAB_LIME.getItem());
        panelSlabRecipe(SLBlocks.ILLUMINANT_PANEL_PINK.getItem(), SLBlocks.ILLUMINANT_SLAB_PINK.getItem());
        panelSlabRecipe(SLBlocks.ILLUMINANT_PANEL_GRAY.getItem(), SLBlocks.ILLUMINANT_SLAB_GRAY.getItem());
        panelSlabRecipe(SLBlocks.ILLUMINANT_PANEL_LIGHT_GRAY.getItem(), SLBlocks.ILLUMINANT_SLAB_LIGHT_GRAY.getItem());
        panelSlabRecipe(SLBlocks.ILLUMINANT_PANEL_CYAN.getItem(), SLBlocks.ILLUMINANT_SLAB_CYAN.getItem());
        panelSlabRecipe(SLBlocks.ILLUMINANT_PANEL_PURPLE.getItem(), SLBlocks.ILLUMINANT_SLAB_PURPLE.getItem());
        panelSlabRecipe(SLBlocks.ILLUMINANT_PANEL_BLUE.getItem(), SLBlocks.ILLUMINANT_SLAB_BLUE.getItem());
        panelSlabRecipe(SLBlocks.ILLUMINANT_PANEL_BROWN.getItem(), SLBlocks.ILLUMINANT_SLAB_BROWN.getItem());
        panelSlabRecipe(SLBlocks.ILLUMINANT_PANEL_GREEN.getItem(), SLBlocks.ILLUMINANT_SLAB_GREEN.getItem());
        panelSlabRecipe(SLBlocks.ILLUMINANT_PANEL_BLACK.getItem(), SLBlocks.ILLUMINANT_SLAB_BLACK.getItem());
        panelSlabRecipe(SLBlocks.ILLUMINANT_PANEL_RED.getItem(), SLBlocks.ILLUMINANT_SLAB_RED.getItem());

        // Rod Lamp
        shapedRecipe(SLBlocks.RODLAMP.getItem(), 8)
                .pattern("bab")
                .pattern("bab")
                .pattern("bab")
                .define('a', stoneTag)
                .define('b', glowstoneTag)
                .save(output, recipeKey("rodlamp"));

        // Wall Lamp
        shapedRecipe(SLBlocks.FIXTURE.getItem(), 6)
                .pattern("aa")
                .pattern("ab")
                .pattern("ab")
                .define('a', stoneTag)
                .define('b', Items.GLOWSTONE)
                .save(output, recipeKey("walllamp"));

        //Lamp Post
        shapedRecipe(SLBlocks.LAMP_POST.getItem(), 2)
                .pattern(" L ")
                .pattern(" W ")
                .pattern("SSS")
                .define('L', SimplyLightCommon.ANY_ON_LAMP)
                .define('W', ItemTags.WALLS)
                .define('S', stoneTag)
                .save(output, recipeKey("lamp_post"));


        SLBlocks.LAMPBLOCKS_ON.forEach( lamp -> {
            dyeRecipe(lamp.getItem(), DyeItem.byColor(lamp.getBlock().color), SimplyLightCommon.ANY_ON_LAMP);
            toggleOn(lamp);
        });
        SLBlocks.LAMPBLOCKS_OFF.forEach( lamp -> {
            dyeRecipe(lamp.getItem(), DyeItem.byColor(lamp.getBlock().color), SimplyLightCommon.ANY_OFF_LAMP);
            toggleOff(lamp);
        });

        SLBlocks.SLABS.forEach( slab ->
                dyeRecipe(slab.getItem(), DyeItem.byColor(slab.getBlock().color), SimplyLightCommon.ANY_SLAB));

        SLBlocks.PANELS.forEach( panel ->
                dyeRecipe(panel.getItem(), DyeItem.byColor(panel.getBlock().color), SimplyLightCommon.ANY_PANEL));

        SLBlocks.RODS.forEach( rod ->
                dyeRecipe(rod.getItem(), DyeItem.byColor(rod.getBlock().color), SimplyLightCommon.ANY_ROD));

        SLBlocks.BULBS.forEach( bulb ->
                dyeRecipe(bulb.getItem(), DyeItem.byColor(bulb.getBlock().color), SimplyLightCommon.ANY_BULB));

        SLBlocks.FIXTURES.forEach(fixture ->
                dyeRecipe(fixture.getItem(), DyeItem.byColor(fixture.getBlock().color), SimplyLightCommon.ANY_FIXTURE));

        SLBlocks.POSTS.forEach(post ->
                dyeRecipe(post.getItem(), DyeItem.byColor(post.getBlock().color), SimplyLightCommon.ANY_POST));

        SLBlocks.EDGE_LIGHTS.forEach(edge ->
                dyeRecipe(edge.getItem(), DyeItem.byColor(edge.getBlock().color), SimplyLightCommon.ANY_EDGE_LIGHT));

        SLBlocks.EDGE_LIGHTS_TOP.forEach(edge ->
                dyeRecipe(edge.getItem(), DyeItem.byColor(edge.getBlock().color), SimplyLightCommon.ANY_EDGE_LIGHT_TOP));
    }

    private void toggleOn(SLBlockReg<LampBlock, BaseBlockItem> block) {
        Item item = null;
        for (SLBlockReg<LampBlock, BaseBlockItem> reg : SLBlocks.LAMPBLOCKS_OFF) {
            if (reg.getBlock().color == block.getBlock().color) {
                item = reg.getItem();
                break;
            }
        }
        if (item == null)
            return;

        shapelessRecipe(block.getItem())
                .requires(item)
                .save(output, recipeKey(block.getItem().getRegistryName().getPath()+"_toggle"));
    }
    private void toggleOff(SLBlockReg<LampBlock, BaseBlockItem> block) {
        Item item = null;
        for (SLBlockReg<LampBlock, BaseBlockItem> reg : SLBlocks.LAMPBLOCKS_ON) {
            if (reg.getBlock().color == block.getBlock().color) {
                item = reg.getItem();
                break;
            }
        }
        if (item == null)
            return;

        shapelessRecipe(block.getItem())
                .requires(item)
                .save(output, recipeKey(block.getItem().getRegistryName().getPath()+"_toggle"));
    }

    private void dyeRecipe(BaseBlockItem result, Item dyeItem, TagKey<Item> inputTag) {
        shapedRecipe(result, 8)
                .pattern("AAA")
                .pattern("ABA")
                .pattern("AAA")
                .define('B', dyeItem)
                .define('A', inputTag)
                .save(output, recipeKey(result.getRegistryName().getPath() + "_dyed"));
    }

    private void panelSlabRecipe(BaseBlockItem panel, BaseBlockItem slab) {
        shapedRecipe(panel, 6)
                .pattern("AAA")
                .define('A', slab)
                .save(output, recipeKey(panel.getRegistryName().getPath() + "_split"));

        shapelessRecipe(slab)
                .requires(panel)
                .requires(panel)
                .save(output, recipeKey(slab.getRegistryName().getPath() + "_combine"));
    }

    private ShapedRecipeBuilder shapedRecipe(ItemLike result, int count) {
        return shaped(RecipeCategory.MISC, result, count).unlockedBy("never", TRIGGER).showNotification(false);
    }

    private ShapelessRecipeBuilder shapelessRecipe(ItemLike result) {
        return shapeless(RecipeCategory.MISC, result).unlockedBy("never", TRIGGER);
    }

    private static ResourceKey<Recipe<?>> recipeKey(String name) {
        return ResourceKey.create(Registries.RECIPE, SimplyLightCommon.SLRes(name));
    }

    /** Saves the recipes without an unlock advancement each. */
    private record NoAdvancements(RecipeOutput inner) implements RecipeOutput {
        @Override
        public void accept(@NotNull ResourceKey<Recipe<?>> key, @NotNull Recipe<?> recipe, @Nullable AdvancementHolder advancement) {
            inner.accept(key, recipe, null);
        }

        @Override
        public Advancement.@NotNull Builder advancement() {
            return inner.advancement();
        }

        @Override
        public void includeRootAdvancement() {
        }
    }
}
