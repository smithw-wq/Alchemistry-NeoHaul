package com.smashingmods.alchemistry.common.recipe.dissolver;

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

public class DissolverRecipe extends AbstractProcessingRecipe {

    private final IngredientStack input;
    private final ProbabilitySet output;

    public DissolverRecipe(String pGroup, IngredientStack pInput, ProbabilitySet pOutput) {
        super(pGroup);
        this.input = pInput;
        this.output = pOutput;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return RecipeRegistry.DISSOLVER_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return RecipeRegistry.DISSOLVER_TYPE.get();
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
    public DissolverRecipe copy() {
        return new DissolverRecipe(getGroup(), input.copy(), output.copy());
    }

    public IngredientStack getInput() {
        return input;
    }

    @Override
    public ProbabilitySet getOutput() {
        return output;
    }

    @Override
    public int compareTo(AbstractProcessingRecipe o) {
        return 0;
    }

    public boolean matches(ItemStack pItemStack) {
        return input.matches(pItemStack);
    }

    public static class Serializer implements RecipeSerializer<DissolverRecipe> {
        public static final MapCodec<DissolverRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Codec.STRING.optionalFieldOf("group", "dissolver").forGetter(AbstractProcessingRecipe::getGroup),
                IngredientStack.CODEC.fieldOf("input").forGetter(DissolverRecipe::getInput),
                ProbabilitySet.CODEC.fieldOf("result").forGetter(DissolverRecipe::getOutput)
        ).apply(inst, DissolverRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, DissolverRecipe> STREAM_CODEC = StreamCodec.composite(
                net.minecraft.network.codec.ByteBufCodecs.STRING_UTF8, AbstractProcessingRecipe::getGroup,
                IngredientStack.STREAM_CODEC, DissolverRecipe::getInput,
                ProbabilitySet.STREAM_CODEC, DissolverRecipe::getOutput,
                DissolverRecipe::new
        );

        @Override
        public MapCodec<DissolverRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, DissolverRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
