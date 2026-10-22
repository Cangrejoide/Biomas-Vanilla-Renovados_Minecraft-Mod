package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/**
 * Parches de lirios de agua en PEQUENAS concentraciones.
 *
 * En vez de una alfombra densa (que corta el paso en barco), coloca unos pocos
 * grupos chicos de lirios sobre la superficie del agua.
 *
 * El origen viene con heightmap OCEAN_FLOOR (el fondo); se busca la superficie
 * del agua escaneando hacia arriba.
 */
public class LilyPadsFeature extends Feature<NoneFeatureConfiguration> {

    public LilyPadsFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        int concentraciones = randomizador.nextInt(2, 4);   // 2 o 3 grupos
        boolean colocoLirio = false;

        for (int concentracion = 0; concentracion < concentraciones; concentracion++) {
            int centroX = randomizador.nextInt(9) - 4;
            int centroZ = randomizador.nextInt(9) - 4;

            // Buscar la superficie del agua en esa columna.
            BlockPos superficie = null;
            for (int altura = 0; altura <= 16; altura++) {
                BlockPos posicion = posicionOrigen.offset(centroX, altura, centroZ);
                if (mundo.getBlockState(posicion).isAir()
                        && mundo.getBlockState(posicion.below()).is(Blocks.WATER)) {
                    superficie = posicion;
                    break;
                }
            }
            if (superficie == null) {
                continue;
            }

            // Grupo chico: unos pocos lirios alrededor del centro.
            int tamano = randomizador.nextInt(2, 4);        // 2 o 3 lirios
            for (int lirio = 0; lirio < tamano; lirio++) {
                int offsetX = randomizador.nextInt(3) - 1;
                int offsetZ = randomizador.nextInt(3) - 1;

                BlockPos posicion = superficie.offset(offsetX, 0, offsetZ);
                if (mundo.getBlockState(posicion).isAir()
                        && mundo.getBlockState(posicion.below()).is(Blocks.WATER)) {
                    mundo.setBlock(posicion, Blocks.LILY_PAD.defaultBlockState(), 2);
                    colocoLirio = true;
                }
            }
        }

        return colocoLirio;
    }
}
