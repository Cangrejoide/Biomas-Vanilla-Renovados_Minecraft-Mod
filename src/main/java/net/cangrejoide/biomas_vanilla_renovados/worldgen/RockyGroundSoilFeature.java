package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosMod;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;

/**
 * Suelo rocoso en parche: sabana ventosa, jungla de bamboo y riberas.
 *
 * Parche (como la erosión): reemplaza grass_block / coarse_dirt / dirt por rocas.
 * En los ríos templados solo aparece cerca de biomas fríos o de abedulares.
 */
public class RockyGroundSoilFeature extends Feature<NoneFeatureConfiguration> {

    private static final TagKey<Biome> BIOMAS_FRIOS =
            TagKey.create(Registries.BIOME,
                    ResourceLocation.fromNamespaceAndPath(BiomasVanillaRenovadosMod.MODID, "cold_biomes"));
    private static final TagKey<Biome> BOSQUES_DE_ABEDUL =
            TagKey.create(Registries.BIOME,
                    ResourceLocation.fromNamespaceAndPath(BiomasVanillaRenovadosMod.MODID, "birch_biomes"));

    private static final WeightedStateProvider PROVEEDOR_BLOQUES = new WeightedStateProvider(
            SimpleWeightedRandomList.<BlockState>builder()
                    .add(Blocks.STONE.defaultBlockState(), 5)
                    .add(Blocks.ANDESITE.defaultBlockState(), 3)
                    .add(Blocks.GRANITE.defaultBlockState(), 2)
                    .add(Blocks.COBBLESTONE.defaultBlockState(), 1)
                    .add(Blocks.MOSSY_COBBLESTONE.defaultBlockState(), 1)
                    .build()
    );

    public RockyGroundSoilFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationStonySoils.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        // En los ríos templados el suelo solo aparece cerca de biomas fríos o de
        // abedulares. En frozen_river y en los demás biomas no se aplica el filtro.
        Holder<Biome> biomaOrigen = mundo.getUncachedNoiseBiome(
                QuartPos.fromBlock(posicionOrigen.getX()),
                QuartPos.fromBlock(posicionOrigen.getY()),
                QuartPos.fromBlock(posicionOrigen.getZ()));

        if (biomaOrigen.is(Biomes.RIVER)) {
            boolean hayBiomaApto = false;

            for (int desplazamientoX = -16; desplazamientoX <= 16 && !hayBiomaApto; desplazamientoX += 8) {
                for (int desplazamientoZ = -16; desplazamientoZ <= 16 && !hayBiomaApto; desplazamientoZ += 8) {
                    if (desplazamientoX == 0 && desplazamientoZ == 0) {
                        continue;
                    }

                    BlockPos posicionVecina = posicionOrigen.offset(desplazamientoX, 0, desplazamientoZ);
                    Holder<Biome> biomaVecino = mundo.getUncachedNoiseBiome(
                            QuartPos.fromBlock(posicionVecina.getX()),
                            QuartPos.fromBlock(posicionVecina.getY()),
                            QuartPos.fromBlock(posicionVecina.getZ()));

                    if (biomaVecino.is(BIOMAS_FRIOS) || biomaVecino.is(BOSQUES_DE_ABEDUL)) {
                        hayBiomaApto = true;
                    }
                }
            }

            if (!hayBiomaApto) {
                return false;
            }
        }

        int intentosPorParche = 128;
        int alcanceHorizontal = 7;
        int alcanceVertical = 3;
        boolean colocoBloque = false;

        for (int intento = 0; intento < intentosPorParche; intento++) {
            int desplazamientoX = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);
            int desplazamientoY = randomizador.nextInt(alcanceVertical) - randomizador.nextInt(alcanceVertical);
            int desplazamientoZ = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);

            BlockPos posicionIntento = posicionOrigen.offset(desplazamientoX, desplazamientoY, desplazamientoZ);
            BlockState bloqueIntento = mundo.getBlockState(posicionIntento);

            if (bloqueIntento.is(Blocks.GRASS_BLOCK)
                    || bloqueIntento.is(Blocks.COARSE_DIRT)
                    || bloqueIntento.is(Blocks.DIRT)) {
                BlockState bloqueNuevo = PROVEEDOR_BLOQUES.getState(randomizador, posicionIntento);

                // La grava y los adoquines solo se colocan si el objetivo tiene aire arriba.
                if ((bloqueNuevo.is(Blocks.GRAVEL)
                        || bloqueNuevo.is(Blocks.COBBLESTONE)
                        || bloqueNuevo.is(Blocks.MOSSY_COBBLESTONE))
                        && !mundo.getBlockState(posicionIntento.above()).isAir()) {
                    continue;
                }

                mundo.setBlock(posicionIntento, bloqueNuevo, 2);
                colocoBloque = true;
            }
        }

        return colocoBloque;
    }
}
