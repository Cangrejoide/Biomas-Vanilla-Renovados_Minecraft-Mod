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
 * Alfombra de musgo (moss_carpet) en suelos cerca del agua.
 *
 * Una sola clase para todos los biomas (costa rocosa, manglar, pantano): coloca
 * moss_carpet en el aire, sobre un bloque que pueda sostenerlo. El agua se chequea
 * una sola vez, en el origen (radio 2): si el origen no esta cerca del agua, no se
 * genera nada. La alfombra no reemplaza nada, asi que no restringe el bloque de abajo.
 */
public class MossCarpetSoilFeature extends Feature<NoneFeatureConfiguration> {

    public MossCarpetSoilFeature(Codec<NoneFeatureConfiguration> codec) {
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

        // Agua cerca del origen: se chequea una sola vez para todo el parche. Se mira
        // una caja con margen vertical (la costa es una pendiente), no solo el Y del origen.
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

            BlockPos posicionObjetivo = posicionOrigen.offset(offsetX, offsetY, offsetZ);
            BlockState bloqueObjetivo = mundo.getBlockState(posicionObjetivo);

            if (bloqueObjetivo.isAir()
                    && Block.canSupportRigidBlock(mundo, posicionObjetivo.below())) {

                mundo.setBlock(posicionObjetivo, Blocks.MOSS_CARPET.defaultBlockState(), 2);
                colocoBloque = true;
            }
        }

        return colocoBloque;
    }
}
