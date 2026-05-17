package com.smashingmods.alchemistry.common.recipe.atomizer;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.smashingmods.alchemistry.registry.RecipeRegistry;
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
import net.neoforged.neoforge.fluids.FluidStack;

public class AtomizerRecipe extends AbstractProcessingRecipe {

    private final FluidStack input;
    private final ItemStack output;

    public AtomizerRecipe(String pGroup, FluidStack pInput, ItemStack pOutput) {
        super(pGroup);
        this.input = pInput;
        this.output = pOutput;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return RecipeRegistry.ATOMIZER_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return RecipeRegistry.ATOMIZER_TYPE.get();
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
        return NonNullList.create();
    }

    @Override
    public String toString(){
        return String.format("input=%s, outputs=%s", input, output);
    }

    @Override
    public AtomizerRecipe copy() {
        return new AtomizerRecipe(getGroup(), input.copy(), output.copy());
    }

    public FluidStack getInput() {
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

    public static class Serializer implements RecipeSerializer<AtomizerRecipe> {
        public static final MapCodec<AtomizerRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Codec.STRING.optionalFieldOf("group", "atomizer").forGetter(AbstractProcessingRecipe::getGroup),
                FluidStack.CODEC.fieldOf("input").forGetter(AtomizerRecipe::getInput),
                ItemStack.CODEC.fieldOf("result").forGetter(AtomizerRecipe::getOutput)
        ).apply(inst, AtomizerRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, AtomizerRecipe> STREAM_CODEC = StreamCodec.composite(
                net.minecraft.network.codec.ByteBufCodecs.STRING_UTF8, AbstractProcessingRecipe::getGroup,
                FluidStack.STREAM_CODEC, AtomizerRecipe::getInput,
                ItemStack.STREAM_CODEC, AtomizerRecipe::getOutput,
                AtomizerRecipe::new
        );

        @Override
        public MapCodec<AtomizerRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, AtomizerRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
