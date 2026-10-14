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
 * Crecimiento de brotes de abedul.
 * Un brote da A o B; un patron 2x2 da la categoria grande C.
 *
 * Parametros verificados en el NBT con nbt_tools/generar_chequeos_saplings.py:
 *   A -> suelo 1x1 y=-1 | tallo 0..3 | copa 4..16 r3 | colocacion 3
 *   B -> suelo 1x1 y=-1 | tallo 0..0 | base 1..2 r2 | copa 3..19 r4 | colocacion 4
 *   C -> suelo 1x1 y=-1 | tallo 0..0 | base 1..2 r1 | copa 3..21 r5 | colocacion 5
 */
public class SaplingsBirchTrees {

    public static boolean placeBirchTree(ServerLevel mundo, BlockPos posicionOrigen, RandomSource randomizador) {

        // --- Patron 2x2 (categoria grande C) ---
        boolean esGrande =
                (mundo.getBlockState(posicionOrigen.offset(0, 0, 1)).is(Blocks.BIRCH_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(1, 0, 0)).is(Blocks.BIRCH_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(1, 0, 1)).is(Blocks.BIRCH_SAPLING))
                || (mundo.getBlockState(posicionOrigen.offset(0, 0, 1)).is(Blocks.BIRCH_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(-1, 0, 0)).is(Blocks.BIRCH_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(-1, 0, 1)).is(Blocks.BIRCH_SAPLING))
                || (mundo.getBlockState(posicionOrigen.offset(0, 0, -1)).is(Blocks.BIRCH_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(1, 0, 0)).is(Blocks.BIRCH_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(1, 0, -1)).is(Blocks.BIRCH_SAPLING))
                || (mundo.getBlockState(posicionOrigen.offset(0, 0, -1)).is(Blocks.BIRCH_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(-1, 0, 0)).is(Blocks.BIRCH_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(-1, 0, -1)).is(Blocks.BIRCH_SAPLING));

        String baseNbt;
        int colocacion;
        int baseRadio = 0;
        int baseYIni = 0;
        int baseYFin = -1;

        if (esGrande) {
            baseNbt = "abedul_c";
            colocacion = 5;
            baseRadio = 1;
            baseYIni = 1;
            baseYFin = 2;
        } else if (randomizador.nextBoolean()) {
            baseNbt = "abedul_a";
            colocacion = 3;
        } else {
            baseNbt = "abedul_b";
            colocacion = 4;
            baseRadio = 2;
            baseYIni = 1;
            baseYFin = 2;
        }

        // --- 1. Suelo (1x1) en y=-1 ---
        BlockState estadoSuelo = mundo.getBlockState(posicionOrigen.offset(0, -1, 0));
        if (!estadoSuelo.is(BlockTags.DIRT)) {
            return false;
        }

        // --- 2. Base / raices (solo B y C) ---
        if (baseYFin >= baseYIni) {
            for (int baseY = baseYIni; baseY <= baseYFin; baseY++) {
                for (int baseX = -baseRadio; baseX <= baseRadio; baseX++) {
                    for (int baseZ = -baseRadio; baseZ <= baseRadio; baseZ++) {
                        BlockState estadoBase = mundo.getBlockState(posicionOrigen.offset(baseX, baseY, baseZ));
                        if (!estadoBase.isAir() && !estadoBase.is(BlockTags.LEAVES) && !estadoBase.is(Blocks.VINE)
                                && !estadoBase.is(Blocks.BIRCH_SAPLING) && !estadoBase.is(Blocks.SHORT_GRASS) && !estadoBase.is(Blocks.TALL_GRASS) && !estadoBase.is(Blocks.FERN) && !estadoBase.is(Blocks.LARGE_FERN)) {
                            return false;
                        }
                    }
                }
            }
        }

        // --- 3. Tallo (1x1): de y=0 hasta copaY-1 ---
        int copaY = esGrande ? 3 : (baseNbt.equals("abedul_a") ? 4 : 3);
        for (int talloY = 0; talloY < copaY; talloY++) {
            if (baseYFin >= baseYIni && talloY >= baseYIni && talloY <= baseYFin) {
                continue;
            }
            BlockState estadoTallo = mundo.getBlockState(posicionOrigen.offset(0, talloY, 0));
            if (!estadoTallo.isAir() && !estadoTallo.is(BlockTags.LEAVES) && !estadoTallo.is(Blocks.VINE)
                    && !estadoTallo.is(Blocks.BIRCH_SAPLING) && !estadoTallo.is(Blocks.SHORT_GRASS) && !estadoTallo.is(Blocks.TALL_GRASS) && !estadoTallo.is(Blocks.FERN) && !estadoTallo.is(Blocks.LARGE_FERN)) {
                return false;
            }
        }

        // --- 5. Copa ---
        int alturaY = esGrande ? 21 : (baseNbt.equals("abedul_a") ? 16 : 19);
        int radioCopa = esGrande ? 5 : (baseNbt.equals("abedul_a") ? 3 : 4);
        for (int copaAltura = copaY; copaAltura <= alturaY; copaAltura++) {
            for (int copaX = -radioCopa; copaX <= radioCopa; copaX++) {
                for (int copaZ = -radioCopa; copaZ <= radioCopa; copaZ++) {
                    BlockState estadoCopa = mundo.getBlockState(posicionOrigen.offset(copaX, copaAltura, copaZ));
                    if (!estadoCopa.isAir() && !estadoCopa.is(BlockTags.LEAVES) && !estadoCopa.is(Blocks.VINE) && !estadoCopa.is(Blocks.SHORT_GRASS) && !estadoCopa.is(Blocks.TALL_GRASS) && !estadoCopa.is(Blocks.FERN) && !estadoCopa.is(Blocks.LARGE_FERN)) {
                        return false;
                    }
                }
            }
        }

        // --- Remocion de brotes ---
        mundo.removeBlock(posicionOrigen, false);
        if (esGrande) {
            if (mundo.getBlockState(posicionOrigen.offset(0, 0, 1)).is(Blocks.BIRCH_SAPLING)
                    && mundo.getBlockState(posicionOrigen.offset(1, 0, 0)).is(Blocks.BIRCH_SAPLING)) {
                mundo.removeBlock(posicionOrigen.offset(0, 0, 1), false);
                mundo.removeBlock(posicionOrigen.offset(1, 0, 0), false);
                mundo.removeBlock(posicionOrigen.offset(1, 0, 1), false);
            } else if (mundo.getBlockState(posicionOrigen.offset(0, 0, 1)).is(Blocks.BIRCH_SAPLING)
                    && mundo.getBlockState(posicionOrigen.offset(-1, 0, 0)).is(Blocks.BIRCH_SAPLING)) {
                mundo.removeBlock(posicionOrigen.offset(0, 0, 1), false);
                mundo.removeBlock(posicionOrigen.offset(-1, 0, 0), false);
                mundo.removeBlock(posicionOrigen.offset(-1, 0, 1), false);
            } else if (mundo.getBlockState(posicionOrigen.offset(0, 0, -1)).is(Blocks.BIRCH_SAPLING)
                    && mundo.getBlockState(posicionOrigen.offset(1, 0, 0)).is(Blocks.BIRCH_SAPLING)) {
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

        StructureTemplateManager gestor = mundo.getStructureManager();
        ResourceLocation ubicacionNbt = ResourceLocation.fromNamespaceAndPath(BiomasVanillaRenovadosMod.MODID, nbtElegido);
        Optional<StructureTemplate> plantillaOpt = gestor.get(ubicacionNbt);

        if (plantillaOpt.isEmpty()) {
            System.err.println("No se encontró el archivo NBT de árbol: " + ubicacionNbt);
            return false;
        }

        StructurePlaceSettings ajustes = new StructurePlaceSettings()
                .setRotation(Rotation.NONE)
                .setMirror(Mirror.NONE)
                .setIgnoreEntities(false)
                .setKnownShape(true)
                .setLiquidSettings(LiquidSettings.IGNORE_WATERLOGGING);

        BlockPos posicionColocacion = posicionOrigen.offset(-colocacion, -1, -colocacion);

        return plantillaOpt.get().placeInWorld(mundo, posicionColocacion, posicionColocacion, ajustes, randomizador, 2);
    }
}
