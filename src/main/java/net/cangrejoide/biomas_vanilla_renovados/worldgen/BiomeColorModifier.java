package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeSpecialEffectsBuilder;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;

import java.util.Optional;

/**
 * Modificador de bioma data-driven para sobrescribir colores (jerarquía igual que los JSON
 * de biome vanilla, pero sin reemplazar el bioma completo).
 */
public record BiomeColorModifier(
        HolderSet<Biome> biomes,
        Optional<Integer> grassColor,
        Optional<Integer> foliageColor,
        Optional<Integer> waterColor,
        Optional<Integer> waterFogColor,
        Optional<Integer> skyColor,
        Optional<Integer> fogColor,
        Optional<BiomeSpecialEffects.GrassColorModifier> grassColorModifier
) implements BiomeModifier {

    public static final MapCodec<BiomeColorModifier> CODEC = RecordCodecBuilder.mapCodec(builder ->
            builder.group(
                    RegistryCodecs.homogeneousList(Registries.BIOME).fieldOf("biomes").forGetter(BiomeColorModifier::biomes),
                    Codec.INT.optionalFieldOf("grass_color").forGetter(BiomeColorModifier::grassColor),
                    Codec.INT.optionalFieldOf("foliage_color").forGetter(BiomeColorModifier::foliageColor),
                    Codec.INT.optionalFieldOf("water_color").forGetter(BiomeColorModifier::waterColor),
                    Codec.INT.optionalFieldOf("water_fog_color").forGetter(BiomeColorModifier::waterFogColor),
                    Codec.INT.optionalFieldOf("sky_color").forGetter(BiomeColorModifier::skyColor),
                    Codec.INT.optionalFieldOf("fog_color").forGetter(BiomeColorModifier::fogColor),
                    BiomeSpecialEffects.GrassColorModifier.CODEC.optionalFieldOf("grass_color_modifier")
                            .forGetter(BiomeColorModifier::grassColorModifier)
            ).apply(builder, BiomeColorModifier::new)
    );

    @Override
    public void modify(Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        if (phase == Phase.MODIFY && this.biomes.contains(biome)) {
            BiomeSpecialEffectsBuilder effects = builder.getSpecialEffects();
            this.grassColor.ifPresent(effects::grassColorOverride);
            this.foliageColor.ifPresent(effects::foliageColorOverride);
            this.waterColor.ifPresent(effects::waterColor);
            this.waterFogColor.ifPresent(effects::waterFogColor);
            this.skyColor.ifPresent(effects::skyColor);
            this.fogColor.ifPresent(effects::fogColor);
            this.grassColorModifier.ifPresent(effects::grassColorModifier);
        }
    }

    @Override
    public MapCodec<? extends BiomeModifier> codec() {
        return CODEC;
    }
}
