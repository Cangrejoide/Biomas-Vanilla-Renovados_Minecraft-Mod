package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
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

    @Override
    public boolean place (FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationErodedCaveSoils.get()){
            return false;
        }
        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        int intentosPorParche = 128;
        int alcanceHorizontal = 7;
        int alcanceVertical = 7;
        boolean colocoBloque = false;
        int chunkOrigenX = SectionPos.blockToSectionCoord(posicionOrigen.getX());
        int chunkOrigenZ = SectionPos.blockToSectionCoord(posicionOrigen.getZ());

        for (int intento = 0; intento < intentosPorParche; intento++) {
            int desplazamientoX = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);
            int desplazamientoZ = randomizador.nextInt(alcanceHorizontal) - randomizador.nextInt(alcanceHorizontal);
            int desplazamientoY = randomizador.nextInt(alcanceVertical) - randomizador.nextInt(alcanceVertical);

            BlockPos posicionIntento = posicionOrigen.offset(desplazamientoX, desplazamientoY, desplazamientoZ);

            // No escribir en un vecino que ya tiene sus features aplicadas: ahi ya
            // existen los tors y la erosion los picaria.
            int chunkIntentoX = SectionPos.blockToSectionCoord(posicionIntento.getX());
            int chunkIntentoZ = SectionPos.blockToSectionCoord(posicionIntento.getZ());

            if (chunkIntentoX != chunkOrigenX || chunkIntentoZ != chunkOrigenZ) {
                ChunkAccess chunkVecino = mundo.getChunk(chunkIntentoX, chunkIntentoZ);

                if (chunkVecino == null
                        || chunkVecino.getPersistedStatus().isOrAfter(ChunkStatus.FEATURES)) {
                    continue;
                }
            }

            BlockState bloqueIntento = mundo.getBlockState(posicionIntento);

            if (mundo.getBlockState(posicionIntento.above()).isAir()) {

                if (bloqueIntento.is(Blocks.STONE)
                        || bloqueIntento.is(Blocks.ANDESITE)
                        || bloqueIntento.is(Blocks.DIORITE)
                        || bloqueIntento.is(Blocks.GRANITE)) {

                    // Se conservan los offsets originales del port: piedra/andesita a +3
                    // y diorita/granita a +1. No cambiar sin probar la generacion.
                    BlockPos posicionSur = posicionOrigen.offset(
                            desplazamientoX, desplazamientoY - 2, desplazamientoZ + 3);
                    BlockPos posicionSurCercana = posicionOrigen.offset(
                            desplazamientoX, desplazamientoY - 2, desplazamientoZ + 1);
                    BlockPos posicionEste = posicionOrigen.offset(
                            desplazamientoX + 3, desplazamientoY - 2, desplazamientoZ);
                    BlockPos posicionNorte = posicionOrigen.offset(
                            desplazamientoX, desplazamientoY - 2, desplazamientoZ - 3);
                    BlockPos posicionOeste = posicionOrigen.offset(
                            desplazamientoX - 3, desplazamientoY - 2, desplazamientoZ);

                    BlockState estadoSur = mundo.getBlockState(posicionSur);
                    BlockState estadoSurCercano = mundo.getBlockState(posicionSurCercana);
                    BlockState estadoEste = mundo.getBlockState(posicionEste);
                    BlockState estadoNorte = mundo.getBlockState(posicionNorte);
                    BlockState estadoOeste = mundo.getBlockState(posicionOeste);

                    boolean hayRocaAlrededor = estadoSur.is(Blocks.STONE)
                            || estadoSur.is(Blocks.ANDESITE)
                            || estadoSurCercano.is(Blocks.DIORITE)
                            || estadoSurCercano.is(Blocks.GRANITE)
                            || estadoEste.is(Blocks.STONE)
                            || estadoEste.is(Blocks.ANDESITE)
                            || estadoEste.is(Blocks.DIORITE)
                            || estadoEste.is(Blocks.GRANITE)
                            || estadoNorte.is(Blocks.STONE)
                            || estadoNorte.is(Blocks.ANDESITE)
                            || estadoNorte.is(Blocks.DIORITE)
                            || estadoNorte.is(Blocks.GRANITE)
                            || estadoOeste.is(Blocks.STONE)
                            || estadoOeste.is(Blocks.ANDESITE)
                            || estadoOeste.is(Blocks.DIORITE)
                            || estadoOeste.is(Blocks.GRANITE);

                    if (hayRocaAlrededor) {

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
