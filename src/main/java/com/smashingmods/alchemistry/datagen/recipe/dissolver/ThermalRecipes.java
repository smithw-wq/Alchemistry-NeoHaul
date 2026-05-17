package com.smashingmods.alchemistry.datagen.recipe.dissolver;

import com.smashingmods.alchemylib.api.recipe.compatability.MetalTagType;
import com.smashingmods.alchemylib.api.recipe.compatability.ThermalMetalType;

import static com.smashingmods.alchemistry.common.recipe.dissolver.ProbabilitySet.Builder.createSet;
import static com.smashingmods.alchemylib.datagen.DatagenHelpers.tagNotEmptyCondition;
import static com.smashingmods.alchemylib.datagen.DatagenHelpers.toItemStack;

public class ThermalRecipes {

    public static void register(DissolverRecipeProvider provider) {
        new ThermalRecipes().registerRecipes(provider);
    }
    
    protected void registerRecipes(DissolverRecipeProvider provider) {
        provider.dissolver("c:slag", createSet().weighted()
                        .addGroup(20)
                        .addGroup(20, toItemStack("silicon_dioxide"))
                        .addGroup(3, toItemStack("magnesium_oxide"))
                        .addGroup(3, toItemStack("iron_oxide"))
                        .addGroup(2, toItemStack("manganese_oxide"))
                        .addGroup(2, toItemStack("aluminum_oxide"))
                        .addGroup(1, toItemStack("phosphate")).build(),
                tagNotEmptyCondition("c:slag"));

        provider.dissolver("c:bitumen", createSet().weighted()
                        .addGroup(5, toItemStack("carbon", 26))
                        .addGroup(5, toItemStack("oxygen"))
                        .addGroup(5, toItemStack("hydrogen", 32))
                        .addGroup(1, toItemStack("sulfur_dioxide"))
                        .addGroup(1, toItemStack("vanadium"))
                        .addGroup(1, toItemStack("nickel")).build(),
                tagNotEmptyCondition("c:bitumen"));

        provider.dissolver("c:storage_blocks/bitumen", createSet().weighted().rolls(9)
                        .addGroup(5, toItemStack("carbon", 26))
                        .addGroup(5, toItemStack("oxygen"))
                        .addGroup(5, toItemStack("hydrogen", 32))
                        .addGroup(1, toItemStack("sulfur_dioxide"))
                        .addGroup(1, toItemStack("vanadium"))
                        .addGroup(1, toItemStack("nickel")).build(),
                tagNotEmptyCondition("c:storage_block/bitumen"));

        provider.dissolver("thermal:rockwool", createSet()
                        .addGroup(100, toItemStack("silicon_dioxide", 2))
                        .addGroup(100, toItemStack("aluminum_oxide")).build(),
                tagNotEmptyCondition("thermal:rockwool"));

        provider.dissolver("c:gems/apatite", createSet()
                        .addGroup(33, toItemStack("hydroxylapatite", 1)).build(),
                tagNotEmptyCondition("c:gems/apatite"));

        provider.dissolver("c:dusts/apatite", createSet()
                        .addGroup(33, toItemStack("hydroxylapatite", 1)).build(),
                tagNotEmptyCondition("c:dusts/apatite"));

        provider.dissolver("c:storage_blocks/apatite", createSet()
                        .addGroup(100, toItemStack("hydroxylapatite", 3)).build(),
                tagNotEmptyCondition("c:storage_blocks/apatite"));

        provider.dissolver("c:ores/apatite", createSet()
                        .addGroup(100, toItemStack("hydroxylapatite", 2)).build(),
                tagNotEmptyCondition("c:ores/apatite"));

        provider.dissolver("c:gems/cinnabar", createSet()
                        .addGroup(100, toItemStack("mercury_sulfide", 1)).build(),
                tagNotEmptyCondition("c:gems/cinnabar"));

        provider.dissolver("c:dusts/cinnabar", createSet()
                        .addGroup(100, toItemStack("mercury_sulfide", 1)).build(),
                tagNotEmptyCondition("c:dusts/cinnabar"));

        provider.dissolver("c:storage_blocks/cinnabar", createSet()
                        .addGroup(100, toItemStack("mercury_sulfide", 9)).build(),
                tagNotEmptyCondition("c:storage_blocks/cinnabar"));

        provider.dissolver("c:ores/cinnabar", createSet()
                        .addGroup(100, toItemStack("mercury_sulfide", 3)).build(),
                tagNotEmptyCondition("c:ores/cinnabar"));

        provider.dissolver("c:gems/niter", createSet()
                        .addGroup(50, toItemStack("potassium_nitrate", 1)).build(),
                tagNotEmptyCondition("c:gems/niter"));

        provider.dissolver("c:dusts/niter", createSet()
                        .addGroup(50, toItemStack("potassium_nitrate", 1)).build(),
                tagNotEmptyCondition("c:dusts/niter"));

        provider.dissolver("c:storage_blocks/niter", createSet()
                        .addGroup(100, toItemStack("potassium_nitrate", 4))
                        .addGroup(50, toItemStack("potassium_nitrate", 1)).build(),
                tagNotEmptyCondition("c:storage_blocks/niter"));

        provider.dissolver("c:ores/niter", createSet()
                        .addGroup(100, toItemStack("sulfur", 3)).build(),
                tagNotEmptyCondition("c:ores/niter"));

        provider.dissolver("c:gems/sulfur", createSet()
                        .addGroup(50, toItemStack("sulfur", 1)).build(),
                tagNotEmptyCondition("c:gems/sulfur"));

        provider.dissolver("c:dusts/sulfur", createSet()
                        .addGroup(50, toItemStack("sulfur", 1)).build(),
                tagNotEmptyCondition("c:dusts/sulfur"));

        provider.dissolver("c:storage_blocks/sulfur", createSet()
                        .addGroup(100, toItemStack("sulfur", 4))
                        .addGroup(50, toItemStack("sulfur", 1)).build(),
                tagNotEmptyCondition("c:storage_blocks/sulfur"));

        provider.dissolver("c:ores/sulfur", createSet()
                        .addGroup(100, toItemStack("sulfur", 3)).build(),
                tagNotEmptyCondition("c:ores/sulfur"));

        provider.dissolver("c:coal_coke", createSet().addGroup(100, toItemStack("graphite", 2)).build(),
                tagNotEmptyCondition("c:coal_coke"));

        provider.dissolver("c:dusts/netherite", createSet()
                        .addGroup(100, toItemStack("tungsten", 16 * 4), toItemStack("carbon", 16 * 4), toItemStack("gold", 16 * 4)).build(),
                tagNotEmptyCondition("c:dusts/netherite"));

        provider.dissolver("c:plates/netherite", createSet()
                        .addGroup(100, toItemStack("tungsten", 16 * 4), toItemStack("carbon", 16 * 4), toItemStack("gold", 16 * 4)).build(),
                tagNotEmptyCondition("c:plates/netherite"));

        for (MetalTagType itemType : MetalTagType.values()) {
            int rolls = itemType.equals(MetalTagType.NUGGETS) ? 1 : 16;
            int count = itemType.equals(MetalTagType.STORAGE_BLOCKS) ? 9 : 1;

            for (ThermalMetalType metalType : ThermalMetalType.values()) {
                String itemTag = String.format("c:%s/%s", itemType.getSerializedName(), metalType.getSerializedName());
                switch (metalType) {

                    case BRONZE -> provider.dissolver(itemTag, createSet().rolls(rolls)
                                    .addGroup(75, toItemStack("copper", count))
                                    .addGroup(25, toItemStack("tin", count)).build(),
                            tagNotEmptyCondition(itemTag));

                    case INVAR -> provider.dissolver(itemTag, createSet().rolls(rolls).weighted()
                                    .addGroup(2, toItemStack("iron", count))
                                    .addGroup(1, toItemStack("nickel", count)).build(),
                            tagNotEmptyCondition(itemTag));

                    case ELECTRUM -> provider.dissolver(itemTag, createSet().rolls(rolls).weighted()
                                    .addGroup(1, toItemStack("gold", count))
                                    .addGroup(1, toItemStack("silver", count)).build(),
                            tagNotEmptyCondition(itemTag));

                    case CONSTANTAN -> provider.dissolver(itemTag, createSet().rolls(rolls).weighted()
                                    .addGroup(1, toItemStack("nickel", count))
                                    .addGroup(1, toItemStack("copper", count)).build(),
                            tagNotEmptyCondition(itemTag));

                    case SIGNALUM -> provider.dissolver(itemTag, createSet().rolls(rolls).weighted()
                                    .addGroup(6, toItemStack("copper", count))
                                    .addGroup(2, toItemStack("silver", count))
                                    .addGroup(1, toItemStack("strontium_carbonate", count))
                                    .addGroup(1, toItemStack("iron_oxide", count)).build(),
                            tagNotEmptyCondition(itemTag));

                    case LUMIUM -> provider.dissolver(itemTag, createSet().rolls(rolls).weighted()
                                    .addGroup(3, toItemStack("tin", count))
                                    .addGroup(1, toItemStack("silver", count))
                                    .addGroup(1, toItemStack("phosphorus", count)).build(),
                            tagNotEmptyCondition(itemTag));

                    case ENDERIUM -> provider.dissolver(itemTag, createSet().rolls(rolls).weighted()
                                    .addGroup(6, toItemStack("lead", count))
                                    .addGroup(2, toItemStack("graphite", count))
                                    .addGroup(1, toItemStack("mercury", 2 * count))
                                    .addGroup(1, toItemStack("neodymium", 2 * count)).build(),
                            tagNotEmptyCondition(itemTag));
                }
            }
        }
    }
}
