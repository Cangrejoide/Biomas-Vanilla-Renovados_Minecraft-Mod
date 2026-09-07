package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;

public class ExtraTemperateGrassFeature extends Feature<NoneFeatureConfiguration> {

    private static final WeightedStateProvider PROVEEDOR_BLOQUES = new WeightedStateProvider(
            SimpleWeightedRandomList.<BlockState>builder()
                    .add(Blocks.SHORT_GRASS.defaultBlockState(), 5)
                    .add(Blocks.TALL_GRASS.defaultBlockState(), 1)
                    .build()
    );

    public ExtraTemperateGrassFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationExtraGrass.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        int intentos = 128;
        int diferencialXZ = 7;
        int diferencialY = 3;
        boolean colocoBloque = false;
        BlockState bloqueElegido = PROVEEDOR_BLOQUES.getState(randomizador, posicionOrigen);

        for (int i = 0; i < intentos; i++) {
            int offsetX = randomizador.nextInt(diferencialXZ) - randomizador.nextInt(diferencialXZ);
            int offsetZ = randomizador.nextInt(diferencialXZ) - randomizador.nextInt(diferencialXZ);
            int offsetY = randomizador.nextInt(diferencialY) - randomizador.nextInt(diferencialY);
            BlockPos posicionIntento = posicionOrigen.offset(offsetX, offsetY, offsetZ);

            if (mundo.getBlockState(posicionIntento).isAir()) {
                if (Blocks.SHORT_GRASS.defaultBlockState().canSurvive(mundo, posicionIntento)){
                    if (!mundo.getBlockState(posicionIntento.below()).is(Blocks.MYCELIUM)){
                        if (bloqueElegido.is(Blocks.SHORT_GRASS)){
                            mundo.setBlock(posicionIntento, bloqueElegido, 2);
                            colocoBloque = true;
                        } else if (mundo.getBlockState(posicionIntento.above()).isAir()) {
                            DoublePlantBlock.placeAt(mundo, bloqueElegido, posicionIntento, 2);
                            colocoBloque = true;
                        }
                    }
                }
            }
        }

        return colocoBloque;

    }

}
