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
 * Crecimiento de brotes de jungla.
 * Un brote da A o B; un patrón 2x2 da la categoría grande C o D.
 *
 * Parámetros verificados en el NBT con nbt_tools/generar_chequeos_saplings.py.
 * C y D tienen lianas que cuelgan por debajo de la copa -> comprobación de lianas aparte.
 */
public class SaplingsJungleTrees {

    public static boolean placeJungleTree(ServerLevel mundo, BlockPos posicionOrigen, RandomSource randomizador) {

        CeldaSuelo[] celdasCruz = {
                new CeldaSuelo(-1, 0),
                new CeldaSuelo(0, -1),
                new CeldaSuelo(0, 0),
                new CeldaSuelo(0, 1),
                new CeldaSuelo(1, 0)
        };

        // --- Patrón 2x2 (categoría grande C o D) ---
        boolean esGrande =
                (mundo.getBlockState(posicionOrigen.offset(0, 0, 1)).is(Blocks.JUNGLE_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(1, 0, 0)).is(Blocks.JUNGLE_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(1, 0, 1)).is(Blocks.JUNGLE_SAPLING))
                || (mundo.getBlockState(posicionOrigen.offset(0, 0, 1)).is(Blocks.JUNGLE_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(-1, 0, 0)).is(Blocks.JUNGLE_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(-1, 0, 1)).is(Blocks.JUNGLE_SAPLING))
                || (mundo.getBlockState(posicionOrigen.offset(0, 0, -1)).is(Blocks.JUNGLE_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(1, 0, 0)).is(Blocks.JUNGLE_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(1, 0, -1)).is(Blocks.JUNGLE_SAPLING))
                || (mundo.getBlockState(posicionOrigen.offset(0, 0, -1)).is(Blocks.JUNGLE_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(-1, 0, 0)).is(Blocks.JUNGLE_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(-1, 0, -1)).is(Blocks.JUNGLE_SAPLING));

        String baseNbt;
        int colocacion;
        int sueloRadio = 0;
        boolean sueloCruz = false;
        int baseYIni = 0;
        int baseYFin = -1;
        int baseRadio = 0;
        boolean baseCruz = false;
        int talloYIni = 0;
        int talloYFin = -1;
        int lianaYIni = 0;
        int lianaYFin = -1;
        int lianaRadio = 0;
        int copaY;
        int alturaY;
        int radioCopa;

        if (esGrande && randomizador.nextBoolean()) {
            // C
            baseNbt = "jungla_c";
            colocacion = 6;
            sueloCruz = true;
            baseYIni = 0;
            baseYFin = 7;
            baseRadio = 1;
            baseCruz = true;
            lianaYIni = 2;
            lianaYFin = 7;
            lianaRadio = 2;
            copaY = 8;
            alturaY = 24;
            radioCopa = 6;
        } else if (esGrande) {
            // D
            baseNbt = "jungla_d";
            colocacion = 7;
            sueloRadio = 2;
            baseYIni = 0;
            baseYFin = 12;
            baseRadio = 2;
            lianaYIni = 2;
            lianaYFin = 12;
            lianaRadio = 7;
            copaY = 13;
            alturaY = 34;
            radioCopa = 7;
        } else if (randomizador.nextBoolean()) {
            // A
            baseNbt = "jungla_a";
            colocacion = 4;
            talloYFin = 5;
            copaY = 6;
            alturaY = 16;
            radioCopa = 4;
        } else {
            // B
            baseNbt = "jungla_b";
            colocacion = 5;
            talloYFin = 7;
            copaY = 8;
            alturaY = 19;
            radioCopa = 5;
        }

        // --- 1. Suelo en y=-1 ---
        if (sueloCruz) {
            for (CeldaSuelo celda : celdasCruz) {
                BlockPos posicionSuelo = posicionOrigen.offset(
                        celda.desplazamientoX(), -1, celda.desplazamientoZ());
                BlockState estadoSuelo = mundo.getBlockState(posicionSuelo);
                if (!estadoSuelo.is(BlockTags.DIRT)) {
                    return false;
                }
            }
        } else {
            for (int sueloX = -sueloRadio; sueloX <= sueloRadio; sueloX++) {
                for (int sueloZ = -sueloRadio; sueloZ <= sueloRadio; sueloZ++) {
                    BlockState estadoSuelo = mundo.getBlockState(posicionOrigen.offset(sueloX, -1, sueloZ));
                    if (!estadoSuelo.is(BlockTags.DIRT)) {
                        return false;
                    }
                }
            }
        }

        // --- 2. Base / raíces ---
        if (baseYFin >= baseYIni) {
            for (int baseY = baseYIni; baseY <= baseYFin; baseY++) {
                if (baseCruz) {
                    for (CeldaSuelo celda : celdasCruz) {
                        BlockPos posicionBase = posicionOrigen.offset(
                                celda.desplazamientoX(), baseY, celda.desplazamientoZ());
                        BlockState estadoBase = mundo.getBlockState(posicionBase);
                        if (!estadoBase.isAir() && !estadoBase.is(BlockTags.LEAVES) && !estadoBase.is(Blocks.VINE)
                                && !estadoBase.is(Blocks.JUNGLE_SAPLING) && !estadoBase.is(Blocks.SHORT_GRASS) && !estadoBase.is(Blocks.TALL_GRASS) && !estadoBase.is(Blocks.FERN) && !estadoBase.is(Blocks.LARGE_FERN)) {
                            return false;
                        }
                    }
                } else {
                    for (int baseX = -baseRadio; baseX <= baseRadio; baseX++) {
                        for (int baseZ = -baseRadio; baseZ <= baseRadio; baseZ++) {
                            BlockState estadoBase = mundo.getBlockState(posicionOrigen.offset(baseX, baseY, baseZ));
                            if (!estadoBase.isAir() && !estadoBase.is(BlockTags.LEAVES) && !estadoBase.is(Blocks.VINE)
                                    && !estadoBase.is(Blocks.JUNGLE_SAPLING) && !estadoBase.is(Blocks.SHORT_GRASS) && !estadoBase.is(Blocks.TALL_GRASS) && !estadoBase.is(Blocks.FERN) && !estadoBase.is(Blocks.LARGE_FERN)) {
                                return false;
                            }
                        }
                    }
                }
            }
        }

        // --- 3. Tallo (1x1) ---
        for (int talloY = talloYIni; talloY <= talloYFin; talloY++) {
            BlockState estadoTallo = mundo.getBlockState(posicionOrigen.offset(0, talloY, 0));
            if (!estadoTallo.isAir() && !estadoTallo.is(BlockTags.LEAVES) && !estadoTallo.is(Blocks.VINE)
                    && !estadoTallo.is(Blocks.JUNGLE_SAPLING) && !estadoTallo.is(Blocks.SHORT_GRASS) && !estadoTallo.is(Blocks.TALL_GRASS) && !estadoTallo.is(Blocks.FERN) && !estadoTallo.is(Blocks.LARGE_FERN)) {
                return false;
            }
        }

        // --- 4. Lianas (las que NO se solapan con la copa) ---
        for (int lianaY = lianaYIni; lianaY <= lianaYFin; lianaY++) {
            for (int lianaX = -lianaRadio; lianaX <= lianaRadio; lianaX++) {
                for (int lianaZ = -lianaRadio; lianaZ <= lianaRadio; lianaZ++) {
                    BlockState estadoLiana = mundo.getBlockState(posicionOrigen.offset(lianaX, lianaY, lianaZ));
                    if (!estadoLiana.isAir() && !estadoLiana.is(BlockTags.LEAVES) && !estadoLiana.is(Blocks.VINE) && !estadoLiana.is(Blocks.SHORT_GRASS) && !estadoLiana.is(Blocks.TALL_GRASS) && !estadoLiana.is(Blocks.FERN) && !estadoLiana.is(Blocks.LARGE_FERN)) {
                        return false;
                    }
                }
            }
        }

        // --- 5. Copa ---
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

        // --- Remoción de brotes ---
        mundo.removeBlock(posicionOrigen, false);
        if (esGrande) {
            if (mundo.getBlockState(posicionOrigen.offset(0, 0, 1)).is(Blocks.JUNGLE_SAPLING)
                    && mundo.getBlockState(posicionOrigen.offset(1, 0, 0)).is(Blocks.JUNGLE_SAPLING)) {
                mundo.removeBlock(posicionOrigen.offset(0, 0, 1), false);
                mundo.removeBlock(posicionOrigen.offset(1, 0, 0), false);
                mundo.removeBlock(posicionOrigen.offset(1, 0, 1), false);
            } else if (mundo.getBlockState(posicionOrigen.offset(0, 0, 1)).is(Blocks.JUNGLE_SAPLING)
                    && mundo.getBlockState(posicionOrigen.offset(-1, 0, 0)).is(Blocks.JUNGLE_SAPLING)) {
                mundo.removeBlock(posicionOrigen.offset(0, 0, 1), false);
                mundo.removeBlock(posicionOrigen.offset(-1, 0, 0), false);
                mundo.removeBlock(posicionOrigen.offset(-1, 0, 1), false);
            } else if (mundo.getBlockState(posicionOrigen.offset(0, 0, -1)).is(Blocks.JUNGLE_SAPLING)
                    && mundo.getBlockState(posicionOrigen.offset(1, 0, 0)).is(Blocks.JUNGLE_SAPLING)) {
                mundo.removeBlock(posicionOrigen.offset(0, 0, -1), false);
                mundo.removeBlock(posicionOrigen.offset(1, 0, 0), false);
                mundo.removeBlock(posicionOrigen.offset(1, 0, -1), false);
            } else {
                mundo.removeBlock(posicionOrigen.offset(0, 0, -1), false);
                mundo.removeBlock(posicionOrigen.offset(-1, 0, 0), false);
                mundo.removeBlock(posicionOrigen.offset(-1, 0, -1), false);
            }
        }

        // --- Colocación del NBT ---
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
