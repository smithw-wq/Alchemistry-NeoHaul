package com.smashingmods.alchemistry.common.recipe.fusion;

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

public class FusionRecipe extends AbstractProcessingRecipe {

    private final ItemStack input1;
    private final ItemStack input2;
    private final ItemStack output;

    public FusionRecipe(String pGroup, ItemStack pInput1, ItemStack pInput2, ItemStack pOutput) {
        super(pGroup);
        this.input1 = pInput1;
        this.input2 = pInput2;
        this.output = pOutput;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return RecipeRegistry.FUSION_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return RecipeRegistry.FUSION_TYPE.get();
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
        return NonNullList.of(Ingredient.EMPTY, Ingredient.of(input1), Ingredient.of(input2));
    }

    @Override
    public String toString(){
        return String.format("input=%s, outputs=%s", List.of(input1, input2), output);
    }

    @Override
    public FusionRecipe copy() {
        return new FusionRecipe(getGroup(), input1.copy(), input2.copy(), output.copy());
    }

    @Override
    public List<ItemStack> getInput() {
        return List.of(input1, input2);
    }

    @Override
    public ItemStack getOutput() {
        return output;
    }

    @Override
    public int compareTo(AbstractProcessingRecipe o) {
        return 0;
    }

    public ItemStack getInput1() {
        return input1;
    }

    public ItemStack getInput2() {
        return input2;
    }

    public static class Serializer implements RecipeSerializer<FusionRecipe> {
        public static final MapCodec<FusionRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Codec.STRING.optionalFieldOf("group", "fusion").forGetter(AbstractProcessingRecipe::getGroup),
                ItemStack.CODEC.fieldOf("input1").forGetter(FusionRecipe::getInput1),
                ItemStack.CODEC.fieldOf("input2").forGetter(FusionRecipe::getInput2),
                ItemStack.CODEC.fieldOf("result").forGetter(FusionRecipe::getOutput)
        ).apply(inst, FusionRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, FusionRecipe> STREAM_CODEC = StreamCodec.composite(
                net.minecraft.network.codec.ByteBufCodecs.STRING_UTF8, AbstractProcessingRecipe::getGroup,
                ItemStack.STREAM_CODEC, FusionRecipe::getInput1,
                ItemStack.STREAM_CODEC, FusionRecipe::getInput2,
                ItemStack.STREAM_CODEC, FusionRecipe::getOutput,
                FusionRecipe::new
        );

        @Override
        public MapCodec<FusionRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, FusionRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
