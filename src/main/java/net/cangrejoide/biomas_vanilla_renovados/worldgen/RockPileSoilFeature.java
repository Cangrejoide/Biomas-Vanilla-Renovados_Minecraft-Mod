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
 * Apilado de rocas.
 *
 * Parche: sobre una roca natural (stone/andesite/granite/diorite/tuff), coloca la
 * misma especie en el aire de arriba si al menos 2 de los 4 vecinos horizontales de
 * la base son tambien de esa especie. No apila sobre adoquin ni grava.
 */
public class RockPileSoilFeature extends Feature<NoneFeatureConfiguration> {

    public RockPileSoilFeature(Codec<NoneFeatureConfiguration> codec) {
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

            if (mundo.getBlockState(posicionIntento).isAir() || mundo.getBlockState(posicionIntento).is(Blocks.WATER)) {
                BlockPos posicionBase = posicionIntento.below();
                BlockState bloqueBase = mundo.getBlockState(posicionBase);

                if (bloqueBase.is(Blocks.STONE)
                        || bloqueBase.is(Blocks.ANDESITE)
                        || bloqueBase.is(Blocks.GRANITE)
                        || bloqueBase.is(Blocks.DIORITE)
                        || bloqueBase.is(Blocks.TUFF)) {

                    int vecinosIguales = 0;
                    if (mundo.getBlockState(posicionBase.north()).is(bloqueBase.getBlock())) {
                        vecinosIguales++;
                    }
                    if (mundo.getBlockState(posicionBase.south()).is(bloqueBase.getBlock())) {
                        vecinosIguales++;
                    }
                    if (mundo.getBlockState(posicionBase.east()).is(bloqueBase.getBlock())) {
                        vecinosIguales++;
                    }
                    if (mundo.getBlockState(posicionBase.west()).is(bloqueBase.getBlock())) {
                        vecinosIguales++;
                    }

                    if (vecinosIguales >= 2) {
                        mundo.setBlock(posicionIntento, bloqueBase, 2);
                        colocoBloque = true;

                        // A veces genera dos, una arriba de la otra.
                        BlockState bloqueArriba = mundo.getBlockState(posicionIntento.above());
                        if (randomizador.nextInt(3) == 0
                                && (bloqueArriba.isAir() || bloqueArriba.is(Blocks.WATER))) {
                            mundo.setBlock(posicionIntento.above(), bloqueBase, 2);
                        }
                    }
                }
            }
        }

        return colocoBloque;
    }
}
