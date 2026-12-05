package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosMod;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

import java.util.Optional;

/**
 * Crecimiento de brotes de roble.
 * Un brote da A o B; un patron 2x2 da la categoria grande C.
 *
 * Parametros verificados en el NBT con nbt_tools/generar_chequeos_saplings.py:
 *   A -> suelo 1x1 y=-1 | tallo 0..2 | copa 3..12 r4 | colocacion 4
 *   B -> suelo 1x1 y=-1 | tallo 0..2 | copa 3..15 r5 | colocacion 5
 *   C -> suelo cruz y=-1 | base cruz 0..2 | tallo 3..4 | copa 5..18 r6 | colocacion 6
 */
public class SaplingsOakTrees {

    public static boolean placeOakTree(ServerLevel mundo, BlockPos posicionOrigen, RandomSource randomizador) {

        // --- Patron 2x2 (categoria grande C) ---
        boolean esGrande =
                (mundo.getBlockState(posicionOrigen.offset(0, 0, 1)).is(Blocks.OAK_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(1, 0, 0)).is(Blocks.OAK_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(1, 0, 1)).is(Blocks.OAK_SAPLING))
                || (mundo.getBlockState(posicionOrigen.offset(0, 0, 1)).is(Blocks.OAK_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(-1, 0, 0)).is(Blocks.OAK_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(-1, 0, 1)).is(Blocks.OAK_SAPLING))
                || (mundo.getBlockState(posicionOrigen.offset(0, 0, -1)).is(Blocks.OAK_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(1, 0, 0)).is(Blocks.OAK_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(1, 0, -1)).is(Blocks.OAK_SAPLING))
                || (mundo.getBlockState(posicionOrigen.offset(0, 0, -1)).is(Blocks.OAK_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(-1, 0, 0)).is(Blocks.OAK_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(-1, 0, -1)).is(Blocks.OAK_SAPLING));

        String baseNbt;
        int colocacion;

        if (esGrande) {
            // --- Categoria C ---
            baseNbt = "roble_c";
            colocacion = 6;

            // Suelo (cruz) en y=-1
            CeldaSuelo[] sueloCeldas = {
                    new CeldaSuelo(-1, 0),
                    new CeldaSuelo(0, -1),
                    new CeldaSuelo(0, 0),
                    new CeldaSuelo(0, 1),
                    new CeldaSuelo(1, 0)
            };
            for (CeldaSuelo celda : sueloCeldas) {
                BlockPos posicionSuelo = posicionOrigen.offset(
                        celda.desplazamientoX(), -1, celda.desplazamientoZ());
                BlockState estadoSuelo = mundo.getBlockState(posicionSuelo);
                if (!estadoSuelo.is(BlockTags.DIRT)) {
                    return false;
                }
            }
            // Base (cruz) y=0..2
            for (int baseY = 0; baseY <= 2; baseY++) {
                for (CeldaSuelo celda : sueloCeldas) {
                    BlockPos posicionBase = posicionOrigen.offset(
                            celda.desplazamientoX(), baseY, celda.desplazamientoZ());
                    BlockState estadoBase = mundo.getBlockState(posicionBase);
                    if (!estadoBase.isAir() && !estadoBase.is(BlockTags.LEAVES) && !estadoBase.is(Blocks.VINE)
                            && !estadoBase.is(Blocks.OAK_SAPLING) && !estadoBase.is(Blocks.SHORT_GRASS) && !estadoBase.is(Blocks.TALL_GRASS) && !estadoBase.is(Blocks.FERN) && !estadoBase.is(Blocks.LARGE_FERN)) {
                        return false;
                    }
                }
            }
            // Tallo y=3..4
            for (int talloY = 3; talloY <= 4; talloY++) {
                BlockState estadoTallo = mundo.getBlockState(posicionOrigen.offset(0, talloY, 0));
                if (!estadoTallo.isAir() && !estadoTallo.is(BlockTags.LEAVES) && !estadoTallo.is(Blocks.VINE) && !estadoTallo.is(Blocks.SHORT_GRASS) && !estadoTallo.is(Blocks.TALL_GRASS) && !estadoTallo.is(Blocks.FERN) && !estadoTallo.is(Blocks.LARGE_FERN)) {
                    return false;
                }
            }
            // Copa y=5..18 r6
            for (int copaAltura = 5; copaAltura <= 18; copaAltura++) {
                for (int copaX = -6; copaX <= 6; copaX++) {
                    for (int copaZ = -6; copaZ <= 6; copaZ++) {
                        BlockState estadoCopa = mundo.getBlockState(posicionOrigen.offset(copaX, copaAltura, copaZ));
                        if (!estadoCopa.isAir() && !estadoCopa.is(BlockTags.LEAVES) && !estadoCopa.is(Blocks.VINE) && !estadoCopa.is(Blocks.SHORT_GRASS) && !estadoCopa.is(Blocks.TALL_GRASS) && !estadoCopa.is(Blocks.FERN) && !estadoCopa.is(Blocks.LARGE_FERN)) {
                            return false;
                        }
                    }
                }
            }
        } else if (randomizador.nextBoolean()) {
            // --- Categoria A ---
            baseNbt = "roble_a";
            colocacion = 4;

            BlockState estadoSuelo = mundo.getBlockState(posicionOrigen.offset(0, -1, 0));
            if (!estadoSuelo.is(BlockTags.DIRT)) {
                return false;
            }
            for (int talloY = 0; talloY <= 2; talloY++) {
                BlockState estadoTallo = mundo.getBlockState(posicionOrigen.offset(0, talloY, 0));
                if (!estadoTallo.isAir() && !estadoTallo.is(BlockTags.LEAVES) && !estadoTallo.is(Blocks.VINE)
                        && !estadoTallo.is(Blocks.OAK_SAPLING) && !estadoTallo.is(Blocks.SHORT_GRASS) && !estadoTallo.is(Blocks.TALL_GRASS) && !estadoTallo.is(Blocks.FERN) && !estadoTallo.is(Blocks.LARGE_FERN)) {
                    return false;
                }
            }
            for (int copaAltura = 3; copaAltura <= 12; copaAltura++) {
                for (int copaX = -4; copaX <= 4; copaX++) {
                    for (int copaZ = -4; copaZ <= 4; copaZ++) {
                        BlockState estadoCopa = mundo.getBlockState(posicionOrigen.offset(copaX, copaAltura, copaZ));
                        if (!estadoCopa.isAir() && !estadoCopa.is(BlockTags.LEAVES) && !estadoCopa.is(Blocks.VINE) && !estadoCopa.is(Blocks.SHORT_GRASS) && !estadoCopa.is(Blocks.TALL_GRASS) && !estadoCopa.is(Blocks.FERN) && !estadoCopa.is(Blocks.LARGE_FERN)) {
                            return false;
                        }
                    }
                }
            }
        } else {
            // --- Categoria B ---
            baseNbt = "roble_b";
            colocacion = 5;

            BlockState estadoSuelo = mundo.getBlockState(posicionOrigen.offset(0, -1, 0));
            if (!estadoSuelo.is(BlockTags.DIRT)) {
                return false;
            }
            for (int talloY = 0; talloY <= 2; talloY++) {
                BlockState estadoTallo = mundo.getBlockState(posicionOrigen.offset(0, talloY, 0));
                if (!estadoTallo.isAir() && !estadoTallo.is(BlockTags.LEAVES) && !estadoTallo.is(Blocks.VINE)
                        && !estadoTallo.is(Blocks.OAK_SAPLING) && !estadoTallo.is(Blocks.SHORT_GRASS) && !estadoTallo.is(Blocks.TALL_GRASS) && !estadoTallo.is(Blocks.FERN) && !estadoTallo.is(Blocks.LARGE_FERN)) {
                    return false;
                }
            }
            for (int copaAltura = 3; copaAltura <= 15; copaAltura++) {
                for (int copaX = -5; copaX <= 5; copaX++) {
                    for (int copaZ = -5; copaZ <= 5; copaZ++) {
                        BlockState estadoCopa = mundo.getBlockState(posicionOrigen.offset(copaX, copaAltura, copaZ));
                        if (!estadoCopa.isAir() && !estadoCopa.is(BlockTags.LEAVES) && !estadoCopa.is(Blocks.VINE) && !estadoCopa.is(Blocks.SHORT_GRASS) && !estadoCopa.is(Blocks.TALL_GRASS) && !estadoCopa.is(Blocks.FERN) && !estadoCopa.is(Blocks.LARGE_FERN)) {
                            return false;
                        }
                    }
                }
            }
        }

        // --- Remocion de brotes ---
        mundo.removeBlock(posicionOrigen, false);
        if (esGrande) {
            if (mundo.getBlockState(posicionOrigen.offset(0, 0, 1)).is(Blocks.OAK_SAPLING)
                    && mundo.getBlockState(posicionOrigen.offset(1, 0, 0)).is(Blocks.OAK_SAPLING)) {
                mundo.removeBlock(posicionOrigen.offset(0, 0, 1), false);
                mundo.removeBlock(posicionOrigen.offset(1, 0, 0), false);
                mundo.removeBlock(posicionOrigen.offset(1, 0, 1), false);
            } else if (mundo.getBlockState(posicionOrigen.offset(0, 0, 1)).is(Blocks.OAK_SAPLING)
                    && mundo.getBlockState(posicionOrigen.offset(-1, 0, 0)).is(Blocks.OAK_SAPLING)) {
                mundo.removeBlock(posicionOrigen.offset(0, 0, 1), false);
                mundo.removeBlock(posicionOrigen.offset(-1, 0, 0), false);
                mundo.removeBlock(posicionOrigen.offset(-1, 0, 1), false);
            } else if (mundo.getBlockState(posicionOrigen.offset(0, 0, -1)).is(Blocks.OAK_SAPLING)
                    && mundo.getBlockState(posicionOrigen.offset(1, 0, 0)).is(Blocks.OAK_SAPLING)) {
                mundo.removeBlock(posicionOrigen.offset(0, 0, -1), false);
                mundo.removeBlock(posicionOrigen.offset(1, 0, 0), false);
                mundo.removeBlock(posicionOrigen.offset(1, 0, -1), false);
            } else {
                mundo.removeBlock(posicionOrigen.offset(0, 0, -1), false);
                mundo.removeBlock(posicionOrigen.offset(-1, 0, 0), false);
                mundo.removeBlock(posicionOrigen.offset(-1, 0, -1), false);
            }
        }

        // --- Colocacion del NBT ---
        String[] rotacion = {baseNbt + "1", baseNbt + "1_r1", baseNbt + "1_r2", baseNbt + "1_r3"};
        int variante = randomizador.nextInt(3);
        if (variante == 1) {
            rotacion = new String[]{baseNbt + "2", baseNbt + "2_r1", baseNbt + "2_r2", baseNbt + "2_r3"};
        } else if (variante == 2) {
            rotacion = new String[]{baseNbt + "3", baseNbt + "3_r1", baseNbt + "3_r2", baseNbt + "3_r3"};
        }
        String nbtElegido = rotacion[randomizador.nextInt(rotacion.length)];

        StructureTemplateManager administradorPlantillas = mundo.getStructureManager();
        ResourceLocation ubicacionNbt = ResourceLocation.fromNamespaceAndPath(BiomasVanillaRenovadosMod.MODID, nbtElegido);
        Optional<StructureTemplate> plantillaOpcional = administradorPlantillas.get(ubicacionNbt);

        if (plantillaOpcional.isEmpty()) {
            return false;
        }

        StructurePlaceSettings ajustes = new StructurePlaceSettings()
                .setRotation(Rotation.NONE)
                .setMirror(Mirror.NONE)
                .setIgnoreEntities(false)
                .setKnownShape(true)
                .setLiquidSettings(LiquidSettings.IGNORE_WATERLOGGING);

        BlockPos posicionColocacion = posicionOrigen.offset(-colocacion, -1, -colocacion);

        return plantillaOpcional.get().placeInWorld(mundo, posicionColocacion, posicionColocacion, ajustes, randomizador, 2);
    }
}
