package net.mcreator.biomas_vanilla_renovados.configuration;

import net.minecraftforge.common.ForgeConfigSpec;

public class ConfigurationBiomasVanillaRenovadosConfiguration {
	public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
	public static final ForgeConfigSpec SPEC;

	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_WATER_EROSION;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_DIRT_SOILS;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_ERODED_CAVE_SOILS;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_STONY_SOILS;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_EXTRA_GRASS;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_EXTRA_FERN;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_BUSHES;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_YOUNG_TREES;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_TREES;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_PUDDLES;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_WETLAND_PUDDLES;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_PONDS;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_WATERFALLS;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_PILLARS;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_ROCK_OUTCROPS;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_STACK_ROCKS;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_BEACH_ROCKS;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_RIVER_ROCKS;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_TOR_ROCKS;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_BUTTE_ROCKS;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_INSELBERG_ROCKS;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_PEAKS;

	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_STONY_SHORE_PUDDLES;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_STONY_SHORE_DIRT_SOILS;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_STONY_SHORE_STONY_SOILS;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_STONY_SHORE_PILLARS;
	public static final ForgeConfigSpec.ConfigValue<Boolean> GENERATION_STONY_SHORE_BEACH_ROCKS;
	static {
		BUILDER.push("General");
		BUILDER.push("Soils");
		GENERATION_WATER_EROSION = BUILDER.comment("Disables the generation of water erosion features").define("generationWaterErosion", true);
		GENERATION_DIRT_SOILS = BUILDER.comment("Disables the generation of dirt soil features").define("generationDirtSoils", true);
		GENERATION_ERODED_CAVE_SOILS = BUILDER.comment("Disables the generation of eroded cave soil features").define("generationErodedCaveSoils", true);
		GENERATION_STONY_SOILS = BUILDER.comment("Disables the generation of stony soil features").define("generationStonySoils", true);
		BUILDER.pop();
		BUILDER.push("Plants");
		GENERATION_EXTRA_GRASS = BUILDER.comment("Disables the generation of extra grass features").define("generationExtraGrass", true);
		GENERATION_EXTRA_FERN = BUILDER.comment("Disables the generation of extra fern features").define("generationExtraFern", true);
		GENERATION_BUSHES = BUILDER.comment("Disables the generation of bush features").define("generationBushes", true);
		GENERATION_YOUNG_TREES = BUILDER.comment("Disables the generation of young tree features").define("generationYoungTrees", true);
		GENERATION_TREES = BUILDER.comment("Disables the generation of tree features").define("generationTrees", true);
		BUILDER.pop();
		BUILDER.push("Water bodies");
		GENERATION_PUDDLES = BUILDER.comment("Disables the generation of puddle features").define("generationPuddles", true);
		GENERATION_WETLAND_PUDDLES = BUILDER.comment("Disables the generation of wetland puddle features").define("generationWetlandPuddles", true);
		GENERATION_PONDS = BUILDER.comment("Disables the generation of pond features").define("generationPonds", true);
		GENERATION_WATERFALLS = BUILDER.comment("Disables the generation of waterfall features").define("generationWaterfalls", true);
		BUILDER.pop();
		BUILDER.push("Rocks");
		GENERATION_PILLARS = BUILDER.comment("Disables the generation of pillar features").define("generationPillars", true);
		GENERATION_ROCK_OUTCROPS = BUILDER.comment("Disables the generation of rock outcrop features").define("generationRockOutcrops", true);
		GENERATION_STACK_ROCKS = BUILDER.comment("Disables the generation of stack rock features").define("generationStackRocks", true);
		GENERATION_BEACH_ROCKS = BUILDER.comment("Disables the generation of beach rock features").define("generationBeachRocks", true);
		GENERATION_RIVER_ROCKS = BUILDER.comment("Disables the generation of river rock features").define("generationRiverRocks", true);
		GENERATION_TOR_ROCKS = BUILDER.comment("Disables the generation of tor rock features").define("generationTorRocks", true);
		GENERATION_BUTTE_ROCKS = BUILDER.comment("Disables the generation of butte rock features").define("generationButteRocks", true);
		GENERATION_INSELBERG_ROCKS = BUILDER.comment("Disables the generation of inselberg rock features").define("generationInselbergRocks", true);
		GENERATION_PEAKS = BUILDER.comment("Disables the generation of peak features").define("generationPeaks", true);
		BUILDER.pop();
		BUILDER.pop();
		BUILDER.push("Others");
		BUILDER.push("Stony Shore");
		GENERATION_STONY_SHORE_PUDDLES = BUILDER.comment("Disables the generation of puddle features on stony shore").define("generationStonyShorePuddles", true);
		GENERATION_STONY_SHORE_DIRT_SOILS = BUILDER.comment("Disables the generation of dirt soil features on stony shore").define("generationStonyShoreDirtSoils", true);
		GENERATION_STONY_SHORE_STONY_SOILS = BUILDER.comment("Disables the generation of stony soil features on stony shore").define("generationStonyShoreStonySoils", true);
		GENERATION_STONY_SHORE_PILLARS = BUILDER.comment("Disables the generation of pillar features on stony shore").define("generationStonyShorePillars", true);
		GENERATION_STONY_SHORE_BEACH_ROCKS = BUILDER.comment("Disables the generation of beach rock features on stony shore").define("generationStonyShoreBeachRocks", true);
		BUILDER.pop();
		BUILDER.pop();

		SPEC = BUILDER.build();
	}

}
