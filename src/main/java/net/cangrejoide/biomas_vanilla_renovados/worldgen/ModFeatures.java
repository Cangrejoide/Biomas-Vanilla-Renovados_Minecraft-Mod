package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, "biomas_vanilla_renovados");
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> OAK_TREES_A1 =
            FEATURES.register("oak_trees_a1",
                    () -> new OakTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> WATER_ERODED_TEMPERATE_SOIL =
            FEATURES.register("water_eroded_temperate_soil",
                    () -> new WaterErodedTemperateSoilFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> EXTRA_TEMPERATE_GRASS =
            FEATURES.register("extra_temperate_grass",
                    () -> new ExtraTemperateGrassFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> OAK_TREES_B1 =
            FEATURES.register("oak_trees_b1",
                    () -> new OakTreesB1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> OAK_TREES_C1 =
            FEATURES.register("oak_trees_c1",
                    () -> new OakTreesC1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> YOUNG_OAK_TREES_A1 =
            FEATURES.register("young_oak_trees_a1",
                    () -> new YoungOakTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> OAK_SHRUBS_A1 =
            FEATURES.register("oak_shrubs_a1",
                    () -> new OakShrubsA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> OAK_SHRUBS_B1 =
            FEATURES.register("oak_shrubs_b1",
                    () -> new OakShrubsB1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> EXTRA_WET_GRASS =
            FEATURES.register("extra_wet_grass",
                    () -> new ExtraWetGrassFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> EXTRA_TEMPERATE_FERN =
            FEATURES.register("extra_temperate_fern",
                    () -> new ExtraTemperateFernFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> EXTRA_WET_FERN =
            FEATURES.register("extra_wet_fern",
                    () -> new ExtraWetFernFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> BIRCH_TREES_A1 =
            FEATURES.register("birch_trees_a1",
                    () -> new BirchTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> BIRCH_TREES_B1 =
            FEATURES.register("birch_trees_b1",
                    () -> new BirchTreesB1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> BIRCH_TREES_C1 =
            FEATURES.register("birch_trees_c1",
                    () -> new BirchTreesC1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> YOUNG_BIRCH_TREES_A1 =
            FEATURES.register("young_birch_trees_a1",
                    () -> new YoungBirchTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> BIRCH_SHRUBS_A1 =
            FEATURES.register("birch_shrubs_a1",
                    () -> new BirchShrubsA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> BIRCH_SHRUBS_B1 =
            FEATURES.register("birch_shrubs_b1",
                    () -> new BirchShrubsB1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> OAK_TREE_HONEYCOMB =
            FEATURES.register("oak_tree_honeycomb",
                    () -> new OakTreeHoneycombFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> BIRCH_TREE_HONEYCOMB =
            FEATURES.register("birch_tree_honeycomb",
                    () -> new BirchTreeHoneycombFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SOIL_ERODED_CAVE_TEMPERATE =
            FEATURES.register("soil_eroded_cave_temperate",
                    () -> new SoilErodedCaveTemperateFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SOIL_ERODED_CAVE_COLD =
            FEATURES.register("soil_eroded_cave_cold",
                    () -> new SoilErodedCaveColdFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SOIL_ERODED_CAVE_ARID =
            FEATURES.register("soil_eroded_cave_arid",
                    () -> new SoilErodedCaveAridFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SOIL_ERODED_CAVE_WET =
            FEATURES.register("soil_eroded_cave_wet",
                    () -> new SoilErodedCaveWetFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> WATER_ERODED_COLD_SOIL =
            FEATURES.register("water_eroded_cold_soil",
                    () -> new WaterErodedColdSoilFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> WATER_ERODED_WARM_SOIL =
            FEATURES.register("water_eroded_warm_soil",
                    () -> new WaterErodedWarmSoilFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> BIG_OAK_TREE =
            FEATURES.register("big_oak_tree",
                    () -> new BigOakTreeFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SPRUCE_TREES_A1 =
            FEATURES.register("spruce_trees_a1",
                    () -> new SpruceTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SPRUCE_TREES_B1 =
            FEATURES.register("spruce_trees_b1",
                    () -> new SpruceTreesB1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SPRUCE_TREES_C1 =
            FEATURES.register("spruce_trees_c1",
                    () -> new SpruceTreesC1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SPRUCE_TREES_D1 =
            FEATURES.register("spruce_trees_d1",
                    () -> new SpruceTreesD1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SPRUCE_TREES_E1 =
            FEATURES.register("spruce_trees_e1",
                    () -> new SpruceTreesE1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SPRUCE_SHRUBS_A1 =
            FEATURES.register("spruce_shrubs_a1",
                    () -> new SpruceShrubsA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SPRUCE_SHRUBS_B1 =
            FEATURES.register("spruce_shrubs_b1",
                    () -> new SpruceShrubsB1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> YOUNG_SPRUCE_TREES_A1 =
            FEATURES.register("young_spruce_trees_a1",
                    () -> new YoungSpruceTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> YOUNG_SPRUCE_TREES_B1 =
            FEATURES.register("young_spruce_trees_b1",
                    () -> new YoungSpruceTreesB1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> ACACIA_TREES_A1 =
            FEATURES.register("acacia_trees_a1",
                    () -> new AcaciaTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> ACACIA_TREES_B1 =
            FEATURES.register("acacia_trees_b1",
                    () -> new AcaciaTreesB1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> YOUNG_ACACIA_TREES_A1 =
            FEATURES.register("young_acacia_trees_a1",
                    () -> new YoungAcaciaTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> DARK_OAK_TREES_A1 =
            FEATURES.register("dark_oak_trees_a1",
                    () -> new DarkOakTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> DARK_OAK_TREES_B1 =
            FEATURES.register("dark_oak_trees_b1",
                    () -> new DarkOakTreesB1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SWAMP_OAK_TREES_A1 =
            FEATURES.register("swamp_oak_trees_a1",
                    () -> new SwampOakTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SWAMP_OAK_TREES_B1 =
            FEATURES.register("swamp_oak_trees_b1",
                    () -> new SwampOakTreesB1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> JUNGLE_TREES_A1 =
            FEATURES.register("jungle_trees_a1",
                    () -> new JungleTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> JUNGLE_TREES_B1 =
            FEATURES.register("jungle_trees_b1",
                    () -> new JungleTreesB1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> JUNGLE_TREES_C1 =
            FEATURES.register("jungle_trees_c1",
                    () -> new JungleTreesC1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> JUNGLE_TREES_D1 =
            FEATURES.register("jungle_trees_d1",
                    () -> new JungleTreesD1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> JUNGLE_TREE_CACAO =
            FEATURES.register("jungle_tree_cacao",
                    () -> new JungleTreesCacaoFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> YOUNG_JUNGLE_TREES_A1 =
            FEATURES.register("young_jungle_trees_a1",
                    () -> new YoungJungleTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> YOUNG_JUNGLE_TREES_B1 =
            FEATURES.register("young_jungle_trees_b1",
                    () -> new YoungJungleTreesB1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> JUNGLE_SHRUBS_A1 =
            FEATURES.register("jungle_shrubs_a1",
                    () -> new JungleShrubsA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> JUNGLE_SHRUBS_B1 =
            FEATURES.register("jungle_shrubs_b1",
                    () -> new JungleShrubsB1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> AZALEA_SHRUBS_A1 =
            FEATURES.register("azalea_shrubs_a1",
                    () -> new AzaleaShrubsA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> AZALEA_SHRUBS_B1 =
            FEATURES.register("azalea_shrubs_b1",
                    () -> new AzaleaShrubsB1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> CHERRY_TREES_A1 =
            FEATURES.register("cherry_trees_a1",
                    () -> new CherryTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> CHERRY_TREES_B1 =
            FEATURES.register("cherry_trees_b1",
                    () -> new CherryTreesB1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> YOUNG_CHERRY_TREES_A1 =
            FEATURES.register("young_cherry_trees_a1",
                    () -> new YoungCherryTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> CHERRY_TREE_HONEYCOMB =
            FEATURES.register("cherry_tree_honeycomb",
                    () -> new CherryTreeHoneycombFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> MANGROVE_TREES_A1 =
            FEATURES.register("mangrove_trees_a1",
                    () -> new MangroveTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> MANGROVE_TREES_B1 =
            FEATURES.register("mangrove_trees_b1",
                    () -> new MangroveTreesB1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> MANGROVE_TREES_C1 =
            FEATURES.register("mangrove_trees_c1",
                    () -> new MangroveTreesC1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> YOUNG_MANGROVE_TREES_A1 =
            FEATURES.register("young_mangrove_trees_a1",
                    () -> new YoungMangroveTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SUBMERGED_MANGROVE_TREES_A1 =
            FEATURES.register("submerged_mangrove_trees_a1",
                    () -> new SubmergedMangroveTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SUBMERGED_MANGROVE_TREES_B1 =
            FEATURES.register("submerged_mangrove_trees_b1",
                    () -> new SubmergedMangroveTreesB1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SUBMERGED_MANGROVE_TREES_C1 =
            FEATURES.register("submerged_mangrove_trees_c1",
                    () -> new SubmergedMangroveTreesC1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SUBMERGED_YOUNG_MANGROVE_TREES_A1 =
            FEATURES.register("submerged_young_mangrove_trees_a1",
                    () -> new SubmergedYoungMangroveTreesA1Feature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> LILY_PADS =
            FEATURES.register("lily_pads",
                    () -> new LilyPadsFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> PODZOL_FOREST_SOIL =
            FEATURES.register("podzol_forest_soil",
                    () -> new PodzolForestSoilFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> BARREN_SAVANNA_SOIL =
            FEATURES.register("barren_savanna_soil",
                    () -> new BarrenSavannaSoilFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> BARREN_SAVANNA_PLATEAU_SOIL =
            FEATURES.register("barren_savanna_plateau_soil",
                    () -> new BarrenSavannaPlateauSoilFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> BARREN_WINDSWEPT_SAVANNA_SOIL =
            FEATURES.register("barren_windswept_savanna_soil",
                    () -> new BarrenWindsweptSavannaSoilFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> ROCKY_GROUND_SOIL =
            FEATURES.register("rocky_ground_soil",
                    () -> new RockyGroundSoilFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> MOSS_BLOCK =
            FEATURES.register("moss_block",
                    () -> new MossBlockSoilFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> MOSS_CARPET =
            FEATURES.register("moss_carpet",
                    () -> new MossCarpetSoilFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> ALLUVIAL_SWAMP_SOIL =
            FEATURES.register("alluvial_swamp_soil",
                    () -> new AlluvialSwampSoilFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> ROCKY_SOIL =
            FEATURES.register("rocky_soil",
                    () -> new RockySoilFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> COBBLESTONE_WATER_SOIL =
            FEATURES.register("cobblestone_water_soil",
                    () -> new CobblestoneWaterSoilFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> COBBLESTONE_EXPOSED_SOIL =
            FEATURES.register("cobblestone_exposed_soil",
                    () -> new CobblestoneExposedSoilFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> ROCK_PILE_SOIL =
            FEATURES.register("rock_pile_soil",
                    () -> new RockPileSoilFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> STONY_SHORE_PUDDLE_SOIL =
            FEATURES.register("stony_shore_puddle_soil",
                    () -> new StonyShorePuddleSoilFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> DIRT_SOIL =
            FEATURES.register("dirt_soil",
                    () -> new DirtSoilFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> BARREN_HILLS_SOIL =
            FEATURES.register("barren_hills_soil",
                    () -> new BarrenHillsSoilFeature(NoneFeatureConfiguration.CODEC));
}
