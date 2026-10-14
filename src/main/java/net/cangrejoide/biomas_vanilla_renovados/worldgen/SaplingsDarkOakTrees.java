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
 * Crecimiento de brotes de roble oscuro. Un brote da la categoria A; un patron
 * 2x2 (cuatro brotes) da la categoria B.
 *
 * Parametros verificados en el NBT con nbt_tools/generar_chequeos_saplings.py.
 */
public class SaplingsDarkOakTrees {

    public static boolean placeDarkOakTree(ServerLevel mundo, BlockPos posicionOrigen, RandomSource randomizador) {

        int[][] celdasCruz = {{-1, 0}, {0, -1}, {0, 0}, {0, 1}, {1, 0}};

        // --- Patron 2x2 (cuatro brotes) ---
        boolean esGrande =
                (mundo.getBlockState(posicionOrigen.offset(0, 0, 1)).is(Blocks.DARK_OAK_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(1, 0, 0)).is(Blocks.DARK_OAK_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(1, 0, 1)).is(Blocks.DARK_OAK_SAPLING))
                || (mundo.getBlockState(posicionOrigen.offset(0, 0, 1)).is(Blocks.DARK_OAK_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(-1, 0, 0)).is(Blocks.DARK_OAK_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(-1, 0, 1)).is(Blocks.DARK_OAK_SAPLING))
                || (mundo.getBlockState(posicionOrigen.offset(0, 0, -1)).is(Blocks.DARK_OAK_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(1, 0, 0)).is(Blocks.DARK_OAK_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(1, 0, -1)).is(Blocks.DARK_OAK_SAPLING))
                || (mundo.getBlockState(posicionOrigen.offset(0, 0, -1)).is(Blocks.DARK_OAK_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(-1, 0, 0)).is(Blocks.DARK_OAK_SAPLING)
                        && mundo.getBlockState(posicionOrigen.offset(-1, 0, -1)).is(Blocks.DARK_OAK_SAPLING));

        String baseNbt;
        int colocacion;
        boolean sueloCruz = false;
        int baseYFin;
        int copaY;
        int alturaY;
        int radioCopa;

        if (esGrande) {
            // B (cuatro brotes)
            baseNbt = "roble_oscuro_b";
            colocacion = 7;
            baseYFin = 5;
            copaY = 6;
            alturaY = 24;
            radioCopa = 8;
        } else {
            // A (un brote)
            baseNbt = "roble_oscuro_a";
            colocacion = 6;
            sueloCruz = true;
            baseYFin = 7;
            copaY = 8;
            alturaY = 18;
            radioCopa = 6;
        }

        // --- 1. Suelo en y=-1 (A: cruz | B: cuadrado r2) ---
        if (sueloCruz) {
            for (int[] celda : celdasCruz) {
                BlockState estadoSuelo = mundo.getBlockState(posicionOrigen.offset(celda[0], -1, celda[1]));
                if (!estadoSuelo.is(BlockTags.DIRT)) {
                    return false;
                }
            }
        } else {
            for (int sueloX = -2; sueloX <= 2; sueloX++) {
                for (int sueloZ = -2; sueloZ <= 2; sueloZ++) {
                    BlockState estadoSuelo = mundo.getBlockState(posicionOrigen.offset(sueloX, -1, sueloZ));
                    if (!estadoSuelo.is(BlockTags.DIRT)) {
                        return false;
                    }
                }
            }
        }

        // --- 2. Base / raices (cuadrado r2) ---
        for (int baseY = 0; baseY <= baseYFin; baseY++) {
            for (int baseX = -2; baseX <= 2; baseX++) {
                for (int baseZ = -2; baseZ <= 2; baseZ++) {
                    BlockState estadoBase = mundo.getBlockState(posicionOrigen.offset(baseX, baseY, baseZ));
                    if (!estadoBase.isAir() && !estadoBase.is(BlockTags.LEAVES) && !estadoBase.is(Blocks.VINE)
                            && !estadoBase.is(Blocks.DARK_OAK_SAPLING) && !estadoBase.is(Blocks.SHORT_GRASS)
                            && !estadoBase.is(Blocks.TALL_GRASS) && !estadoBase.is(Blocks.FERN)
                            && !estadoBase.is(Blocks.LARGE_FERN)) {
                        return false;
                    }
                }
            }
        }
        // --- 3. Tallo: sin tramo suelto ---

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



        // --- Remocion de brotes ---
        mundo.removeBlock(posicionOrigen, false);
        if (esGrande) {
            if (mundo.getBlockState(posicionOrigen.offset(0, 0, 1)).is(Blocks.DARK_OAK_SAPLING)
                    && mundo.getBlockState(posicionOrigen.offset(1, 0, 0)).is(Blocks.DARK_OAK_SAPLING)) {
                mundo.removeBlock(posicionOrigen.offset(0, 0, 1), false);
                mundo.removeBlock(posicionOrigen.offset(1, 0, 0), false);
                mundo.removeBlock(posicionOrigen.offset(1, 0, 1), false);
            } else if (mundo.getBlockState(posicionOrigen.offset(0, 0, 1)).is(Blocks.DARK_OAK_SAPLING)
                    && mundo.getBlockState(posicionOrigen.offset(-1, 0, 0)).is(Blocks.DARK_OAK_SAPLING)) {
                mundo.removeBlock(posicionOrigen.offset(0, 0, 1), false);
                mundo.removeBlock(posicionOrigen.offset(-1, 0, 0), false);
                mundo.removeBlock(posicionOrigen.offset(-1, 0, 1), false);
            } else if (mundo.getBlockState(posicionOrigen.offset(0, 0, -1)).is(Blocks.DARK_OAK_SAPLING)
                    && mundo.getBlockState(posicionOrigen.offset(1, 0, 0)).is(Blocks.DARK_OAK_SAPLING)) {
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
