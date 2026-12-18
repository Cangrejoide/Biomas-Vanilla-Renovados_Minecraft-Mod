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
 * Adoquín de la costa, sobre rocas expuestas.
 *
 * Parche: reemplaza stone por adoquín (cobblestone / mossy_cobblestone) solo si el
 * bloque está expuesto: tiene aire arriba y aire en al menos uno de sus 4 lados
 * horizontales.
 */
public class  CobblestoneExposedSoilFeature extends Feature<NoneFeatureConfiguration> {

    private static final WeightedStateProvider PROVEEDOR_BLOQUES = new WeightedStateProvider(
            SimpleWeightedRandomList.<BlockState>builder()
                    .add(Blocks.COBBLESTONE.defaultBlockState(), 3)
                    .add(Blocks.MOSSY_COBBLESTONE.defaultBlockState(), 1)
                    .build()
    );

    public CobblestoneExposedSoilFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationStonySoils.get()) {
            return false;
        }

        // Solo se usa en la costa rocosa: respeta su flag propio.
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationStonyShoreStonySoils.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        int intentosPorParche = 128;
        int alcanceHorizontal = 7;
        int alcanceVertical = 3;
        boolean colocoBloque = false;

        for (int intento = 0; intento < intentosPorParche; intento++) {
            int desplazamientoX = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);
            int desplazamientoY = randomizador.nextInt(alcanceVertical) - randomizador.nextInt(alcanceVertical);
            int desplazamientoZ = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);

            BlockPos posicionIntento = posicionOrigen.offset(desplazamientoX, desplazamientoY, desplazamientoZ);
            BlockState bloqueIntento = mundo.getBlockState(posicionIntento);

            if (bloqueIntento.is(Blocks.STONE)
                    && (mundo.getBlockState(posicionIntento.above()).isAir() || mundo.getBlockState(posicionIntento.above()).is(Blocks.WATER))
                    && (mundo.getBlockState(posicionIntento.north()).isAir()
                        || mundo.getBlockState(posicionIntento.south()).isAir()
                        || mundo.getBlockState(posicionIntento.east()).isAir()
                        || mundo.getBlockState(posicionIntento.west()).isAir()
                        || mundo.getBlockState(posicionIntento.north()).is(Blocks.WATER)
                        || mundo.getBlockState(posicionIntento.south()).is(Blocks.WATER)
                        || mundo.getBlockState(posicionIntento.east()).is(Blocks.WATER)
                        || mundo.getBlockState(posicionIntento.west()).is(Blocks.WATER))) {
                mundo.setBlock(posicionIntento, PROVEEDOR_BLOQUES.getState(randomizador, posicionIntento), 2);
                colocoBloque = true;
            }
        }

        return colocoBloque;
    }
}
