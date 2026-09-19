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

public class SoilErodedCaveWetFeature extends Feature<NoneFeatureConfiguration> {
    private static final WeightedStateProvider PROVEEDOR_BLOQUES = new WeightedStateProvider(
            SimpleWeightedRandomList.<BlockState>builder()
                    .add(Blocks.GRASS_BLOCK.defaultBlockState(), 5)
                    .add(Blocks.COARSE_DIRT.defaultBlockState(), 4)
                    .add(Blocks.GRAVEL.defaultBlockState(), 3)
                    .add(Blocks.COBBLESTONE.defaultBlockState(), 2)
                    .add(Blocks.MOSSY_COBBLESTONE.defaultBlockState(), 1)
                    .add(Blocks.MOSS_BLOCK.defaultBlockState(), 4)
                    .build()
    );

    public SoilErodedCaveWetFeature (Codec<NoneFeatureConfiguration> codec) { super(codec); }

    public boolean place (FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationErodedCaveSoils.get()){
            return false;
        }
        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        int intentos = 128;
        int diferencialXZ = 7;
        int diferencialY = 7;
        boolean colocoBloque = false;

        for (int i = 0; i < intentos; i++) {
            int offsetX = randomizador.nextInt(diferencialXZ) - randomizador.nextInt(diferencialXZ);
            int offsetZ = randomizador.nextInt(diferencialXZ) - randomizador.nextInt(diferencialXZ);
            int offsetY = randomizador.nextInt(diferencialY) - randomizador.nextInt(diferencialY);

            BlockPos posicionIntento = posicionOrigen.offset(offsetX, offsetY, offsetZ);
            BlockState bloqueIntento = mundo.getBlockState(posicionIntento);

            if (mundo.getBlockState(posicionIntento.above()).isAir()) {

                if (bloqueIntento.is(Blocks.STONE)
                        || bloqueIntento.is(Blocks.ANDESITE)
                        || bloqueIntento.is(Blocks.DIORITE)
                        || bloqueIntento.is(Blocks.GRANITE)) {

                    if (mundo.getBlockState(posicionOrigen.offset(offsetX, offsetY-2, offsetZ+3)).is(Blocks.STONE)
                            || mundo.getBlockState(posicionOrigen.offset(offsetX, offsetY-2, offsetZ+3)).is(Blocks.ANDESITE)
                            || mundo.getBlockState(posicionOrigen.offset(offsetX, offsetY-2, offsetZ+1)).is(Blocks.DIORITE)
                            || mundo.getBlockState(posicionOrigen.offset(offsetX, offsetY-2, offsetZ+1)).is(Blocks.GRANITE)
                            ||
                            mundo.getBlockState(posicionOrigen.offset(offsetX+3, offsetY-2, offsetZ)).is(Blocks.STONE)
                            || mundo.getBlockState(posicionOrigen.offset(offsetX+3, offsetY-2, offsetZ)).is(Blocks.ANDESITE)
                            || mundo.getBlockState(posicionOrigen.offset(offsetX+3, offsetY-2, offsetZ)).is(Blocks.DIORITE)
                            || mundo.getBlockState(posicionOrigen.offset(offsetX+3, offsetY-2, offsetZ)).is(Blocks.GRANITE)
                            ||
                            mundo.getBlockState(posicionOrigen.offset(offsetX, offsetY-2, offsetZ-3)).is(Blocks.STONE)
                            || mundo.getBlockState(posicionOrigen.offset(offsetX, offsetY-2, offsetZ-3)).is(Blocks.ANDESITE)
                            || mundo.getBlockState(posicionOrigen.offset(offsetX, offsetY-2, offsetZ-3)).is(Blocks.DIORITE)
                            || mundo.getBlockState(posicionOrigen.offset(offsetX, offsetY-2, offsetZ-3)).is(Blocks.GRANITE)
                            ||
                            mundo.getBlockState(posicionOrigen.offset(offsetX-3, offsetY-2, offsetZ)).is(Blocks.STONE)
                            || mundo.getBlockState(posicionOrigen.offset(offsetX-3, offsetY-2, offsetZ)).is(Blocks.ANDESITE)
                            || mundo.getBlockState(posicionOrigen.offset(offsetX-3, offsetY-2, offsetZ)).is(Blocks.DIORITE)
                            || mundo.getBlockState(posicionOrigen.offset(offsetX-3, offsetY-2, offsetZ)).is(Blocks.GRANITE)){

                        BlockState bloqueElegido = PROVEEDOR_BLOQUES.getState(randomizador, posicionIntento);

                        mundo.setBlock(posicionIntento, bloqueElegido, 2);
                        colocoBloque = true;

                    }

                }
            }

        }




        return colocoBloque;
    }
}
