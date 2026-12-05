package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.tags.BiomeTags;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.neoforged.neoforge.common.Tags;

public class WaterErodedTemperateSoilFeature extends Feature<NoneFeatureConfiguration> {
    private static final WeightedStateProvider PROVEEDOR_BLOQUES = new WeightedStateProvider(
            SimpleWeightedRandomList.<BlockState>builder()
                    .add(Blocks.SAND.defaultBlockState(), 6)
                    .add(Blocks.GRAVEL.defaultBlockState(), 5)
                    .build()
    );

    public WaterErodedTemperateSoilFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationWaterErosion.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        int intentosPorParche = 128;
        int alcanceHorizontal = randomizador.nextInt(3, 7);
        int alcanceVertical = 3;
        boolean colocoBloque = false;

        // Solo cuenta el agua de rio u oceano, no la de estanques, lagos interiores ni pantanos.
        int[] direccionesX = {0, 5, 0, -5};
        int[] direccionesZ = {5, 0, -5, 0};
        boolean hayAguaDeRioUOceano = false;

        for (int direccion = 0; direccion < 4; direccion++) {
            BlockPos posicionAgua = posicionOrigen.offset(direccionesX[direccion], 0, direccionesZ[direccion]);

            if (!mundo.getBlockState(posicionAgua).is(Blocks.WATER)) {
                continue;
            }

            Holder<Biome> biomaAgua = mundo.getUncachedNoiseBiome(
                    QuartPos.fromBlock(posicionAgua.getX()),
                    QuartPos.fromBlock(posicionAgua.getY()),
                    QuartPos.fromBlock(posicionAgua.getZ()));

            if (biomaAgua.is(BiomeTags.IS_RIVER) || biomaAgua.is(BiomeTags.IS_OCEAN)) {
                hayAguaDeRioUOceano = true;
            }
        }

        if (hayAguaDeRioUOceano) {
            for (int intento = 0; intento < intentosPorParche; intento++) {
                int desplazamientoX = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);
                int desplazamientoZ = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);
                int desplazamientoY = randomizador.nextInt(alcanceVertical) - randomizador.nextInt(alcanceVertical);

                BlockPos posicionIntento = posicionOrigen.offset(desplazamientoX, desplazamientoY, desplazamientoZ);
                BlockState bloqueIntento = mundo.getBlockState(posicionIntento);

                if (bloqueIntento.is(Blocks.GRASS_BLOCK)
                        || bloqueIntento.is(Blocks.DIRT)
                        || bloqueIntento.is(Blocks.PODZOL)
                        || bloqueIntento.is(Blocks.COARSE_DIRT)) {

                    // No erosionar los bordes de pantanos.
                    Holder<Biome> biomaIntento = mundo.getUncachedNoiseBiome(
                            QuartPos.fromBlock(posicionIntento.getX()),
                            QuartPos.fromBlock(posicionIntento.getY()),
                            QuartPos.fromBlock(posicionIntento.getZ()));

                    if (biomaIntento.is(Tags.Biomes.IS_SWAMP)) {
                        continue;
                    }

                    BlockState bloqueElegido = PROVEEDOR_BLOQUES.getState(randomizador, posicionIntento);

                    mundo.setBlock(posicionIntento, bloqueElegido, 2);
                    colocoBloque = true;

                }

            }
        }

        return colocoBloque;
    }
}
