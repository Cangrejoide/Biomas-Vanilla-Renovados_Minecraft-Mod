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
 * Roca a tierra.
 *
 * Parche: reemplaza la superficie rocosa (stone/granite/diorite/andesite/tuff/
 * cobblestone/mossy_cobblestone) por tierra (coarse_dirt / grass_block), con aire
 * arriba y a lo sumo un lado horizontal con aire.
 */
public class DirtSoilFeature extends Feature<NoneFeatureConfiguration> {

    private static final WeightedStateProvider PROVEEDOR_BLOQUES = new WeightedStateProvider(
            SimpleWeightedRandomList.<BlockState>builder()
                    .add(Blocks.COARSE_DIRT.defaultBlockState(), 1)
                    .add(Blocks.GRASS_BLOCK.defaultBlockState(), 2)
                    .build()
    );

    public DirtSoilFeature(Codec<NoneFeatureConfiguration> codec) {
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

        int intentosPorParche = 128;
        int alcanceHorizontal = 5;
        int alcanceVertical = 3;
        boolean colocoBloque = false;

        for (int intento = 0; intento < intentosPorParche; intento++) {
            int desplazamientoX = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);
            int desplazamientoY = randomizador.nextInt(alcanceVertical) - randomizador.nextInt(alcanceVertical);
            int desplazamientoZ = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);

            BlockPos posicionIntento = posicionOrigen.offset(desplazamientoX, desplazamientoY, desplazamientoZ);
            BlockState bloqueIntento = mundo.getBlockState(posicionIntento);

            int ladosConAire = 0;
            if (mundo.getBlockState(posicionIntento.north()).isAir()) {
                ladosConAire++;
            }
            if (mundo.getBlockState(posicionIntento.south()).isAir()) {
                ladosConAire++;
            }
            if (mundo.getBlockState(posicionIntento.east()).isAir()) {
                ladosConAire++;
            }
            if (mundo.getBlockState(posicionIntento.west()).isAir()) {
                ladosConAire++;
            }

            if ((bloqueIntento.is(Blocks.STONE)
                    || bloqueIntento.is(Blocks.GRANITE)
                    || bloqueIntento.is(Blocks.DIORITE)
                    || bloqueIntento.is(Blocks.ANDESITE)
                    || bloqueIntento.is(Blocks.TUFF)
                    || bloqueIntento.is(Blocks.COBBLESTONE)
                    || bloqueIntento.is(Blocks.MOSSY_COBBLESTONE))
                    && mundo.getBlockState(posicionIntento.above()).isAir()
                    && ladosConAire <= 1) {
                mundo.setBlock(posicionIntento, PROVEEDOR_BLOQUES.getState(randomizador, posicionIntento), 2);
                colocoBloque = true;
            }
        }

        return colocoBloque;
    }
}
