package com.smashingmods.alchemistry.common.recipe.liquifier;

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
import net.neoforged.neoforge.fluids.FluidStack;

public class LiquifierRecipe extends AbstractProcessingRecipe {

    private final IngredientStack input;
    private final FluidStack output;

    public LiquifierRecipe(String pGroup, IngredientStack pInput, FluidStack pOutput) {
        super(pGroup);
        this.input = pInput;
        this.output = pOutput;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return RecipeRegistry.LIQUIFIER_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return RecipeRegistry.LIQUIFIER_TYPE.get();
    }

    @Override
    public ItemStack assemble(AlchemyRecipeInput pInput, HolderLookup.Provider pRegistries) {
        return ItemStack.EMPTY;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider pRegistries) {
        return ItemStack.EMPTY;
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
    public LiquifierRecipe copy() {
        return new LiquifierRecipe(getGroup(), input.copy(), output.copy());
    }

    @Override
    public IngredientStack getInput() {
        return input;
    }

    @Override
    public FluidStack getOutput() {
        return output;
    }

    @Override
    public int compareTo(AbstractProcessingRecipe o) {
        return 0;
    }

    public static class Serializer implements RecipeSerializer<LiquifierRecipe> {
        public static final MapCodec<LiquifierRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Codec.STRING.optionalFieldOf("group", "liquifier").forGetter(AbstractProcessingRecipe::getGroup),
                IngredientStack.CODEC.fieldOf("input").forGetter(LiquifierRecipe::getInput),
                FluidStack.CODEC.fieldOf("result").forGetter(LiquifierRecipe::getOutput)
        ).apply(inst, LiquifierRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, LiquifierRecipe> STREAM_CODEC = StreamCodec.composite(
                net.minecraft.network.codec.ByteBufCodecs.STRING_UTF8, AbstractProcessingRecipe::getGroup,
                IngredientStack.STREAM_CODEC, LiquifierRecipe::getInput,
                FluidStack.STREAM_CODEC, LiquifierRecipe::getOutput,
                LiquifierRecipe::new
        );

        @Override
        public MapCodec<LiquifierRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, LiquifierRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
