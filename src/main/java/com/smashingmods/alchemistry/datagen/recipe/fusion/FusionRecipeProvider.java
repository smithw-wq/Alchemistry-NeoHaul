package com.smashingmods.alchemistry.datagen.recipe.fusion;

import com.smashingmods.alchemistry.Alchemistry;
import com.smashingmods.chemlib.common.items.ElementItem;
import com.smashingmods.chemlib.registry.ItemRegistry;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.Optional;

public class FusionRecipeProvider {

    private final RecipeOutput recipeOutput;

    public FusionRecipeProvider(RecipeOutput pRecipeOutput) {
        this.recipeOutput = pRecipeOutput;
    }

    public static void register(RecipeOutput pRecipeOutput) {
        new FusionRecipeProvider(pRecipeOutput).register();
    }

    private void register() {
        List<ElementItem> elements = ItemRegistry.getElements();

        for (int x = 1; x < elements.size(); x++) {
            for (int y = 1; y < elements.size(); y++) {
                if (!(x > y) && (x + y) <= elements.size()) {
                    Optional<ElementItem> input1 = ItemRegistry.getElementByAtomicNumber(x);
                    Optional<ElementItem> input2 = ItemRegistry.getElementByAtomicNumber(y);
                    Optional<ElementItem> output = ItemRegistry.getElementByAtomicNumber(x + y);

                    if (input1.isPresent() && input2.isPresent() && output.isPresent()) {
                        fusion(input1.get(), input2.get(), output.get());
                    }
                }
            }
        }
    }

    private void fusion(ElementItem pInput1, ElementItem pInput2, ElementItem pOutput) {
        ResourceLocation outputId = pOutput.builtInRegistryHolder().unwrapKey().get().location();
        ResourceLocation recipeId = ResourceLocation.fromNamespaceAndPath(Alchemistry.MODID, "fusion/" + pInput1.getAtomicNumber() + "_" + pInput2.getAtomicNumber() + "_to_" + outputId.getPath());

        FusionRecipeBuilder.createRecipe(pInput1, pInput2, pOutput)
                .group("fusion")
                .unlockedBy("has_the_recipe", RecipeUnlockedTrigger.unlocked(recipeId))
                .save(recipeOutput, recipeId);
    }
}
