package com.smashingmods.alchemistry.common.recipe.fission;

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

import java.util.List;

public class FissionRecipe extends AbstractProcessingRecipe {

    private final ItemStack input;
    private final ItemStack output1;
    private final ItemStack output2;

    public FissionRecipe(String pGroup, ItemStack pInput, ItemStack pOutput1, ItemStack pOutput2) {
        super(pGroup);
        this.input = pInput;
        this.output1 = pOutput1;
        this.output2 = pOutput2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return RecipeRegistry.FISSION_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return RecipeRegistry.FISSION_TYPE.get();
    }

    @Override
    public ItemStack assemble(AlchemyRecipeInput pInput, HolderLookup.Provider pRegistries) {
        return output1.copy();
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider pRegistries) {
        return output1;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return NonNullList.of(Ingredient.EMPTY, Ingredient.of(input));
    }

    @Override
    public String toString(){
        return String.format("input=%s, outputs=%s", input, List.of(output1, output2));
    }

    @Override
    public FissionRecipe copy() {
        return new FissionRecipe(getGroup(), input.copy(), output1.copy(), output2.copy());
    }

    public ItemStack getInput() {
        return input;
    }

    public ItemStack getOutput1() {
        return output1;
    }

    public ItemStack getOutput2() {
        return output2;
    }

    @Override
    public List<ItemStack> getOutput() {
        return List.of(output1, output2);
    }

    @Override
    public int compareTo(AbstractProcessingRecipe o) {
        return 0;
    }

    public static class Serializer implements RecipeSerializer<FissionRecipe> {
        public static final MapCodec<FissionRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Codec.STRING.optionalFieldOf("group", "fission").forGetter(AbstractProcessingRecipe::getGroup),
                ItemStack.CODEC.fieldOf("input").forGetter(FissionRecipe::getInput),
                ItemStack.CODEC.fieldOf("result1").forGetter(FissionRecipe::getOutput1),
                ItemStack.CODEC.fieldOf("result2").forGetter(FissionRecipe::getOutput2)
        ).apply(inst, FissionRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, FissionRecipe> STREAM_CODEC = StreamCodec.composite(
                net.minecraft.network.codec.ByteBufCodecs.STRING_UTF8, AbstractProcessingRecipe::getGroup,
                ItemStack.STREAM_CODEC, FissionRecipe::getInput,
                ItemStack.STREAM_CODEC, FissionRecipe::getOutput1,
                ItemStack.STREAM_CODEC, FissionRecipe::getOutput2,
                FissionRecipe::new
        );

        @Override
        public MapCodec<FissionRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, FissionRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
