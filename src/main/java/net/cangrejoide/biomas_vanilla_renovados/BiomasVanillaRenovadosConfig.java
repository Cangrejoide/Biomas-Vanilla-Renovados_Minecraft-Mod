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
                .define("generationExtraFern", true);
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
        builder.pop();

        builder.push("Rocks");
        builder.pop();

        builder.pop();

        builder.push("Others");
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
