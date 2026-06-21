package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;

public record RemoveVanillaFeaturesModifier(
        HolderSet<Biome> biomes,
        HolderSet<PlacedFeature> features,
        GenerationStep.Decoration step
) implements BiomeModifier {

    // Este es el motor que le permite a NeoForge reconocer nuestro modificador por código
    public static final MapCodec<RemoveVanillaFeaturesModifier> CODEC = RecordCodecBuilder.mapCodec(builder ->
            builder.group(
                    RegistryCodecs.homogeneousList(Registries.BIOME).fieldOf("biomes").forGetter(RemoveVanillaFeaturesModifier::biomes),
                    RegistryCodecs.homogeneousList(Registries.PLACED_FEATURE).fieldOf("features").forGetter(RemoveVanillaFeaturesModifier::features),
                    // ¡Le enseñamos a leer el "step" del JSON!
                    GenerationStep.Decoration.CODEC.fieldOf("step").forGetter(RemoveVanillaFeaturesModifier::step)
            ).apply(builder, RemoveVanillaFeaturesModifier::new)
    );

    @Override
    public void modify(Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        boolean deshabilitarVanilla = true; // Simulación: vinculalo a tu TOML/Config
        if (BiomasVanillaRenovadosConfig.CONFIG.generationVanillaFeatures.get()) {
            return;
        }

        if (phase == Phase.REMOVE && this.biomes.contains(biome)) {
            // Cero lag: Va directo a la capa que le indica el JSON (this.step)
            builder.getGenerationSettings().getFeatures(this.step).removeIf(this.features::contains);
        }
    }

    @Override
    public MapCodec<? extends BiomeModifier> codec() {
        return CODEC;
    }
}