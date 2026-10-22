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

import java.util.Set;

/**
 * Charcos de la costa rocosa.
 *
 * Parche: reemplaza una roca, adoquin o grava por agua. Solo si tiene aire arriba,
 * un piso solido abajo y los 4 lados horizontales son roca/adoquin/grava o agua.
 */
public class StonyShorePuddleSoilFeature extends Feature<NoneFeatureConfiguration> {

    private static final Set<Block> SUELOS = Set.of(
            Blocks.STONE,
            Blocks.GRANITE,
            Blocks.DIORITE,
            Blocks.ANDESITE,
            Blocks.TUFF,
            Blocks.COBBLESTONE,
            Blocks.MOSSY_COBBLESTONE,
            Blocks.GRAVEL
    );

    public StonyShorePuddleSoilFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationPuddles.get()
                || !BiomasVanillaRenovadosConfig.CONFIG.generationStonyShorePuddles.get()) {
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

            BlockState bloqueArriba = mundo.getBlockState(posicionIntento.above());
            BlockState bloqueAbajo = mundo.getBlockState(posicionIntento.below());
            BlockState bloqueNorte = mundo.getBlockState(posicionIntento.north());
            BlockState bloqueSur = mundo.getBlockState(posicionIntento.south());
            BlockState bloqueEste = mundo.getBlockState(posicionIntento.east());
            BlockState bloqueOeste = mundo.getBlockState(posicionIntento.west());

            if (SUELOS.contains(bloqueIntento.getBlock())
                    && bloqueArriba.isAir()
                    && !bloqueAbajo.isAir()
                    && (SUELOS.contains(bloqueNorte.getBlock()) || bloqueNorte.is(Blocks.WATER))
                    && (SUELOS.contains(bloqueSur.getBlock()) || bloqueSur.is(Blocks.WATER))
                    && (SUELOS.contains(bloqueEste.getBlock()) || bloqueEste.is(Blocks.WATER))
                    && (SUELOS.contains(bloqueOeste.getBlock()) || bloqueOeste.is(Blocks.WATER))) {
                mundo.setBlock(posicionIntento, Blocks.WATER.defaultBlockState(), 2);
                colocoBloque = true;
            }
        }

        return colocoBloque;
    }
}
