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
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

import java.util.Optional;

/**
 * Crecimiento de brotes de mangle (mangrove_propagule).
 *
 * Categorias A, B y C, en sus dos formas (comun y sumergida).
 * El brote esta en el origen (y=0).
 *
 * Parametros verificados en el NBT con nbt_tools/generar_chequeos_saplings.py.
 * enterrado: A = 1 | B y C = 2 (define el offset Y y la capa del suelo).
 */
public class SaplingsMangroveTrees {

    public static boolean placeMangroveTree(ServerLevel mundo, BlockPos posicionOrigen, RandomSource randomizador) {

        // --- Variante y categoria ---
        boolean aguaArriba1 = mundo.getBlockState(posicionOrigen.above()).is(Blocks.WATER);
        boolean aireArriba1 = mundo.getBlockState(posicionOrigen.above()).isAir();

        boolean sumergido;
        char categoria;

        if (aguaArriba1) {
            // Sumergida: A = 2 agua + aire | B o C = 1 agua + aire.
            boolean aguaArriba2 = mundo.getBlockState(posicionOrigen.above(2)).is(Blocks.WATER);
            if (aguaArriba2 && mundo.getBlockState(posicionOrigen.above(3)).isAir()) {
                sumergido = true;
                categoria = 'a';
            } else if (!aguaArriba2 && mundo.getBlockState(posicionOrigen.above(2)).isAir()) {
                sumergido = true;
                categoria = randomizador.nextBoolean() ? 'b' : 'c';
            } else {
                return false;
            }
        } else if (aireArriba1) {
            // Comun: aire arriba (el brote puede estar o no waterlogged).
            sumergido = false;
            int sorteo = randomizador.nextInt(3);
            categoria = sorteo == 0 ? 'a' : (sorteo == 1 ? 'b' : 'c');
        } else {
            return false;
        }

        // --- Parametros por categoria (verificados en el NBT) ---
        int enterrado;
        int radio;
        int colocacion;
        int baseYFin;
        int copaY;
        int alturaY;
        int radioCopa;

        if (categoria == 'a') {
            enterrado = 1;
            radio = 2;
            colocacion = 3;
        } else if (categoria == 'b') {
            enterrado = 2;
            radio = 3;
            colocacion = 4;
        } else {
            enterrado = 2;
            radio = 4;
            colocacion = 5;
        }

        if (!sumergido) {
            if (categoria == 'a') {
                baseYFin = 1; copaY = 2; alturaY = 8; radioCopa = 3;
            } else if (categoria == 'b') {
                baseYFin = 1; copaY = 2; alturaY = 10; radioCopa = 4;
            } else {
                baseYFin = 2; copaY = 3; alturaY = 13; radioCopa = 5;
            }
        } else {
            if (categoria == 'a') {
                baseYFin = 3; copaY = 4; alturaY = 10; radioCopa = 3;
            } else if (categoria == 'b') {
                baseYFin = 4; copaY = 5; alturaY = 13; radioCopa = 4;
            } else {
                baseYFin = 6; copaY = 7; alturaY = 17; radioCopa = 5;
            }
        }

        // --- 1. Suelo: huella de raices (ancho - 2) en y = -enterrado ---
        for (int sueloX = -radio; sueloX <= radio; sueloX++) {
            for (int sueloZ = -radio; sueloZ <= radio; sueloZ++) {
                BlockState estadoSuelo = mundo.getBlockState(posicionOrigen.offset(sueloX, -enterrado, sueloZ));
                if (!estadoSuelo.is(BlockTags.DIRT) && !estadoSuelo.is(Blocks.SAND)
                        && !estadoSuelo.is(Blocks.CLAY) && !estadoSuelo.is(Blocks.GRAVEL)) {
                    return false;
                }
            }
        }

        // --- 2. Base / raices (mismo cuadrado) ---
        for (int baseY = 0; baseY <= baseYFin; baseY++) {
            for (int baseX = -radio; baseX <= radio; baseX++) {
                for (int baseZ = -radio; baseZ <= radio; baseZ++) {
                    BlockState estadoBase = mundo.getBlockState(posicionOrigen.offset(baseX, baseY, baseZ));
                    if (!estadoBase.isAir() && !estadoBase.is(Blocks.WATER)
                            && !estadoBase.is(BlockTags.LEAVES) && !estadoBase.is(Blocks.VINE)
                            && !estadoBase.is(BlockTags.DIRT) && !estadoBase.is(Blocks.SAND)
                            && !estadoBase.is(Blocks.CLAY) && !estadoBase.is(Blocks.GRAVEL)
                            && !estadoBase.is(Blocks.SHORT_GRASS) && !estadoBase.is(Blocks.TALL_GRASS)
                            && !estadoBase.is(Blocks.FERN) && !estadoBase.is(Blocks.LARGE_FERN)
                            && !estadoBase.is(Blocks.SEAGRASS) && !estadoBase.is(Blocks.TALL_SEAGRASS)
                            && !estadoBase.is(Blocks.MANGROVE_PROPAGULE)) {
                        return false;
                    }
                }
            }
        }

        // --- 3. Tallo: sin tramo suelto (la copa arranca enseguida) ---
        // --- 4. Lianas: todas caen dentro de la copa, sin chequeo aparte ---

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

        // --- Remocion del brote ---
        mundo.removeBlock(posicionOrigen, false);

        // --- Colocacion del NBT ---
        String base = (sumergido ? "mangle_sumergido_" : "mangle_") + categoria;
        String[] rotacion = {base + "1", base + "1_r1", base + "1_r2", base + "1_r3"};
        int variante = randomizador.nextInt(3);
        if (variante == 1) {
            rotacion = new String[]{base + "2", base + "2_r1", base + "2_r2", base + "2_r3"};
        } else if (variante == 2) {
            rotacion = new String[]{base + "3", base + "3_r1", base + "3_r2", base + "3_r3"};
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
                .setLiquidSettings(LiquidSettings.APPLY_WATERLOGGING);

        BlockPos posicionColocacion = posicionOrigen.offset(-colocacion, -enterrado, -colocacion);

        return plantillaOpt.get().placeInWorld(mundo, posicionColocacion, posicionColocacion, ajustes, randomizador, 2);
    }
}
