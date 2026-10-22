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
        int radio = randomizador.nextInt(3) + 2;
        for (int x = -radio; x <= radio; x++) {
            for (int y = -radio; y <= radio; y++) {
                for (int z = -radio; z <= radio; z++) {
                    double distancia = Math.sqrt((double) (x * x + y * y + z * z));
                    double probabilidad = radio + 0.5 - distancia;
                    if (probabilidad <= 0.0) {
                        continue;
                    }
                    if (probabilidad < 1.0 && randomizador.nextDouble() >= probabilidad) {
                        continue;
                    }
                    BlockPos posicion = posicionOrigen.offset(x, y, z);
                    if (mundo.getBlockState(posicion).is(Blocks.GRASS_BLOCK)) {
                        mundo.setBlock(posicion, Blocks.PODZOL.defaultBlockState(), 2);
                    }
                }
            }
        }

        // --- Parche disperso en circulo (no en cuadrado) ---
        for (int intento = 0; intento < 16; intento++) {
            double angulo = randomizador.nextDouble() * Math.PI * 2.0;
            double distancia = Math.sqrt(randomizador.nextDouble()) * 6.0;
            int offsetX = (int) Math.round(Math.cos(angulo) * distancia);
            int offsetZ = (int) Math.round(Math.sin(angulo) * distancia);
            BlockPos posicion = posicionOrigen.offset(offsetX, 0, offsetZ);
            if (mundo.getBlockState(posicion).is(Blocks.GRASS_BLOCK)) {
                mundo.setBlock(posicion, Blocks.PODZOL.defaultBlockState(), 2);
            }
        }
    }
}
