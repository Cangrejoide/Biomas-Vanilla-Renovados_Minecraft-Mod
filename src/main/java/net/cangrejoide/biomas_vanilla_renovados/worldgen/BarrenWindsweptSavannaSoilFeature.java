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
                        mundo.setBlock(posicionMancha,
                                PROVEEDOR_BLOQUES.getState(randomizador, posicionMancha), 2);
                        colocoBloque = true;
                    }
                }
            }
        }

        // --- Parche disperso en circulo ---
        for (int intento = 0; intento < 16; intento++) {
            double angulo = randomizador.nextDouble() * Math.PI * 2.0;
            double distanciaDelIntento = Math.sqrt(randomizador.nextDouble()) * 6.0;
            int desplazamientoX = (int) Math.round(Math.cos(angulo) * distanciaDelIntento);
            int desplazamientoZ = (int) Math.round(Math.sin(angulo) * distanciaDelIntento);
            BlockPos posicionIntento = posicionOrigen.offset(desplazamientoX, 0, desplazamientoZ);

            if (mundo.getBlockState(posicionIntento).is(Blocks.GRASS_BLOCK)) {
                mundo.setBlock(posicionIntento,
                        PROVEEDOR_BLOQUES.getState(randomizador, posicionIntento), 2);
                colocoBloque = true;
            }
        }

        return colocoBloque;
    }
}
