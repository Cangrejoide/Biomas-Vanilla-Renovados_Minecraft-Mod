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
 * Suelo de podzol de los bosques (old-growth y taiga).
 *
 * Mancha + parche, igual que SprucePodzolPatch: una mancha (blob) de radio 2..6
 * mas un parche disperso. Solo reemplaza grass_block.
 */
public class PodzolForestSoilFeature extends Feature<NoneFeatureConfiguration> {

    public PodzolForestSoilFeature(Codec<NoneFeatureConfiguration> codec) {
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

        boolean colocoBloque = false;

        // --- Mancha (blob): radio 2..6 con borde difuminado (mas circular) ---
        int radioMancha = randomizador.nextInt(5) + 2;
        for (int desplazamientoX = -radioMancha; desplazamientoX <= radioMancha; desplazamientoX++) {
            for (int desplazamientoY = -radioMancha; desplazamientoY <= radioMancha; desplazamientoY++) {
                for (int desplazamientoZ = -radioMancha; desplazamientoZ <= radioMancha; desplazamientoZ++) {
                    double distanciaAlCentro = Math.sqrt(
                            desplazamientoX * desplazamientoX
                                    + desplazamientoY * desplazamientoY
                                    + desplazamientoZ * desplazamientoZ);
                    double probabilidad = radioMancha + 0.5 - distanciaAlCentro;

                    if (probabilidad <= 0.0) {
                        continue;
                    }
                    if (probabilidad < 1.0 && randomizador.nextDouble() >= probabilidad) {
                        continue;
                    }

                    BlockPos posicionMancha = posicionOrigen.offset(
                            desplazamientoX, desplazamientoY, desplazamientoZ);
                    if (mundo.getBlockState(posicionMancha).is(Blocks.GRASS_BLOCK)) {
                        mundo.setBlock(posicionMancha, Blocks.PODZOL.defaultBlockState(), 2);
                        colocoBloque = true;
                    }
                }
            }
        }

        // --- Parche disperso en circulo (no en cuadrado) ---
        for (int intento = 0; intento < 16; intento++) {
            double angulo = randomizador.nextDouble() * Math.PI * 2.0;
            double distanciaDelIntento = Math.sqrt(randomizador.nextDouble()) * 6.0;
            int desplazamientoX = (int) Math.round(Math.cos(angulo) * distanciaDelIntento);
            int desplazamientoZ = (int) Math.round(Math.sin(angulo) * distanciaDelIntento);
            BlockPos posicionIntento = posicionOrigen.offset(desplazamientoX, 0, desplazamientoZ);

            if (mundo.getBlockState(posicionIntento).is(Blocks.GRASS_BLOCK)) {
                mundo.setBlock(posicionIntento, Blocks.PODZOL.defaultBlockState(), 2);
                colocoBloque = true;
            }
        }

        return colocoBloque;
    }
}
