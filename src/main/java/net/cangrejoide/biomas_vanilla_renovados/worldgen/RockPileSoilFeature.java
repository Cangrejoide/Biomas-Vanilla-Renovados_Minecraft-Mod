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

    private final boolean costaRocosa;

    public RockPileSoilFeature(Codec<NoneFeatureConfiguration> codec, boolean costaRocosa) {
        super(codec);
        this.costaRocosa = costaRocosa;
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationRockPiles.get()) {
            return false;
        }

        // La instancia de la costa rocosa respeta ademas su flag propio.
        if (this.costaRocosa && !BiomasVanillaRenovadosConfig.CONFIG.generationStonyShoreRockPiles.get()) {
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
