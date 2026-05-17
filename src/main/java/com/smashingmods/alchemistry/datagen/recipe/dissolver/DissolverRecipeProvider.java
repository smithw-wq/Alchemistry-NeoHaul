package com.smashingmods.alchemistry.datagen.recipe.dissolver;

import com.smashingmods.alchemistry.Alchemistry;
import com.smashingmods.alchemistry.common.recipe.dissolver.ProbabilityGroup;
import com.smashingmods.alchemistry.common.recipe.dissolver.ProbabilitySet;
import com.smashingmods.alchemistry.datagen.recipe.combiner.CombinerRecipeBuilder;
import com.smashingmods.alchemylib.api.item.IngredientStack;
import com.smashingmods.alchemylib.datagen.DatagenHelpers;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.ICondition;

import java.util.ArrayList;
import java.util.List;

public class DissolverRecipeProvider {

    private final RecipeOutput recipeOutput;

    public DissolverRecipeProvider(RecipeOutput pRecipeOutput) {
        this.recipeOutput = pRecipeOutput;
    }

    public static void register(RecipeOutput pRecipeOutput) {
        DissolverRecipeProvider provider = new DissolverRecipeProvider(pRecipeOutput);
        provider.register();
    }

    private void register() {
        ChemlibRecipes.register(this);
        MinecraftRecipes.register(this);
        ThermalRecipes.register(this);
    }

    public void dissolver(ItemLike pItemLike, ProbabilitySet pSet) {
        dissolver(pItemLike, pSet, false);
    }

    public void dissolver(ItemLike pItemLike, ProbabilitySet pSet, boolean pReversible) {
        ResourceLocation itemId = pItemLike.asItem().builtInRegistryHolder().unwrapKey().get().location();
        dissolver(new IngredientStack(pItemLike), pSet, itemId);

        if (pReversible) {
            ItemStack output = new ItemStack(pItemLike);
            List<ItemStack> items = new ArrayList<>();

            pSet.getProbabilityGroups().stream().map(ProbabilityGroup::getOutput).forEach(items::addAll);

            if (items.size() <= 4) {
                items = items.stream().filter(itemStack -> !itemStack.isEmpty()).toList();

                List<IngredientStack> ingredientStackList = new ArrayList<>();
                for (ItemStack itemStack : items) {
                    ingredientStackList.add(new IngredientStack(itemStack));
                }

                ResourceLocation recipeId = DatagenHelpers.getLocation(output, "combiner", Alchemistry.MODID);
                CombinerRecipeBuilder.createRecipe(output, ingredientStackList, output.getItem().builtInRegistryHolder().unwrapKey().get().location())
                        .group(String.format("%s:combiner", Alchemistry.MODID))
                        .unlockedBy("has_the_recipe", RecipeUnlockedTrigger.unlocked(recipeId))
                        .save(recipeOutput, recipeId);
            }
        }
    }

    public void dissolver(String pItemTag, ProbabilitySet pSet) {
        ResourceLocation itemId = ResourceLocation.parse(pItemTag);
        TagKey<Item> tagKey = TagKey.create(Registries.ITEM, itemId);
        dissolver(new IngredientStack(Ingredient.of(tagKey)), pSet, itemId);
    }

    public void dissolver(String pItemTag, ProbabilitySet pSet, ICondition pCondition) {
        ResourceLocation itemId = ResourceLocation.parse(pItemTag);
        TagKey<Item> tagKey = TagKey.create(Registries.ITEM, itemId);
        dissolver(new IngredientStack(Ingredient.of(tagKey)), pSet, itemId, pCondition);
    }

    public void dissolver(IngredientStack pIngredient, ProbabilitySet pSet, ResourceLocation pRecipeId, ICondition pCondition) {
        ResourceLocation recipeId = ResourceLocation.fromNamespaceAndPath(Alchemistry.MODID, "dissolver/" + pRecipeId.getPath());
        DissolverRecipeBuilder.createRecipe(pIngredient, pSet, pRecipeId)
                .group(String.format("%s:dissolver", Alchemistry.MODID))
                .unlockedBy("has_the_recipe", RecipeUnlockedTrigger.unlocked(recipeId))
                .save(recipeOutput.withConditions(pCondition), recipeId);
    }

    public void dissolver(IngredientStack pIngredient, ProbabilitySet pSet, ResourceLocation pRecipeId) {
        ResourceLocation recipeId = ResourceLocation.fromNamespaceAndPath(Alchemistry.MODID, "dissolver/" + pRecipeId.getPath());
        DissolverRecipeBuilder.createRecipe(pIngredient, pSet, pRecipeId)
                .group(String.format("%s:dissolver", Alchemistry.MODID))
                .unlockedBy("has_the_recipe", RecipeUnlockedTrigger.unlocked(recipeId))
                .save(recipeOutput, recipeId);
    }
}
