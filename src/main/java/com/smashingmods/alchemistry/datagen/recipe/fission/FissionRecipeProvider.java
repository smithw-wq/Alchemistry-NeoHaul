package com.smashingmods.alchemistry.datagen.recipe.fission;

import com.smashingmods.alchemistry.Alchemistry;
import com.smashingmods.chemlib.common.items.ElementItem;
import com.smashingmods.chemlib.registry.ItemRegistry;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;

public class FissionRecipeProvider {

    private final RecipeOutput recipeOutput;

    public FissionRecipeProvider(RecipeOutput pRecipeOutput) {
        this.recipeOutput = pRecipeOutput;
    }

    public static void register(RecipeOutput pRecipeOutput) {
        new FissionRecipeProvider(pRecipeOutput).register();
    }

    private void register() {
        for (int index = 2; index <= 118; index++) {
            ItemRegistry.getElementByAtomicNumber(index).ifPresent(this::fission);
        }
    }

    private void fission(ElementItem pInput) {
        ResourceLocation itemId = pInput.builtInRegistryHolder().unwrapKey().get().location();
        ResourceLocation recipeId = ResourceLocation.fromNamespaceAndPath(Alchemistry.MODID, "fission/" + itemId.getPath());

        FissionRecipeBuilder.createRecipe(pInput)
                .group("fission")
                .unlockedBy("has_the_recipe", RecipeUnlockedTrigger.unlocked(recipeId))
                .save(recipeOutput, recipeId);
    }
}
