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
 * Adoquin de la costa, cerca del agua.
 *
 * Parche: reemplaza stone por adoquin (cobblestone / mossy_cobblestone). El agua se
 * chequea una sola vez en el origen (radio 2 horizontal + margen vertical, como el
 * musgo). El bloque de arriba debe ser aire o agua.
 */
public class CobblestoneWaterSoilFeature extends Feature<NoneFeatureConfiguration> {

    private static final WeightedStateProvider PROVEEDOR_BLOQUES = new WeightedStateProvider(
            SimpleWeightedRandomList.<BlockState>builder()
                    .add(Blocks.COBBLESTONE.defaultBlockState(), 3)
                    .add(Blocks.MOSSY_COBBLESTONE.defaultBlockState(), 1)
                    .build()
    );

    public CobblestoneWaterSoilFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationStonySoils.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        // Agua cerca del origen: se chequea una sola vez para todo el parche.
        boolean aguaCercaDelOrigen = false;
        for (int dx = -2; dx <= 2 && !aguaCercaDelOrigen; dx++) {
            for (int dz = -2; dz <= 2 && !aguaCercaDelOrigen; dz++) {
                for (int dy = -4; dy <= 1 && !aguaCercaDelOrigen; dy++) {
                    if ((dx != 0 || dz != 0)
                            && mundo.getBlockState(posicionOrigen.offset(dx, dy, dz)).is(Blocks.WATER)) {
                        aguaCercaDelOrigen = true;
                    }
                }
            }
        }
        if (!aguaCercaDelOrigen) {
            return false;
        }

        int intentos = 128;
        int diferencialXZ = 7;
        int diferencialY = 3;
        boolean colocoBloque = false;

        for (int i = 0; i < intentos; i++) {
            int offsetX = randomizador.nextInt(diferencialXZ) - randomizador.nextInt(diferencialXZ);
            int offsetY = randomizador.nextInt(diferencialY) - randomizador.nextInt(diferencialY);
            int offsetZ = randomizador.nextInt(diferencialXZ) - randomizador.nextInt(diferencialXZ);

            BlockPos posicionIntento = posicionOrigen.offset(offsetX, offsetY, offsetZ);
            BlockState bloqueIntento = mundo.getBlockState(posicionIntento);

            if (bloqueIntento.is(Blocks.STONE)) {
                BlockState bloqueArriba = mundo.getBlockState(posicionIntento.above());
                if (bloqueArriba.isAir() || bloqueArriba.is(Blocks.WATER)) {
                    mundo.setBlock(posicionIntento, PROVEEDOR_BLOQUES.getState(randomizador, posicionIntento), 2);
                    colocoBloque = true;
                }
            }
        }

        return colocoBloque;
    }
}
