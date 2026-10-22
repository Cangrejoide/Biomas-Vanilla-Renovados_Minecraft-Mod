package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;

/**
 * Suelo de piedra de la sabana ventosa.
 *
 * Parche (como la erosion): reemplaza grass_block / coarse_dirt por rocas.
 */
public class RockyGroundSoilFeature extends Feature<NoneFeatureConfiguration> {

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

        int intentos = 128;
        int diferencialXZ = 7;
        int diferencialY = 3;
        boolean colocoBloque = false;

        for (int i = 0; i < intentos; i++) {
            int offsetX = randomizador.nextInt(diferencialXZ) - randomizador.nextInt(diferencialXZ);
            int offsetY = randomizador.nextInt(diferencialY) - randomizador.nextInt(diferencialY);
            int offsetZ = randomizador.nextInt(diferencialXZ) - randomizador.nextInt(diferencialXZ);

            BlockPos posicionIntento = posicionOrigen.offset(offsetX, offsetY, offsetZ);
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
