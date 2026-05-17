package com.smashingmods.alchemistry.datagen.recipe.atomizer;

import com.smashingmods.alchemistry.Alchemistry;
import com.smashingmods.chemlib.api.Chemical;
import com.smashingmods.chemlib.api.MatterState;
import com.smashingmods.chemlib.registry.FluidRegistry;
import com.smashingmods.chemlib.registry.ItemRegistry;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.Objects;

public class AtomizerRecipeProvider {

    private final RecipeOutput recipeOutput;

    public AtomizerRecipeProvider(RecipeOutput pRecipeOutput) {
        this.recipeOutput = pRecipeOutput;
    }

    public static void register(RecipeOutput pRecipeOutput) {
        new AtomizerRecipeProvider(pRecipeOutput).register();
    }

    private void register() {
        ItemRegistry.getElements().stream().filter(element -> (element.getMatterState().equals(MatterState.LIQUID) || element.getMatterState().equals(MatterState.GAS)) && !element.isArtificial()).forEach(this::chemicalToFluidRecipe);
        ItemRegistry.getCompounds().stream().filter(compound -> compound.getMatterState().equals(MatterState.LIQUID) || compound.getMatterState().equals(MatterState.GAS)).forEach(this::chemicalToFluidRecipe);
        ItemRegistry.getCompoundByName("water").ifPresent(water -> atomizer(new FluidStack(Fluids.WATER, 500), new ItemStack(water, 8)));
    }

    private void chemicalToFluidRecipe(Chemical chemical) {
        FluidRegistry.FLUIDS.getEntries().stream()
                .filter(holder -> holder.getId().getPath().contains(chemical.getChemicalName()))
                .findFirst()
                .map(holder -> new FluidStack(holder.get(), 500))
                .ifPresent(fluidStack -> atomizer(fluidStack, new ItemStack(chemical, 8)));
    }

    private void atomizer(FluidStack pInput, ItemStack pOutput) {
        ResourceLocation itemId = pOutput.getItem().builtInRegistryHolder().unwrapKey().get().location();
        ResourceLocation recipeId = ResourceLocation.fromNamespaceAndPath(Alchemistry.MODID, "atomizer/" + itemId.getPath());
        
        AtomizerRecipeBuilder.createRecipe(pInput, pOutput, itemId)
                .group(String.format("%s:atomizer", Alchemistry.MODID))
                .unlockedBy("has_the_recipe", RecipeUnlockedTrigger.unlocked(recipeId))
                .save(recipeOutput, recipeId);
    }
}
