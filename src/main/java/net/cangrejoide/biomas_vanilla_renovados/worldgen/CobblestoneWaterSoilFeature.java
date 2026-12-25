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
 * Adoquín de la costa, cerca del agua.
 *
 * Parche: reemplaza stone por adoquín (cobblestone / mossy_cobblestone). El agua se
 * comprueba una sola vez en el origen (radio 2 horizontal + margen vertical, como el
 * musgo). El bloque de arriba debe ser aire o agua.
 */
public class CobblestoneWaterSoilFeature extends Feature<NoneFeatureConfiguration> {

    private static final WeightedStateProvider PROVEEDOR_BLOQUES = new WeightedStateProvider(
            SimpleWeightedRandomList.<BlockState>builder()
                    .add(Blocks.COBBLESTONE.defaultBlockState(), 3)
                    .add(Blocks.MOSSY_COBBLESTONE.defaultBlockState(), 1)
                    .build()
    );

    public CobblestoneWaterSoilFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationStonySoils.get()) {
            return false;
        }

        // Solo se usa en la costa rocosa: respeta su flag propio.
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationStonyShoreStonySoils.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        // Agua cerca del origen: se comprueba una sola vez para todo el parche.
        boolean aguaCercaDelOrigen = false;
        for (int desplazamientoX = -2; desplazamientoX <= 2 && !aguaCercaDelOrigen; desplazamientoX++) {
            for (int desplazamientoZ = -2; desplazamientoZ <= 2 && !aguaCercaDelOrigen; desplazamientoZ++) {
                for (int desplazamientoY = -4; desplazamientoY <= 1 && !aguaCercaDelOrigen; desplazamientoY++) {
                    BlockPos posicionAgua = posicionOrigen.offset(
                            desplazamientoX, desplazamientoY, desplazamientoZ);

                    if ((desplazamientoX != 0 || desplazamientoZ != 0)
                            && mundo.getBlockState(posicionAgua).is(Blocks.WATER)) {
                        aguaCercaDelOrigen = true;
                    }
                }
            }
        }
        if (!aguaCercaDelOrigen) {
            return false;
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

            if (bloqueIntento.is(Blocks.STONE)) {
                BlockState bloqueArriba = mundo.getBlockState(posicionIntento.above());
                if (bloqueArriba.isAir() || bloqueArriba.is(Blocks.WATER)) {
                    mundo.setBlock(posicionIntento, PROVEEDOR_BLOQUES.getState(randomizador, posicionIntento), 2);
                    colocoBloque = true;
                }
            }
        }

        return colocoBloque;
    }
}
