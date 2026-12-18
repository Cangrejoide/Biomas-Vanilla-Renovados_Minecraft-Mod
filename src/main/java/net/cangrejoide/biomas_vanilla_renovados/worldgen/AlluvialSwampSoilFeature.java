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
 * Suelo aluvial del pantano. Parche que reemplaza tierra (dirt) y césped (grass_block)
 * por barro (mud) o musgo (moss_block), elegidos al azar con peso.
 *
 * El musgo solo se coloca si hay aire arriba; el barro no tiene condición (por eso el
 * musgo queda en la superficie y el barro rellena también el subsuelo).
 */
public class AlluvialSwampSoilFeature extends Feature<NoneFeatureConfiguration> {

    private static final WeightedStateProvider PROVEEDOR_BLOQUES = new WeightedStateProvider(
            SimpleWeightedRandomList.<BlockState>builder()
                    .add(Blocks.MUD.defaultBlockState(), 3)
                    .add(Blocks.MOSS_BLOCK.defaultBlockState(), 1)
                    .build()
    );

    public AlluvialSwampSoilFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationDirtSoils.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        // Agua cerca del origen: se comprueba una sola vez para todo el parche. Se mira
        // una caja con margen vertical (el piso es irregular), no solo el Y del origen.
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

            if (bloqueIntento.is(Blocks.GRASS_BLOCK) || bloqueIntento.is(Blocks.DIRT)) {
                BlockState bloqueElegido = PROVEEDOR_BLOQUES.getState(randomizador, posicionIntento);

                if (bloqueElegido.is(Blocks.MOSS_BLOCK)
                        && !mundo.getBlockState(posicionIntento.above()).isAir()) {
                    continue;
                }

                mundo.setBlock(posicionIntento, bloqueElegido, 2);
                colocoBloque = true;
            }
        }

        return colocoBloque;
    }
}
