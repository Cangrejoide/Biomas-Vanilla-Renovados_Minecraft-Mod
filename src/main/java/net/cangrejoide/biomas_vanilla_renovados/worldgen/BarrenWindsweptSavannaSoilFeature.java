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
 * Tierra esteril de la sabana ventosa. Mancha (radio 7) + parche.
 * Reemplaza grass_block por tierra esteril (coarse_dirt / packed_mud).
 */
public class BarrenWindsweptSavannaSoilFeature extends Feature<NoneFeatureConfiguration> {

    private static final WeightedStateProvider PROVEEDOR_BLOQUES = new WeightedStateProvider(
            SimpleWeightedRandomList.<BlockState>builder()
                    .add(Blocks.COARSE_DIRT.defaultBlockState(), 2)
                    .add(Blocks.PACKED_MUD.defaultBlockState(), 1)
                    .build()
    );

    public BarrenWindsweptSavannaSoilFeature(Codec<NoneFeatureConfiguration> codec) {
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

        int radioMancha = 7;
        boolean colocoBloque = false;

        // --- Mancha (blob) con borde difuminado ---
        for (int x = -radioMancha; x <= radioMancha; x++) {
            for (int y = -radioMancha; y <= radioMancha; y++) {
                for (int z = -radioMancha; z <= radioMancha; z++) {
                    double distancia = Math.sqrt((double) (x * x + y * y + z * z));
                    double probabilidad = radioMancha + 0.5 - distancia;
                    if (probabilidad <= 0.0) {
                        continue;
                    }
                    if (probabilidad < 1.0 && randomizador.nextDouble() >= probabilidad) {
                        continue;
                    }
                    BlockPos posicion = posicionOrigen.offset(x, y, z);
                    if (mundo.getBlockState(posicion).is(Blocks.GRASS_BLOCK)) {
                        mundo.setBlock(posicion, PROVEEDOR_BLOQUES.getState(randomizador, posicion), 2);
                        colocoBloque = true;
                    }
                }
            }
        }

        // --- Parche disperso en circulo ---
        for (int intento = 0; intento < 16; intento++) {
            double angulo = randomizador.nextDouble() * Math.PI * 2.0;
            double distancia = Math.sqrt(randomizador.nextDouble()) * 6.0;
            int offsetX = (int) Math.round(Math.cos(angulo) * distancia);
            int offsetZ = (int) Math.round(Math.sin(angulo) * distancia);
            BlockPos posicion = posicionOrigen.offset(offsetX, 0, offsetZ);
            if (mundo.getBlockState(posicion).is(Blocks.GRASS_BLOCK)) {
                mundo.setBlock(posicion, PROVEEDOR_BLOQUES.getState(randomizador, posicion), 2);
                colocoBloque = true;
            }
        }

        return colocoBloque;
    }
}
