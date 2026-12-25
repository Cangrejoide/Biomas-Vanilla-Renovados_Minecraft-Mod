package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/**
 * Parche que reemplaza columnas de bloques de nieve por hielo comprimido.
 *
 * Mapa del flujo:
 * 1. Gate de configuración.
 * 2. Intentos alrededor del origen: se busca un bloque de nieve.
 * 3. Se baja hasta el bloque de nieve que apoya sobre hielo comprimido.
 * 4. Se reemplaza esa columna de nieve por packed_ice, hacia arriba, hasta el primer
 *    bloque que no sea nieve.
 * 5. Se saca la capa de nieve que tapa la columna, si la hay.
 * 6. Una de cada tres veces se agrega otro packed_ice arriba, si queda aire.
 */
public class SnowIcePileFeature extends Feature<NoneFeatureConfiguration> {

    public SnowIcePileFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        // 1. Gate de configuración.
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationIcePiles.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        int intentosPorParche = 128;
        int alcanceHorizontal = 7;
        int alcanceVertical = 3;
        boolean colocoBloque = false;

        // 2. Intentos alrededor del origen.
        for (int intento = 0; intento < intentosPorParche; intento++) {
            int desplazamientoX = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);
            int desplazamientoY = randomizador.nextInt(alcanceVertical) - randomizador.nextInt(alcanceVertical);
            int desplazamientoZ = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);

            BlockPos posicionIntento = posicionOrigen.offset(desplazamientoX, desplazamientoY, desplazamientoZ);

            if (mundo.getBlockState(posicionIntento).is(Blocks.SNOW_BLOCK)) {
                // 3. Bajar hasta el bloque de nieve que apoya sobre hielo comprimido.
                BlockPos posicionFondo = posicionIntento;

                while (mundo.getBlockState(posicionFondo.below()).is(Blocks.SNOW_BLOCK)) {
                    posicionFondo = posicionFondo.below();
                }

                if (mundo.getBlockState(posicionFondo.below()).is(Blocks.PACKED_ICE)) {
                    // 4. Subir reemplazando toda la columna de nieve por packed_ice.
                    BlockPos posicionConversion = posicionFondo;

                    while (mundo.getBlockState(posicionConversion).is(Blocks.SNOW_BLOCK)) {
                        mundo.setBlock(posicionConversion, Blocks.PACKED_ICE.defaultBlockState(), 2);
                        posicionConversion = posicionConversion.above();
                    }

                    // 5. La capa de nieve que tapa la columna se saca para que se vea el hielo.
                    //    La coloca freeze_top_layer en el mismo paso, antes que esta feature.
                    BlockState estadoArriba = mundo.getBlockState(posicionConversion);

                    if (estadoArriba.is(Blocks.SNOW)) {
                        mundo.setBlock(posicionConversion, Blocks.AIR.defaultBlockState(), 2);
                    }

                    // 6. Una de cada tres veces se agrega otro hielo comprimido arriba.
                    if (randomizador.nextInt(3) == 0 && mundo.getBlockState(posicionConversion).isAir()) {
                        mundo.setBlock(posicionConversion, Blocks.PACKED_ICE.defaultBlockState(), 2);
                    }

                    colocoBloque = true;
                }
            }
        }

        return colocoBloque;
    }
}
