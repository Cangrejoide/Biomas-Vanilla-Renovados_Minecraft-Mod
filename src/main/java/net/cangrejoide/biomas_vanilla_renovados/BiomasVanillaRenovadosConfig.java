package net.cangrejoide.biomas_vanilla_renovados;

import com.electronwill.nightconfig.core.ConfigSpec;
import net.minecraftforge.common.ForgeConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class BiomasVanillaRenovadosConfig {
    public final ForgeConfigSpec.ConfigValue<Boolean> generationVanillaTrees;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationVanillaOtherFeatures;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationVanillaSaplings;

    public final ForgeConfigSpec.ConfigValue<Boolean> generationWaterErosion;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationDirtSoils;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationErodedCaveSoils;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationStonySoils;

    public final ForgeConfigSpec.ConfigValue<Boolean> generationExtraGrass;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationExtraFern;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationShrubs;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationYoungTrees;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationTrees;

    public final ForgeConfigSpec.ConfigValue<Boolean> generationPuddles;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationPonds;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationLilyPads;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationIcePiles;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationWaterfalls;

    public final ForgeConfigSpec.ConfigValue<Boolean> generationRockPiles;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationRockOutcrops;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationStackRocks;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationCoastalRocks;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationRiverRocks;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationTorRocks;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationButteRocks;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationPeaks;

    public final ForgeConfigSpec.ConfigValue<Boolean> generationStonyShorePuddles;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationStonyShoreDirtSoils;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationStonyShoreStonySoils;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationStonyShoreRockPiles;
    public final ForgeConfigSpec.ConfigValue<Boolean> generationStonyShoreCoastalRocks;

    BiomasVanillaRenovadosConfig(ForgeConfigSpec.Builder builder) {
        builder.push("General");
        builder.push("Vanilla");
        generationVanillaTrees = builder
                .comment("Si es true, se generan los árboles vanilla de los biomas del juego. Si es false, se desactivan.")
                .define("generationVanillaTrees", false);
        generationVanillaOtherFeatures = builder
                .comment("Si es true, se generan los lagos de lava superficiales, los brotes de lava y los lirios vanilla. Si es false, se desactivan.")
                .define("generationVanillaOtherFeatures", false);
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
        generationPonds = builder
                .comment("Si es true, se generan estanques. Si es false, se desactivan.")
                .define("generationPonds", true);
        generationLilyPads = builder
                .comment("Si es true, se generan los lirios de agua del mod. Si es false, se desactivan.")
                .define("generationLilyPads", true);
        generationIcePiles = builder
                .comment("Si es true, se generan las pilas de hielo comprimido en los picos. Si es false, se desactivan.")
                .define("generationIcePiles", true);
        generationWaterfalls = builder
                .comment("Si es true, se generan cascadas. Si es false, se desactivan.")
                .define("generationWaterfalls", true);
        builder.pop();

        builder.push("Rocks");
        generationRockPiles = builder
                .comment("Si es true, se generan apilados de rocas, incluida la nieve a piedra y a hielo comprimido. Si es false, se desactivan.")
                .define("generationRockPiles", true);
        generationRockOutcrops = builder
                .comment("Si es true, se generan afloramientos rocosos. Si es false, se desactivan.")
                .define("generationRockOutcrops", true);
        generationStackRocks = builder
                .comment("Si es true, se generan rocas apiladas. Si es false, se desactivan.")
                .define("generationStackRocks", true);
        generationCoastalRocks = builder
                .comment("Si es true, se generan rocas costeras de océano. Si es false, se desactivan.")
                .define("generationCoastalRocks", true);
        generationRiverRocks = builder
                .comment("Si es true, se generan rocas de río. Si es false, se desactivan.")
                .define("generationRiverRocks", true);
        generationTorRocks = builder
                .comment("Si es true, se generan tors (piedras apiladas). Si es false, se desactivan.")
                .define("generationTorRocks", true);
        generationButteRocks = builder
                .comment("Si es true, se generan buttes (mesetas rocosas). Si es false, se desactivan.")
                .define("generationButteRocks", true);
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
        generationStonyShoreRockPiles = builder
                .comment("Si es true, se generan apilados de rocas en la costa rocosa. Si es false, se desactivan.")
                .define("generationStonyShoreRockPiles", true);
        generationStonyShoreCoastalRocks = builder
                .comment("Si es true, se generan rocas costeras en la costa rocosa. Si es false, se desactivan.")
                .define("generationStonyShoreCoastalRocks", true);
        builder.pop();

        builder.pop();
    }

    public static final BiomasVanillaRenovadosConfig CONFIG;
    public static final ForgeConfigSpec SPEC;

    static {
        Pair<BiomasVanillaRenovadosConfig, ForgeConfigSpec> pair = new ForgeConfigSpec.Builder().configure(BiomasVanillaRenovadosConfig::new);
        CONFIG = pair.getLeft();
        SPEC = pair.getRight();
    }

}
