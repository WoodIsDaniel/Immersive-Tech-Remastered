package woodisdaniel.immersivetechremastered.datagen;

import blusunrize.immersiveengineering.api.EnumMetals;
import blusunrize.immersiveengineering.api.IETags;
import blusunrize.immersiveengineering.common.register.IEBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import woodisdaniel.immersivetechremastered.common.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, ModBlocks.REINFORCED_COKE_BRICK, 1)
                .requires(IEBlocks.StoneDecoration.COKEBRICK.get())
                .requires(IETags.getTagsFor(EnumMetals.STEEL).plate)
                .unlockedBy("has_coke_brick", has(IEBlocks.StoneDecoration.COKEBRICK.get()))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.REINFORCED_COKE_BRICK.get(), 1)
                .pattern("#")
                .pattern("#")
                .define('#', ModBlocks.REINFORCED_COKE_BRICK_SLAB)
                .unlockedBy("has_reinforced_coke_brick_slab", has(ModBlocks.REINFORCED_COKE_BRICK_SLAB))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("immersivetechremastered", "reinforced_coke_brick_from_reinforced_coke_brick_slab"));

//-----------------------------------------------

        slab(recipeOutput, RecipeCategory.BUILDING_BLOCKS, ModBlocks.REINFORCED_COKE_BRICK_SLAB.get(), ModBlocks.REINFORCED_COKE_BRICK.get());

        SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.REINFORCED_COKE_BRICK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.REINFORCED_COKE_BRICK_SLAB.get(), 2)
                .unlockedBy("has_reinforced_coke_brick", has(ModBlocks.REINFORCED_COKE_BRICK))
                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath("immersivetechremastered", "reinforced_coke_brick_slab_from_reinforced_coke_brick_stonecutting"));
    }
}