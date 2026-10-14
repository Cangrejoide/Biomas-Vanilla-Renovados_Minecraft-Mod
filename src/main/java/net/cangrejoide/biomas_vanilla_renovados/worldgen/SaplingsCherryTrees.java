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
 * Crecimiento de brotes de cerezo. Solo tiene categorias A y B (no hay 2x2).
 *
 * Parametros verificados en el NBT con nbt_tools/generar_chequeos_saplings.py.
 */
public class SaplingsCherryTrees {

    public static boolean placeCherryTree(ServerLevel mundo, BlockPos posicionOrigen, RandomSource randomizador) {

        String baseNbt;
        int colocacion;
        int alturaY;
        int radioCopa;

        if (randomizador.nextBoolean()) {
            // A
            baseNbt = "cerezo_a";
            colocacion = 4;
            alturaY = 12;
            radioCopa = 4;
        } else {
            // B
            baseNbt = "cerezo_b";
            colocacion = 5;
            alturaY = 13;
            radioCopa = 5;
        }

        // --- 1. Suelo (1x1) en y=-1 ---
        BlockState estadoSuelo = mundo.getBlockState(posicionOrigen.offset(0, -1, 0));
        if (!estadoSuelo.is(BlockTags.DIRT)) {
            return false;
        }

        // --- 3. Tallo (1x1) y=0..1 ---
        for (int talloY = 0; talloY <= 1; talloY++) {
            BlockState estadoTallo = mundo.getBlockState(posicionOrigen.offset(0, talloY, 0));
            if (!estadoTallo.isAir() && !estadoTallo.is(BlockTags.LEAVES) && !estadoTallo.is(Blocks.VINE)
                    && !estadoTallo.is(Blocks.CHERRY_SAPLING) && !estadoTallo.is(Blocks.SHORT_GRASS) && !estadoTallo.is(Blocks.TALL_GRASS) && !estadoTallo.is(Blocks.FERN) && !estadoTallo.is(Blocks.LARGE_FERN)) {
                return false;
            }
        }

        // --- 5. Copa ---
        for (int copaAltura = 2; copaAltura <= alturaY; copaAltura++) {
            for (int copaX = -radioCopa; copaX <= radioCopa; copaX++) {
                for (int copaZ = -radioCopa; copaZ <= radioCopa; copaZ++) {
                    BlockState estadoCopa = mundo.getBlockState(posicionOrigen.offset(copaX, copaAltura, copaZ));
                    if (!estadoCopa.isAir() && !estadoCopa.is(BlockTags.LEAVES) && !estadoCopa.is(Blocks.VINE) && !estadoCopa.is(Blocks.SHORT_GRASS) && !estadoCopa.is(Blocks.TALL_GRASS) && !estadoCopa.is(Blocks.FERN) && !estadoCopa.is(Blocks.LARGE_FERN)) {
                        return false;
                    }
                }
            }
        }

        // --- Remocion del brote ---
        mundo.removeBlock(posicionOrigen, false);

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
