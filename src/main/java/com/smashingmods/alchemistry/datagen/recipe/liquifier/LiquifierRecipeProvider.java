package com.smashingmods.alchemistry.datagen.recipe.liquifier;

import com.smashingmods.alchemistry.Alchemistry;
import com.smashingmods.alchemylib.api.item.IngredientStack;
import com.smashingmods.chemlib.api.Chemical;
import com.smashingmods.chemlib.api.MatterState;
import com.smashingmods.chemlib.registry.FluidRegistry;
import com.smashingmods.chemlib.registry.ItemRegistry;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.fluids.FluidStack;

import java.util.Objects;

public class LiquifierRecipeProvider {

    private final RecipeOutput recipeOutput;

    public LiquifierRecipeProvider(RecipeOutput pRecipeOutput) {
        this.recipeOutput = pRecipeOutput;
    }

    public static void register(RecipeOutput pRecipeOutput) {
        new LiquifierRecipeProvider(pRecipeOutput).register();
    }

    private void register() {
        ItemRegistry.getElements().stream().filter(element -> (element.getMatterState().equals(MatterState.LIQUID) || element.getMatterState().equals(MatterState.GAS)) && !element.isArtificial()).forEach(this::fluidToChemicalRecipe);
        ItemRegistry.getCompounds().stream().filter(compound -> compound.getMatterState().equals(MatterState.LIQUID) || compound.getMatterState().equals(MatterState.GAS)).forEach(this::fluidToChemicalRecipe);
        ItemRegistry.getCompoundByName("water").ifPresent(water -> liquifier(new ItemStack(water, 8), new FluidStack(Fluids.WATER, 500)));
    }

    private void fluidToChemicalRecipe(Chemical chemical) {
        FluidRegistry.FLUIDS.getEntries().stream()
                .filter(holder -> holder.getId().getPath().contentEquals(String.format("%s_fluid", chemical.getChemicalName())))
                .findFirst()
                .map(holder -> new FluidStack(holder.get(), 500))
                .ifPresent(fluidStack -> liquifier(new ItemStack(chemical, 8), fluidStack));
    }

    @SuppressWarnings("unused")
    private void liquifier(String pItemTag, FluidStack pOutput) {
        TagKey<Item> tagKey = TagKey.create(Registries.ITEM, ResourceLocation.parse(pItemTag));
        liquifier(new IngredientStack(Ingredient.of(tagKey)), pOutput);
    }

    private void liquifier(ItemStack pInput, FluidStack pOutput) {
        liquifier(new IngredientStack(pInput), pOutput);
    }

    @SuppressWarnings("unused")
    private void liquifier(IngredientStack pInput, FluidStack pOutput, ICondition pCondition) {
        ResourceLocation fluidId = pOutput.getFluidHolder().unwrapKey().get().location();
        ResourceLocation recipeId = ResourceLocation.fromNamespaceAndPath(Alchemistry.MODID, "liquifier/" + fluidId.getPath());

        LiquifierRecipeBuilder.createRecipe(pInput, pOutput, fluidId)
                .group(String.format("%s:liquifier", Alchemistry.MODID))
                .unlockedBy("has_the_recipe", RecipeUnlockedTrigger.unlocked(recipeId))
                .save(recipeOutput.withConditions(pCondition), recipeId);
    }

    private void liquifier(IngredientStack pInput, FluidStack pOutput) {
        ResourceLocation fluidId = pOutput.getFluidHolder().unwrapKey().get().location();
        ResourceLocation recipeId = ResourceLocation.fromNamespaceAndPath(Alchemistry.MODID, "liquifier/" + fluidId.getPath());

        LiquifierRecipeBuilder.createRecipe(pInput, pOutput, fluidId)
                .group(String.format("%s:liquifier", Alchemistry.MODID))
                .unlockedBy("has_the_recipe", RecipeUnlockedTrigger.unlocked(recipeId))
                .save(recipeOutput, recipeId);
    }
}
