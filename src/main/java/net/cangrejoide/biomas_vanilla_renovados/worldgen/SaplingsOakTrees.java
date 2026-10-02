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
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

import java.util.Optional;

public class SaplingsOakTrees {
    public static boolean placeOakTree(ServerLevel mundo, BlockPos posicionOrigen, RandomSource randomizador) {
        int alturaArbol = 0;

        if(mundo.getBlockState(posicionOrigen.offset(0,0,1)).is(Blocks.OAK_SAPLING)
                && mundo.getBlockState(posicionOrigen.offset(1,0,0)).is(Blocks.OAK_SAPLING)
                && mundo.getBlockState(posicionOrigen.offset(1,0,1)).is(Blocks.OAK_SAPLING)
            ||
                mundo.getBlockState(posicionOrigen.offset(0,0,1)).is(Blocks.OAK_SAPLING)
                && mundo.getBlockState(posicionOrigen.offset(-1,0,0)).is(Blocks.OAK_SAPLING)
                && mundo.getBlockState(posicionOrigen.offset(-1,0,1)).is(Blocks.OAK_SAPLING)
            ||
                mundo.getBlockState(posicionOrigen.offset(0,0,-1)).is(Blocks.OAK_SAPLING)
                && mundo.getBlockState(posicionOrigen.offset(1,0,0)).is(Blocks.OAK_SAPLING)
                && mundo.getBlockState(posicionOrigen.offset(1,0,-1)).is(Blocks.OAK_SAPLING)
            ||
                mundo.getBlockState(posicionOrigen.offset(0,0,-1)).is(Blocks.OAK_SAPLING)
                && mundo.getBlockState(posicionOrigen.offset(-1,0,0)).is(Blocks.OAK_SAPLING)
                && mundo.getBlockState(posicionOrigen.offset(-1,0,-1)).is(Blocks.OAK_SAPLING)){

            alturaArbol = 18;

            for (int ejeY1 = 0; ejeY1 <= alturaArbol; ejeY1++){
                if ( ejeY1 == 0 ){

                    if (!mundo.getBlockState(posicionOrigen.offset(0, ejeY1, 0)).isAir()
                            && !mundo.getBlockState(posicionOrigen.offset(0, ejeY1, 0)).is(Blocks.OAK_SAPLING)
                            && !mundo.getBlockState(posicionOrigen.offset(0, ejeY1, 0)).is(BlockTags.LEAVES)
                            ||
                            !mundo.getBlockState(posicionOrigen.offset(0, ejeY1, 1)).isAir()
                                    && !mundo.getBlockState(posicionOrigen.offset(0, ejeY1, 0)).is(Blocks.OAK_SAPLING)
                                    && !mundo.getBlockState(posicionOrigen.offset(0, ejeY1, 1)).is(BlockTags.LEAVES)
                            ||
                            !mundo.getBlockState(posicionOrigen.offset(1, ejeY1, 0)).isAir()
                                    && !mundo.getBlockState(posicionOrigen.offset(0, ejeY1, 0)).is(Blocks.OAK_SAPLING)
                                    && !mundo.getBlockState(posicionOrigen.offset(1, ejeY1, 0)).is(BlockTags.LEAVES)
                            ||
                            !mundo.getBlockState(posicionOrigen.offset(0, ejeY1, -1)).isAir()
                                    && !mundo.getBlockState(posicionOrigen.offset(0, ejeY1, 0)).is(Blocks.OAK_SAPLING)
                                    && !mundo.getBlockState(posicionOrigen.offset(0, ejeY1, -1)).is(BlockTags.LEAVES)
                            ||
                            !mundo.getBlockState(posicionOrigen.offset(-1, ejeY1, 0)).isAir()
                                    && !mundo.getBlockState(posicionOrigen.offset(0, ejeY1, 0)).is(Blocks.OAK_SAPLING)
                                    && !mundo.getBlockState(posicionOrigen.offset(-1, ejeY1, 0)).is(BlockTags.LEAVES)) {
                        return false;
                    }

                } else {

                    if (!mundo.getBlockState(posicionOrigen.offset(0, ejeY1, 0)).isAir()
                            && !mundo.getBlockState(posicionOrigen.offset(0, ejeY1, 0)).is(BlockTags.LEAVES)
                            ||
                            !mundo.getBlockState(posicionOrigen.offset(0, ejeY1, 1)).isAir()
                                    && !mundo.getBlockState(posicionOrigen.offset(0, ejeY1, 1)).is(BlockTags.LEAVES)
                            ||
                            !mundo.getBlockState(posicionOrigen.offset(1, ejeY1, 0)).isAir()
                                    && !mundo.getBlockState(posicionOrigen.offset(1, ejeY1, 0)).is(BlockTags.LEAVES)
                            ||
                            !mundo.getBlockState(posicionOrigen.offset(0, ejeY1, -1)).isAir()
                                    && !mundo.getBlockState(posicionOrigen.offset(0, ejeY1, -1)).is(BlockTags.LEAVES)
                            ||
                            !mundo.getBlockState(posicionOrigen.offset(-1, ejeY1, 0)).isAir()
                                    && !mundo.getBlockState(posicionOrigen.offset(-1, ejeY1, 0)).is(BlockTags.LEAVES)) {
                        return false;
                    }

                }

            }

            if(!mundo.getBlockState(posicionOrigen.offset(0,3,0)).isAir()
                    && !mundo.getBlockState(posicionOrigen.offset(0,3,0)).is(BlockTags.LEAVES)){
                return false;
            }

            if(!mundo.getBlockState(posicionOrigen.offset(0,4,0)).isAir()
                    && !mundo.getBlockState(posicionOrigen.offset(0,4,0)).is(BlockTags.LEAVES)){
                return false;
            }

            for (int ejeY2 = 6; ejeY2 <= alturaArbol; ejeY2++){
                for (int ejeX = -6; ejeX <= 6; ejeX++){
                    for (int ejeZ = -6; ejeZ <= 6; ejeZ++){
                        if (!mundo.getBlockState(posicionOrigen.offset(ejeX, ejeY2, ejeZ)).isAir()
                                && !mundo.getBlockState(posicionOrigen.offset(ejeX, ejeY2, ejeZ)).is(BlockTags.LEAVES)) {
                            return false;
                        }

                    }

                }
            }

            String[] rotacion = {"roble_c1", "roble_c1_r1", "roble_c1_r2", "roble_c1_r3"};
            int variante = randomizador.nextInt(3);
            if(variante == 1){
                rotacion = new String[]{"roble_c2", "roble_c2_r1", "roble_c2_r2", "roble_c2_r3"};
            } else if (variante == 2) {
                rotacion = new String[]{"roble_c3", "roble_c3_r1", "roble_c3_r2", "roble_c3_r3"};
            }

            String nbtElegido = rotacion[randomizador.nextInt(rotacion.length)];

            StructureTemplateManager manager = mundo.getStructureManager();
            ResourceLocation nbtLocation = ResourceLocation.fromNamespaceAndPath(BiomasVanillaRenovadosMod.MODID, nbtElegido);
            Optional<StructureTemplate> templateOpt = manager.get(nbtLocation);

            if (templateOpt.isEmpty()) {
                System.err.println("No se encontró el archivo NBT de árbol: " + nbtLocation);
                return false;
            }

            StructureTemplate template = templateOpt.get();

            StructurePlaceSettings settings = new StructurePlaceSettings()
                    .setRotation(Rotation.NONE)
                    .setMirror(Mirror.NONE)
                    .setIgnoreEntities(false)
                    .setKnownShape(true)
                    .setLiquidSettings(LiquidSettings.IGNORE_WATERLOGGING);

            BlockPos placementPos = posicionOrigen.offset(-6, -1, -6);

            mundo.removeBlock(posicionOrigen, false);

            if(mundo.getBlockState(posicionOrigen.offset(0,0,1)).is(Blocks.OAK_SAPLING)
                && mundo.getBlockState(posicionOrigen.offset(1,0,0)).is(Blocks.OAK_SAPLING)
                && mundo.getBlockState(posicionOrigen.offset(1,0,1)).is(Blocks.OAK_SAPLING)){

                mundo.removeBlock(posicionOrigen.offset(0,0,1), false);
                mundo.removeBlock(posicionOrigen.offset(1,0,0), false);
                mundo.removeBlock(posicionOrigen.offset(1,0,1), false);

            } else if (mundo.getBlockState(posicionOrigen.offset(0, 0, 1)).is(Blocks.OAK_SAPLING)
                && mundo.getBlockState(posicionOrigen.offset(-1, 0, 0)).is(Blocks.OAK_SAPLING)
                && mundo.getBlockState(posicionOrigen.offset(-1, 0, 1)).is(Blocks.OAK_SAPLING)) {

                mundo.removeBlock(posicionOrigen.offset(0,0,1), false);
                mundo.removeBlock(posicionOrigen.offset(-1,0,0), false);
                mundo.removeBlock(posicionOrigen.offset(-1,0,1), false);

            } else if (mundo.getBlockState(posicionOrigen.offset(0,0,-1)).is(Blocks.OAK_SAPLING)
                && mundo.getBlockState(posicionOrigen.offset(1,0,0)).is(Blocks.OAK_SAPLING)
                && mundo.getBlockState(posicionOrigen.offset(1,0,-1)).is(Blocks.OAK_SAPLING)) {

                mundo.removeBlock(posicionOrigen.offset(0,0,-1), false);
                mundo.removeBlock(posicionOrigen.offset(1,0,0), false);
                mundo.removeBlock(posicionOrigen.offset(1,0,-1), false);

            } else {
                mundo.removeBlock(posicionOrigen.offset(0,0,-1), false);
                mundo.removeBlock(posicionOrigen.offset(-1,0,0), false);
                mundo.removeBlock(posicionOrigen.offset(-1,0,-1), false);
            }

            return template.placeInWorld(mundo, placementPos, placementPos, settings, randomizador, 2);

        } else{
                    int randomCategoria = randomizador.nextInt(2);

                    if (randomCategoria == 0){

                        alturaArbol = 12;

                        if(!mundo.getBlockState(posicionOrigen.above()).isAir()
                                && !mundo.getBlockState(posicionOrigen.above()).is(BlockTags.LEAVES)){
                            return false;
                        }

                        if(!mundo.getBlockState(posicionOrigen.offset(0,2,0)).isAir()
                                && !mundo.getBlockState(posicionOrigen.offset(0,2,0)).is(BlockTags.LEAVES)){
                            return false;
                        }

                        for (int ejeY = 4; ejeY <= alturaArbol; ejeY++){
                            for (int ejeX = -4; ejeX <= 4; ejeX++){
                                for (int ejeZ = -4; ejeZ <= 4; ejeZ++){
                                    if (!mundo.getBlockState(posicionOrigen.offset(ejeX, ejeY, ejeZ)).isAir()
                                            && !mundo.getBlockState(posicionOrigen.offset(ejeX, ejeY, ejeZ)).is(BlockTags.LEAVES)) {
                                        return false;
                                    }

                                }

                            }
                        }

                        String[] rotacion = {"roble_a1", "roble_a1_r1", "roble_a1_r2", "roble_a1_r3"};
                        int variante = randomizador.nextInt(3);
                        if(variante == 1){
                            rotacion = new String[]{"roble_a2", "roble_a2_r1", "roble_a2_r2", "roble_a2_r3"};
                        } else if (variante == 2) {
                            rotacion = new String[]{"roble_a3", "roble_a3_r1", "roble_a3_r2", "roble_a3_r3"};
                        }

                        String nbtElegido = rotacion[randomizador.nextInt(rotacion.length)];

                        StructureTemplateManager manager = mundo.getStructureManager();
                        ResourceLocation nbtLocation = ResourceLocation.fromNamespaceAndPath(BiomasVanillaRenovadosMod.MODID, nbtElegido);
                        Optional<StructureTemplate> templateOpt = manager.get(nbtLocation);

                        if (templateOpt.isEmpty()) {
                            System.err.println("No se encontró el archivo NBT de árbol: " + nbtLocation);
                            return false;
                        }

                        StructureTemplate template = templateOpt.get();

                        StructurePlaceSettings settings = new StructurePlaceSettings()
                                .setRotation(Rotation.NONE)
                                .setMirror(Mirror.NONE)
                                .setIgnoreEntities(false)
                                .setKnownShape(true)
                                .setLiquidSettings(LiquidSettings.IGNORE_WATERLOGGING);

                        BlockPos placementPos = posicionOrigen.offset(-4, -1, -4);

                        mundo.removeBlock(posicionOrigen, false);

                        return template.placeInWorld(mundo, placementPos, placementPos, settings, randomizador, 2);

                    } else {

                        alturaArbol = 15;

                        if(!mundo.getBlockState(posicionOrigen.above()).isAir()
                                && !mundo.getBlockState(posicionOrigen.above()).is(BlockTags.LEAVES)){
                            return false;
                        }

                        if(!mundo.getBlockState(posicionOrigen.offset(0,2,0)).isAir()
                                && !mundo.getBlockState(posicionOrigen.offset(0,2,0)).is(BlockTags.LEAVES)){
                            return false;
                        }

                        for (int ejeY = 4; ejeY <= alturaArbol; ejeY++){
                            for (int ejeX = -5; ejeX <= 5; ejeX++){
                                for (int ejeZ = -5; ejeZ <= 5; ejeZ++){
                                    if (!mundo.getBlockState(posicionOrigen.offset(ejeX, ejeY, ejeZ)).isAir()
                                            && !mundo.getBlockState(posicionOrigen.offset(ejeX, ejeY, ejeZ)).is(BlockTags.LEAVES)) {
                                        return false;
                                    }

                                }

                            }
                        }

                        String[] rotacion = {"roble_b1", "roble_b1_r1", "roble_b1_r2", "roble_b1_r3"};
                        int variante = randomizador.nextInt(3);
                        if(variante == 1){
                            rotacion = new String[]{"roble_b2", "roble_b2_r1", "roble_b2_r2", "roble_b2_r3"};
                        } else if (variante == 2) {
                            rotacion = new String[]{"roble_b3", "roble_b3_r1", "roble_b3_r2", "roble_b3_r3"};
                        }

                        String nbtElegido = rotacion[randomizador.nextInt(rotacion.length)];

                        StructureTemplateManager manager = mundo.getStructureManager();
                        ResourceLocation nbtLocation = ResourceLocation.fromNamespaceAndPath(BiomasVanillaRenovadosMod.MODID, nbtElegido);
                        Optional<StructureTemplate> templateOpt = manager.get(nbtLocation);

                        if (templateOpt.isEmpty()) {
                            System.err.println("No se encontró el archivo NBT de árbol: " + nbtLocation);
                            return false;
                        }

                        StructureTemplate template = templateOpt.get();

                        StructurePlaceSettings settings = new StructurePlaceSettings()
                                .setRotation(Rotation.NONE)
                                .setMirror(Mirror.NONE)
                                .setIgnoreEntities(false)
                                .setKnownShape(true)
                                .setLiquidSettings(LiquidSettings.IGNORE_WATERLOGGING);

                        BlockPos placementPos = posicionOrigen.offset(-5, -1, -5);

                        mundo.removeBlock(posicionOrigen, false);

                        return template.placeInWorld(mundo, placementPos, placementPos, settings, randomizador, 2);

                    }
        }

    }
}
