package net.cangrejoide.biomas_vanilla_renovados;

import com.electronwill.nightconfig.core.ConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class BiomasVanillaRenovadosConfig {
    public final ModConfigSpec.ConfigValue<Boolean> generationVanillaFeatures;

    BiomasVanillaRenovadosConfig(ModConfigSpec.Builder builder) {
        builder.push("Vanilla"); // Carpeta o sección en el archivo TOML
        generationVanillaFeatures = builder
                .comment("Si es true, se generan los árboles, los lagos de lava superficiales y los brotes de lava del juego. Si es false, se desactivan.")
                .define("generationVanillaFeatures", false); // Valor por defecto
        builder.pop();
    }

    // Código necesario para inicializar el sistema
    public static final BiomasVanillaRenovadosConfig CONFIG;
    public static final ModConfigSpec SPEC;

    static {
        Pair<BiomasVanillaRenovadosConfig, ModConfigSpec> pair = new ModConfigSpec.Builder().configure(BiomasVanillaRenovadosConfig::new);
        CONFIG = pair.getLeft();
        SPEC = pair.getRight();
    }

}
