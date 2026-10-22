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
 * Suelo de la costa rocosa (stony_shore).
 *
 * Parche con dos pasadas: reemplaza stone por rocas variadas y, ademas, apila rocas
 * en el aire (solo si abajo hay roca). La grava solo se coloca con aire arriba.
 */
public class RockySoilFeature extends Feature<NoneFeatureConfiguration> {

    private static final WeightedStateProvider PROVEEDOR_REEMPLAZO = new WeightedStateProvider(
            SimpleWeightedRandomList.<BlockState>builder()
                    .add(Blocks.ANDESITE.defaultBlockState(), 6)
                    .add(Blocks.GRANITE.defaultBlockState(), 6)
                    .add(Blocks.TUFF.defaultBlockState(), 5)
                    .add(Blocks.GRAVEL.defaultBlockState(), 4)
                    .add(Blocks.DIORITE.defaultBlockState(), 1)
                    .build()
    );

    public RockySoilFeature(Codec<NoneFeatureConfiguration> codec) {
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
                // Pasada 1: reemplazo de stone por rocas variadas (la grava solo con aire arriba).
                BlockState bloqueNuevo = PROVEEDOR_REEMPLAZO.getState(randomizador, posicionIntento);
                if (!bloqueNuevo.is(Blocks.GRAVEL) && !bloqueNuevo.is(Blocks.COBBLESTONE) && !bloqueNuevo.is(Blocks.MOSSY_COBBLESTONE)
                        || mundo.getBlockState(posicionIntento.above()).isAir() || mundo.getBlockState(posicionIntento.above()).is(Blocks.WATER)) {
                    if (i < 16){
                        mundo.setBlock(posicionIntento, bloqueNuevo, 2);
                        colocoBloque = true;
                    } else {
                        boolean bloqueCerca = false;
                        for (int ejeY = -1; ejeY <= 1; ejeY++){
                            for (int ejeX = -1; ejeX <= 1; ejeX++){
                                for (int ejeZ = -1; ejeZ <= 1; ejeZ++){
                                    if(mundo.getBlockState(posicionIntento.offset(ejeX, ejeY, ejeZ)) == bloqueNuevo){
                                        bloqueCerca = true;
                                    }
                                }
                            }
                        }
                        if(bloqueCerca){
                            mundo.setBlock(posicionIntento, bloqueNuevo, 2);
                            colocoBloque = true;
                        }
                    }

                }
            }
        }

        return colocoBloque;
    }
}
