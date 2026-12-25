package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/**
 * Parches de lirios de agua en PEQUEÑAS concentraciones.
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
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationLilyPads.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        int concentraciones = randomizador.nextInt(2, 4);   // 2 o 3 grupos
        boolean colocoLirio = false;

        for (int concentracion = 0; concentracion < concentraciones; concentracion++) {
            int centroX = randomizador.nextInt(9) - 4;
            int centroZ = randomizador.nextInt(9) - 4;

            // Buscar la superficie del agua en esa columna.
            BlockPos posicionSuperficie = null;
            for (int altura = 0; altura <= 16; altura++) {
                BlockPos posicionColumna = posicionOrigen.offset(centroX, altura, centroZ);
                if (mundo.getBlockState(posicionColumna).isAir()
                        && mundo.getBlockState(posicionColumna.below()).is(Blocks.WATER)) {
                    posicionSuperficie = posicionColumna;
                    break;
                }
            }
            if (posicionSuperficie == null) {
                continue;
            }

            // Grupo chico: unos pocos lirios alrededor del centro.
            int tamano = randomizador.nextInt(2, 4);        // 2 o 3 lirios
            for (int lirio = 0; lirio < tamano; lirio++) {
                int desplazamientoX = randomizador.nextInt(3) - 1;
                int desplazamientoZ = randomizador.nextInt(3) - 1;

                BlockPos posicionLirio = posicionSuperficie.offset(desplazamientoX, 0, desplazamientoZ);
                if (mundo.getBlockState(posicionLirio).isAir()
                        && mundo.getBlockState(posicionLirio.below()).is(Blocks.WATER)) {
                    mundo.setBlock(posicionLirio, Blocks.LILY_PAD.defaultBlockState(), 2);
                    colocoLirio = true;
                }
            }
        }

        return colocoLirio;
    }
}
