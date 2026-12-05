package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;

/**
 * Mancha de podzol que aparece en la base de los abetos que crecen desde cuatro
 * brotes (2x2).
 *
 * NO es una Feature ni se registra ni se gatilla por config: se llama desde el
 * sapling. Imita el aspecto de las dos features que usa MCreator: una mancha
 * (blob) de radio 2..4 con borde difuminado mas un parche disperso en circulo.
 * Solo reemplaza grass_block.
 */
public class SprucePodzolPatch {

    public static void colocar(ServerLevel mundo, BlockPos posicionOrigen, RandomSource randomizador) {

        // --- Mancha (blob): radio 2..4 con borde difuminado (mas circular) ---
        int radioMancha = randomizador.nextInt(3) + 2;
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
            }
        }
    }
}
