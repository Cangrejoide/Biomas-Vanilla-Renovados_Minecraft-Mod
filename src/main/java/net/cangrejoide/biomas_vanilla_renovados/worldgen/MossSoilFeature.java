package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/**
 * Musgo y alfombras de musgo en suelos cerca del agua.
 *
 * Primero coloca bloques de musgo (reemplazando rocas, adoquines y grass_block)
 * y después alfombras sobre cualquier bloque que las sostenga, incluido el musgo
 * recién colocado. Las dos pasadas son independientes: la alfombra no necesita
 * que la primera haya colocado algo.
 *
 * Mapa del flujo:
 * 1. Gate de configuración.
 * 2. Agua cerca del origen (se comprueba una sola vez).
 * 3. Pasada de bloques de musgo.
 * 4. Pasada de alfombras de musgo.
 */
public class MossSoilFeature extends Feature<NoneFeatureConfiguration> {

    private final boolean costaRocosa;

    public MossSoilFeature(Codec<NoneFeatureConfiguration> codec, boolean costaRocosa) {
        super(codec);
        this.costaRocosa = costaRocosa;
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        // 1. Gate de configuración.
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationDirtSoils.get()) {
            return false;
        }

        // La instancia de la costa rocosa respeta además su flag propio.
        if (this.costaRocosa && !BiomasVanillaRenovadosConfig.CONFIG.generationStonyShoreDirtSoils.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        // 2. Agua cerca del origen: se comprueba una sola vez para todo el parche.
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

        // 3. Bloques de musgo: reemplazan solo la lista permitida y con aire arriba.
        for (int intento = 0; intento < intentosPorParche; intento++) {
            int desplazamientoX = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);
            int desplazamientoY = randomizador.nextInt(alcanceVertical) - randomizador.nextInt(alcanceVertical);
            int desplazamientoZ = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);

            BlockPos posicionIntento = posicionOrigen.offset(desplazamientoX, desplazamientoY, desplazamientoZ);
            BlockState bloqueIntento = mundo.getBlockState(posicionIntento);

            if ((bloqueIntento.is(Blocks.STONE)
                    || bloqueIntento.is(Blocks.GRANITE)
                    || bloqueIntento.is(Blocks.DIORITE)
                    || bloqueIntento.is(Blocks.ANDESITE)
                    || bloqueIntento.is(Blocks.TUFF)
                    || bloqueIntento.is(Blocks.COBBLESTONE)
                    || bloqueIntento.is(Blocks.MOSSY_COBBLESTONE)
                    || bloqueIntento.is(Blocks.GRASS_BLOCK))
                    && mundo.getBlockState(posicionIntento.above()).isAir()) {

                mundo.setBlock(posicionIntento, Blocks.MOSS_BLOCK.defaultBlockState(), 2);
                colocoBloque = true;
            }
        }

        // 4. Alfombras: en el aire, sobre cualquier bloque que las sostenga. Puede
        //    apoyarse en el musgo que acaba de colocar la pasada anterior.
        boolean colocoAlfombra = false;

        for (int intento = 0; intento < intentosPorParche; intento++) {
            int desplazamientoX = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);
            int desplazamientoY = randomizador.nextInt(alcanceVertical) - randomizador.nextInt(alcanceVertical);
            int desplazamientoZ = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);

            BlockPos posicionIntento = posicionOrigen.offset(desplazamientoX, desplazamientoY, desplazamientoZ);
            BlockState bloqueIntento = mundo.getBlockState(posicionIntento);

            if (bloqueIntento.isAir()
                    && Block.canSupportRigidBlock(mundo, posicionIntento.below())) {

                mundo.setBlock(posicionIntento, Blocks.MOSS_CARPET.defaultBlockState(), 2);
                colocoAlfombra = true;
            }
        }

        return colocoBloque || colocoAlfombra;
    }
}
