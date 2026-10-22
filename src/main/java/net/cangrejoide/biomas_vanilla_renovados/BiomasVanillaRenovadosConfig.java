package net.cangrejoide.biomas_vanilla_renovados;

import com.electronwill.nightconfig.core.ConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class BiomasVanillaRenovadosConfig {
    public final ModConfigSpec.ConfigValue<Boolean> generationVanillaFeatures;
    public final ModConfigSpec.ConfigValue<Boolean> generationVanillaSaplings;

    public final ModConfigSpec.ConfigValue<Boolean> generationWaterErosion;
    public final ModConfigSpec.ConfigValue<Boolean> generationDirtSoils;
    public final ModConfigSpec.ConfigValue<Boolean> generationErodedCaveSoils;
    public final ModConfigSpec.ConfigValue<Boolean> generationStonySoils;

    public final ModConfigSpec.ConfigValue<Boolean> generationExtraGrass;
    public final ModConfigSpec.ConfigValue<Boolean> generationExtraFern;
    public final ModConfigSpec.ConfigValue<Boolean> generationShrubs;
    public final ModConfigSpec.ConfigValue<Boolean> generationYoungTrees;
    public final ModConfigSpec.ConfigValue<Boolean> generationTrees;

    public final ModConfigSpec.ConfigValue<Boolean> generationPuddles;
    public final ModConfigSpec.ConfigValue<Boolean> generationWetlandPuddles;
    public final ModConfigSpec.ConfigValue<Boolean> generationPonds;
    public final ModConfigSpec.ConfigValue<Boolean> generationWaterfalls;

    public final ModConfigSpec.ConfigValue<Boolean> generationPillars;
    public final ModConfigSpec.ConfigValue<Boolean> generationRockOutcrops;
    public final ModConfigSpec.ConfigValue<Boolean> generationStackRocks;
    public final ModConfigSpec.ConfigValue<Boolean> generationBeachRocks;
    public final ModConfigSpec.ConfigValue<Boolean> generationRiverRocks;
    public final ModConfigSpec.ConfigValue<Boolean> generationTorRocks;
    public final ModConfigSpec.ConfigValue<Boolean> generationButteRocks;
    public final ModConfigSpec.ConfigValue<Boolean> generationInselbergRocks;
    public final ModConfigSpec.ConfigValue<Boolean> generationPeaks;

    public final ModConfigSpec.ConfigValue<Boolean> generationStonyShorePuddles;
    public final ModConfigSpec.ConfigValue<Boolean> generationStonyShoreDirtSoils;
    public final ModConfigSpec.ConfigValue<Boolean> generationStonyShoreStonySoils;
    public final ModConfigSpec.ConfigValue<Boolean> generationStonyShorePillars;
    public final ModConfigSpec.ConfigValue<Boolean> generationStonyShoreBeachRocks;

    BiomasVanillaRenovadosConfig(ModConfigSpec.Builder builder) {
        builder.push("General");
        builder.push("Vanilla");
        generationVanillaFeatures = builder
                .comment("Si es true, se generan los árboles, los lagos de lava superficiales y los brotes de lava de los biomas del juego. Si es false, se desactivan.")
                .define("generationVanillaFeatures", false);
        generationVanillaSaplings = builder
                .comment("Si es true, se generan los árboles del juego al crecer un brote. Si es false, se reemplazan por los del mod.")
                .define("generationVanillaSaplings", false);
        builder.pop();

        builder.push("Soils");
        generationWaterErosion = builder
                .comment("Si es true, se reemplaza el suelo costero con parches de grava y arena. Si es false, se desactivan.")
                .define("generationWaterErosion", true);
        generationDirtSoils = builder
                .comment("Si es true, se generan features que reemplazan los suelos de los biomas por bloques de tierra. Si es false, se desactivan.")
                .define("generationDirtSoils", true);
        generationErodedCaveSoils = builder
                .comment("Si es true, se reemplaza los suelos de las entradas de las cuevas por parches de tierra, grava y adoquín. Si es false, se desactivan.")
                .define("generationErodedCaveSoils", true);
        generationStonySoils = builder
                .comment("Si es true, se generan features que reemplazan los suelos de los biomas por bloques de rocas. Si es false, se desactivan.")
                .define("generationStonySoils", true);
        builder.pop();

        builder.push("Plants");
        generationExtraGrass = builder
                .comment("Si es true, se generan más pastos. Si es false, se desactivan.")
                .define("generationExtraGrass", true);
        generationExtraFern = builder
                .comment("Si es true, se generan más helechos. Si es false, se desactivan.")
                .define("generationExtraFern", true);
        generationShrubs = builder
                .comment("Si es true, se generan los arbustos del mod. Si es false, se desactivan.")
                .define("generationShrubs", true);
        generationYoungTrees = builder
                .comment("Si es true, se generan los árboles jóvenes o latizos del mod. Si es false, se desactivan.")
                .define("generationYoungTrees", true);
        generationTrees = builder
                .comment("Si es true, se generan los árboles del mod. Si es false, se desactivan.")
                .define("generationTrees", true);
        builder.pop();

        builder.push("Water Bodies");
        generationPuddles = builder
                .comment("Si es true, se generan charcos. Si es false, se desactivan.")
                .define("generationPuddles", true);
        generationWetlandPuddles = builder
                .comment("Si es true, se generan charcos en los humedales. Si es false, se desactivan.")
                .define("generationWetlandPuddles", true);
        generationPonds = builder
                .comment("Si es true, se generan estanques. Si es false, se desactivan.")
                .define("generationPonds", true);
        generationWaterfalls = builder
                .comment("Si es true, se generan cascadas. Si es false, se desactivan.")
                .define("generationWaterfalls", true);
        builder.pop();

        builder.push("Rocks");
        generationPillars = builder
                .comment("Si es true, se generan pilares de roca. Si es false, se desactivan.")
                .define("generationPillars", true);
        generationRockOutcrops = builder
                .comment("Si es true, se generan afloramientos rocosos. Si es false, se desactivan.")
                .define("generationRockOutcrops", true);
        generationStackRocks = builder
                .comment("Si es true, se generan rocas apiladas. Si es false, se desactivan.")
                .define("generationStackRocks", true);
        generationBeachRocks = builder
                .comment("Si es true, se generan rocas de playa. Si es false, se desactivan.")
                .define("generationBeachRocks", true);
        generationRiverRocks = builder
                .comment("Si es true, se generan rocas de río. Si es false, se desactivan.")
                .define("generationRiverRocks", true);
        generationTorRocks = builder
                .comment("Si es true, se generan tors (piedras apiladas). Si es false, se desactivan.")
                .define("generationTorRocks", true);
        generationButteRocks = builder
                .comment("Si es true, se generan buttes (mesetas rocosas). Si es false, se desactivan.")
                .define("generationButteRocks", true);
        generationInselbergRocks = builder
                .comment("Si es true, se generan inselbergs. Si es false, se desactivan.")
                .define("generationInselbergRocks", true);
        generationPeaks = builder
                .comment("Si es true, se generan picos. Si es false, se desactivan.")
                .define("generationPeaks", true);
        builder.pop();

        builder.pop();

        builder.push("Others");

        builder.push("Stony Shore");
        generationStonyShorePuddles = builder
                .comment("Si es true, se generan charcos en la costa rocosa. Si es false, se desactivan.")
                .define("generationStonyShorePuddles", true);
        generationStonyShoreDirtSoils = builder
                .comment("Si es true, se generan suelos de tierra en la costa rocosa. Si es false, se desactivan.")
                .define("generationStonyShoreDirtSoils", true);
        generationStonyShoreStonySoils = builder
                .comment("Si es true, se generan suelos rocosos en la costa rocosa. Si es false, se desactivan.")
                .define("generationStonyShoreStonySoils", true);
        generationStonyShorePillars = builder
                .comment("Si es true, se generan pilares en la costa rocosa. Si es false, se desactivan.")
                .define("generationStonyShorePillars", true);
        generationStonyShoreBeachRocks = builder
                .comment("Si es true, se generan rocas de playa en la costa rocosa. Si es false, se desactivan.")
                .define("generationStonyShoreBeachRocks", true);
        builder.pop();

        builder.pop();
    }

    public static final BiomasVanillaRenovadosConfig CONFIG;
    public static final ModConfigSpec SPEC;

    static {
        Pair<BiomasVanillaRenovadosConfig, ModConfigSpec> pair = new ModConfigSpec.Builder().configure(BiomasVanillaRenovadosConfig::new);
        CONFIG = pair.getLeft();
        SPEC = pair.getRight();
    }

}
