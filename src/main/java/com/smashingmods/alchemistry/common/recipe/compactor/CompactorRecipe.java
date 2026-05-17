package com.smashingmods.alchemistry.common.recipe.compactor;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.smashingmods.alchemistry.registry.RecipeRegistry;
import com.smashingmods.alchemylib.api.item.IngredientStack;
import com.smashingmods.alchemylib.api.recipe.AbstractProcessingRecipe;
import com.smashingmods.alchemylib.api.recipe.AlchemyRecipeInput;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

public class CompactorRecipe extends AbstractProcessingRecipe {

    private final IngredientStack input;
    private final ItemStack output;

    public CompactorRecipe(String pGroup, IngredientStack pInput, ItemStack pOutput) {
        super(pGroup);
        this.input = pInput;
        this.output = pOutput;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return RecipeRegistry.COMPACTOR_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return RecipeRegistry.COMPACTOR_TYPE.get();
    }

    @Override
    public ItemStack assemble(AlchemyRecipeInput pInput, HolderLookup.Provider pRegistries) {
        return output.copy();
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider pRegistries) {
        return output;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return NonNullList.of(Ingredient.EMPTY, input.getIngredient());
    }

    @Override
    public String toString(){
        return String.format("input=%s, outputs=%s", input, output);
    }

    @Override
    public CompactorRecipe copy() {
        return new CompactorRecipe(getGroup(), input.copy(), output.copy());
    }

    public IngredientStack getInput() {
        return input;
    }

    @Override
    public ItemStack getOutput() {
        return output;
    }

    @Override
    public int compareTo(AbstractProcessingRecipe o) {
        return 0;
    }

    @SuppressWarnings("unused")
    public boolean matches(ItemStack pItemStack) {
        return input.matches(pItemStack);
    }

    public static class Serializer implements RecipeSerializer<CompactorRecipe> {
        public static final MapCodec<CompactorRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Codec.STRING.optionalFieldOf("group", "compactor").forGetter(AbstractProcessingRecipe::getGroup),
                IngredientStack.CODEC.fieldOf("input").forGetter(CompactorRecipe::getInput),
                ItemStack.CODEC.fieldOf("result").forGetter(CompactorRecipe::getOutput)
        ).apply(inst, CompactorRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, CompactorRecipe> STREAM_CODEC = StreamCodec.composite(
                net.minecraft.network.codec.ByteBufCodecs.STRING_UTF8, AbstractProcessingRecipe::getGroup,
                IngredientStack.STREAM_CODEC, CompactorRecipe::getInput,
                ItemStack.STREAM_CODEC, CompactorRecipe::getOutput,
                CompactorRecipe::new
        );

        @Override
        public MapCodec<CompactorRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, CompactorRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
