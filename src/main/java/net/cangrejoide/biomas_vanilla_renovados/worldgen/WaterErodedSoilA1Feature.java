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

public class WaterErodedSoilA1Feature extends Feature<NoneFeatureConfiguration> {

    // 1. Reutilizamos el proveedor ponderado de Mojang de forma estática y fija
    private static final WeightedStateProvider PROVEEDOR_BLOQUES = new WeightedStateProvider(
            SimpleWeightedRandomList.<BlockState>builder()
                    .add(Blocks.SAND.defaultBlockState(), 6)
                    .add(Blocks.GRAVEL.defaultBlockState(), 5)      // Mayor probabilidad: Grava
                    .build()
    );

    public WaterErodedSoilA1Feature(Codec<NoneFeatureConfiguration> codec) {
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

        // Configuración fija del parche (Reutilizamos los valores típicos de un random_patch)
        int intentos = 128;
        int diferencialXZ = randomizador.nextInt(3, 7);
        int diferencialY = 3;
        boolean colocoBloque = false;

        if (mundo.getBlockState(posicionOrigen.offset(0, 0, 5)).is(Blocks.WATER)
                || mundo.getBlockState(posicionOrigen.offset(5, 0, 0)).is(Blocks.WATER)
                || mundo.getBlockState(posicionOrigen.offset(0, 0, -5)).is(Blocks.WATER)
                || mundo.getBlockState(posicionOrigen.offset( -5, 0, 0)).is(Blocks.WATER)){
            for (int i = 0; i < intentos; i++) {
                int offsetX = randomizador.nextInt(diferencialXZ) - randomizador.nextInt(diferencialXZ);
                int offsetZ = randomizador.nextInt(diferencialXZ) - randomizador.nextInt(diferencialXZ);
                int offsetY = randomizador.nextInt(diferencialY) - randomizador.nextInt(diferencialY);

                BlockPos posicionIntento = posicionOrigen.offset(offsetX, offsetY, offsetZ);


                BlockState bloqueIntento = mundo.getBlockState(posicionIntento);
                if (bloqueIntento.is(Blocks.GRASS_BLOCK)
                        || bloqueIntento.is(Blocks.DIRT)
                        || bloqueIntento.is(Blocks.PODZOL)
                        || bloqueIntento.is(Blocks.COARSE_DIRT)) {

                    BlockState bloqueElegido = PROVEEDOR_BLOQUES.getState(randomizador, posicionIntento);

                    mundo.setBlock(posicionIntento, bloqueElegido, 2);
                    colocoBloque = true;

                }

            }
        }

        return colocoBloque;
    }
}
