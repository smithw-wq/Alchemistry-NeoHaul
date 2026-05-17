package com.smashingmods.alchemistry.common.recipe.combiner;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.smashingmods.alchemistry.registry.RecipeRegistry;
import com.smashingmods.alchemylib.api.item.IngredientStack;
import com.smashingmods.alchemylib.api.recipe.AbstractProcessingRecipe;
import com.smashingmods.alchemylib.api.recipe.AlchemyRecipeInput;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class CombinerRecipe extends AbstractProcessingRecipe {

    private final ItemStack output;
    private final Set<IngredientStack> input = new LinkedHashSet<>();

    public CombinerRecipe(String pGroup, Set<IngredientStack> pInputList, ItemStack pOutput) {
        super(pGroup);
        this.output = pOutput;
        input.addAll(pInputList);
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return RecipeRegistry.COMBINER_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return RecipeRegistry.COMBINER_TYPE.get();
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
    public String toString() {
        return String.format("input=[%s],output=[%s]", input, output);
    }

    @Override
    public CombinerRecipe copy() {
        return new CombinerRecipe(getGroup(), Set.copyOf(input), output.copy());
    }

    @Override
    public List<IngredientStack> getInput() {
        return new LinkedList<>(input);
    }

    @Override
    public ItemStack getOutput() {
        return output;
    }

    @Override
    public int compareTo(AbstractProcessingRecipe o) {
        return 0;
    }

    public boolean matchInputs(List<ItemStack> pStacks) {
        List<ItemStack> inputStacks = pStacks.stream().filter(itemStack -> !itemStack.isEmpty()).toList();
        return input.stream().allMatch(ingredientStack -> inputStacks.stream()
                        .anyMatch(itemStack -> itemStack.getCount() >= ingredientStack.getCount() && ingredientStack.matches(itemStack)))
                && input.size() == inputStacks.size();
    }

    public static class Serializer implements RecipeSerializer<CombinerRecipe> {
        public static final MapCodec<CombinerRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Codec.STRING.optionalFieldOf("group", "combiner").forGetter(AbstractProcessingRecipe::getGroup),
                IngredientStack.CODEC.listOf().fieldOf("input").forGetter(r -> List.copyOf(r.input)),
                ItemStack.CODEC.fieldOf("result").forGetter(CombinerRecipe::getOutput)
        ).apply(inst, (group, input, result) -> new CombinerRecipe(group, new LinkedHashSet<>(input), result)));

        public static final StreamCodec<RegistryFriendlyByteBuf, CombinerRecipe> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.STRING_UTF8, AbstractProcessingRecipe::getGroup,
                IngredientStack.STREAM_CODEC.apply(ByteBufCodecs.list()), r -> List.copyOf(r.input),
                ItemStack.STREAM_CODEC, CombinerRecipe::getOutput,
                (group, input, result) -> new CombinerRecipe(group, new LinkedHashSet<>(input), result)
        );

        @Override
        public MapCodec<CombinerRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, CombinerRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
