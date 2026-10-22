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
        int radio = randomizador.nextInt(5) + 2;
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
                        colocoBloque = true;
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
                colocoBloque = true;
            }
        }

        return colocoBloque;
    }
}
