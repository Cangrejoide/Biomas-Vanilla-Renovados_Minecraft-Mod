package net.cangrejoide.biomas_vanilla_renovados;

import com.electronwill.nightconfig.core.ConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class BiomasVanillaRenovadosConfig {
    public final ModConfigSpec.ConfigValue<Boolean> generationVanillaFeatures;
    public final ModConfigSpec.ConfigValue<Boolean> generationTrees;
    public final ModConfigSpec.ConfigValue<Boolean> generationYoungTrees;
    public final ModConfigSpec.ConfigValue<Boolean> generationBushes;

    BiomasVanillaRenovadosConfig(ModConfigSpec.Builder builder) {
        builder.push("Vanilla");
        generationVanillaFeatures = builder
                .comment("Si es true, se generan los árboles, los lagos de lava superficiales y los brotes de lava del juego. Si es false, se desactivan.")
                .define("generationVanillaFeatures", false);
        builder.pop();

        builder.push("Plants");
        generationTrees = builder
                .comment("Si es true, se generan los árboles del mod. Si es false, se desactivan.")
                .define("generationTrees", true);
        builder.pop();
        generationYoungTrees = builder
                .comment("Si es true, se generan los árboles jóvenes o latizos del mod. Si es false, se desactivan.")
                .define("generationYoungTrees", true);
        builder.pop();
        generationBushes = builder
                .comment("Si es true, se generan los arbustos del mod. Si es false, se desactivan.")
                .define("generation", true);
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
