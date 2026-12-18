package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Estanque frío procedural (sin NBT).
 *
 * Mismas reglas que el templado (solo reemplaza tierra, musgo, roca o grava; arriba aire
 * o pasto/helecho; semilla y celdas contenidas por los 4 lados), pero el fondo y el borde
 * pueden llevar barro o grava, cada uno con 1/3 de probabilidad.
 */
public class ColdPondsFeature extends Feature<NoneFeatureConfiguration> {

    public ColdPondsFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationPonds.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        BlockPos posicionNivel = posicionOrigen.below();

        int distanciaMaxima = randomizador.nextInt(7) + 3;
        int maxCeldas = randomizador.nextInt(17) + 8;

        // La semilla solo puede estar sobre tierra, musgo, roca o grava.
        BlockState estadoSemilla = mundo.getBlockState(posicionNivel);
        if (!estadoSemilla.is(BlockTags.DIRT)
                && !estadoSemilla.is(BlockTags.BASE_STONE_OVERWORLD)
                && !estadoSemilla.is(Blocks.COBBLESTONE)
                && !estadoSemilla.is(Blocks.MOSSY_COBBLESTONE)
                && !estadoSemilla.is(Blocks.GRAVEL)) {
            return false;
        }

        int[] direccionesX = {1, -1, 0, 0};
        int[] direccionesZ = {0, 0, 1, -1};

        // La semilla tiene que estar contenida por los 4 lados.
        for (int direccion = 0; direccion < 4; direccion++) {
            BlockState estadoVecino = mundo.getBlockState(posicionNivel.offset(direccionesX[direccion], 0, direccionesZ[direccion]));
            if (estadoVecino.isAir() || estadoVecino.getBlock() instanceof BushBlock) {
                return false;
            }
        }

        // Arriba de la semilla solo aire o pasto/helecho.
        BlockState arribaSemilla = mundo.getBlockState(posicionNivel.above());
        boolean esAireSemilla = arribaSemilla.isAir();
        boolean esPastoSemilla = arribaSemilla.is(Blocks.SHORT_GRASS)
                || arribaSemilla.is(Blocks.TALL_GRASS)
                || arribaSemilla.is(Blocks.FERN)
                || arribaSemilla.is(Blocks.LARGE_FERN);
        if (!esAireSemilla && !esPastoSemilla) {
            return false;
        }

        Set<BlockPos> agua = new HashSet<>();
        List<BlockPos> frontera = new ArrayList<>();

        agua.add(posicionNivel);
        frontera.add(posicionNivel);

        if (esPastoSemilla) {
            if (arribaSemilla.getBlock() instanceof DoublePlantBlock
                    && arribaSemilla.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.LOWER) {
                mundo.setBlock(posicionNivel.above(2), Blocks.AIR.defaultBlockState(), 2);
            }
            mundo.setBlock(posicionNivel.above(), Blocks.AIR.defaultBlockState(), 2);
        }
        mundo.setBlock(posicionNivel, Blocks.WATER.defaultBlockState(), 2);

        while (!frontera.isEmpty() && agua.size() < maxCeldas) {
            BlockPos actual = frontera.remove(randomizador.nextInt(frontera.size()));

            for (int direccion = 0; direccion < 4; direccion++) {
                BlockPos candidato = actual.offset(direccionesX[direccion], 0, direccionesZ[direccion]);

                int deltaX = candidato.getX() - posicionNivel.getX();
                int deltaZ = candidato.getZ() - posicionNivel.getZ();
                if (deltaX * deltaX + deltaZ * deltaZ > distanciaMaxima * distanciaMaxima) {
                    continue;
                }
                if (agua.contains(candidato)) {
                    continue;
                }

                // Solo se puede reemplazar tierra, musgo, roca o grava.
                BlockState estadoCandidato = mundo.getBlockState(candidato);
                if (!estadoCandidato.is(BlockTags.DIRT)
                        && !estadoCandidato.is(BlockTags.BASE_STONE_OVERWORLD)
                        && !estadoCandidato.is(Blocks.COBBLESTONE)
                        && !estadoCandidato.is(Blocks.MOSSY_COBBLESTONE)
                        && !estadoCandidato.is(Blocks.GRAVEL)) {
                    continue;
                }

                // Arriba solo aire o pasto/helecho.
                BlockState estadoArriba = mundo.getBlockState(candidato.above());
                boolean esAire = estadoArriba.isAir();
                boolean esPasto = estadoArriba.is(Blocks.SHORT_GRASS)
                        || estadoArriba.is(Blocks.TALL_GRASS)
                        || estadoArriba.is(Blocks.FERN)
                        || estadoArriba.is(Blocks.LARGE_FERN);
                if (!esAire && !esPasto) {
                    continue;
                }

                // Contención: los 4 vecinos no pueden ser aire ni planta.
                boolean contenido = true;
                for (int vecino = 0; vecino < 4; vecino++) {
                    BlockState estadoVecino = mundo.getBlockState(candidato.offset(direccionesX[vecino], 0, direccionesZ[vecino]));
                    if (estadoVecino.isAir() || estadoVecino.getBlock() instanceof BushBlock) {
                        contenido = false;
                    }
                }
                if (!contenido) {
                    continue;
                }

                if (esPasto) {
                    if (estadoArriba.getBlock() instanceof DoublePlantBlock
                            && estadoArriba.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.LOWER) {
                        mundo.setBlock(candidato.above(2), Blocks.AIR.defaultBlockState(), 2);
                    }
                    mundo.setBlock(candidato.above(), Blocks.AIR.defaultBlockState(), 2);
                }

                agua.add(candidato);
                frontera.add(candidato);
                mundo.setBlock(candidato, Blocks.WATER.defaultBlockState(), 2);

                if (agua.size() >= maxCeldas) {
                    break;
                }
            }
        }

        // Profundidad 2: solo si el bloque de abajo también es reemplazable.
        for (BlockPos posicionAgua : agua) {
            boolean interior = true;
            for (int ejeX = -1; ejeX <= 1; ejeX++) {
                for (int ejeZ = -1; ejeZ <= 1; ejeZ++) {
                    if (ejeX == 0 && ejeZ == 0) {
                        continue;
                    }
                    if (!agua.contains(posicionAgua.offset(ejeX, 0, ejeZ))) {
                        interior = false;
                    }
                }
            }

            if (interior && mundo.getBlockState(posicionAgua).is(Blocks.WATER)) {
                BlockState estadoAbajo = mundo.getBlockState(posicionAgua.below());
                if (estadoAbajo.is(BlockTags.DIRT)
                        || estadoAbajo.is(BlockTags.BASE_STONE_OVERWORLD)
                        || estadoAbajo.is(Blocks.COBBLESTONE)
                        || estadoAbajo.is(Blocks.MOSSY_COBBLESTONE)
                        || estadoAbajo.is(Blocks.GRAVEL)) {
                    mundo.setBlock(posicionAgua.below(), Blocks.WATER.defaultBlockState(), 2);
                }
            }
        }

        // Fondo: siempre después de colocar toda el agua.
        for (BlockPos posicionAgua : agua) {
            int profundidad = 1;
            if (mundo.getBlockState(posicionAgua.below()).is(Blocks.WATER)) {
                profundidad = 2;
            }

            BlockPos posicionFondo = posicionAgua.offset(0, -profundidad, 0);
            if (mundo.getBlockState(posicionFondo).is(BlockTags.DIRT)) {
                int eleccionFondo = randomizador.nextInt(3);
                if (eleccionFondo == 0) {
                    mundo.setBlock(posicionFondo, Blocks.MUD.defaultBlockState(), 2);
                } else if (eleccionFondo == 1) {
                    mundo.setBlock(posicionFondo, Blocks.GRAVEL.defaultBlockState(), 2);
                }
            }
        }

        // Borde: solo para decorar.
        Set<BlockPos> borde = new HashSet<>();
        for (BlockPos posicionAgua : agua) {
            for (int ejeX = -1; ejeX <= 1; ejeX++) {
                for (int ejeZ = -1; ejeZ <= 1; ejeZ++) {
                    if (ejeX == 0 && ejeZ == 0) {
                        continue;
                    }
                    BlockPos vecino = posicionAgua.offset(ejeX, 0, ejeZ);
                    if (!agua.contains(vecino)) {
                        borde.add(vecino);
                    }
                }
            }
        }

        // Barro, grava o musgo en algunos bordes (excluyentes).
        for (BlockPos posicionBorde : borde) {
            BlockState estadoBorde = mundo.getBlockState(posicionBorde);
            if (estadoBorde.isAir()
                    || estadoBorde.is(Blocks.WATER)
                    || estadoBorde.getBlock() instanceof BushBlock) {
                continue;
            }

            int eleccion = randomizador.nextInt(3);

            if (eleccion == 0) {
                if (estadoBorde.is(BlockTags.DIRT)) {
                    mundo.setBlock(posicionBorde, Blocks.MUD.defaultBlockState(), 2);
                }
            } else if (eleccion == 1) {
                if (estadoBorde.is(BlockTags.DIRT)) {
                    mundo.setBlock(posicionBorde, Blocks.GRAVEL.defaultBlockState(), 2);
                }
            } else if (mundo.getBlockState(posicionBorde.above()).isAir()) {
                mundo.setBlock(posicionBorde, Blocks.MOSS_BLOCK.defaultBlockState(), 2);
            }
        }

        return true;
    }
}
