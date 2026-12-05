package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosMod;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

import java.util.Optional;

public class SpruceTreesB1Feature extends Feature<NoneFeatureConfiguration> {
    public SpruceTreesB1Feature (Codec<NoneFeatureConfiguration> codec) { super(codec); }
    
    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationTrees.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        // En biomas nevados (grove) el arbol se entierra un bloque mas si hay nieve sobre tierra.
        int desplazamientoY = -1;
        boolean sueloNevado = (mundo.getBlockState(posicionOrigen.below()).is(Blocks.SNOW)
                || mundo.getBlockState(posicionOrigen.below()).is(Blocks.SNOW_BLOCK))
                && mundo.getBlockState(posicionOrigen.offset(0, -2, 0)).is(BlockTags.DIRT);
        if (sueloNevado) {
            desplazamientoY = -2;
        }
        int capaBase = desplazamientoY + 1;

        if (sueloNevado) {
            if (!mundo.getBlockState(posicionOrigen.offset(0, -2, 0)).is(BlockTags.DIRT)) {
                return false;
            }
        } else if (!mundo.getBlockState(posicionOrigen.below()).is(BlockTags.DIRT)) {
            return false;
        }

        for (int ejeX = -5; ejeX <= 5; ejeX = ejeX + 2){
            for (int ejeZ = -5; ejeZ <= 5; ejeZ = ejeZ + 2){
                if (ejeX < -3 || ejeX > 3 || ejeZ < -3 || ejeZ > 3){
                    if (!mundo.getBlockState(posicionOrigen.offset(ejeX, capaBase + 2, ejeZ)).isAir()
                            && !mundo.getBlockState(posicionOrigen.offset(ejeX, capaBase + 2, ejeZ)).is(BlockTags.LEAVES)) {
                        return false;
                    }
                } else if (!mundo.getBlockState(posicionOrigen.offset(ejeX, capaBase + 2, ejeZ)).isAir()){
                    return false;
                }
            }
        }

        for (int ejeX = -4; ejeX <= 4; ejeX = ejeX + 2){
            for (int ejeZ = -4; ejeZ <= 4; ejeZ = ejeZ + 2){
                if (ejeX < -3 || ejeX > 3 || ejeZ < -3 || ejeZ > 3){
                    if (!mundo.getBlockState(posicionOrigen.offset(ejeX, capaBase + 6, ejeZ)).isAir()
                            && !mundo.getBlockState(posicionOrigen.offset(ejeX, capaBase + 6, ejeZ)).is(BlockTags.LEAVES)) {
                        return false;
                    }
                } else if (!mundo.getBlockState(posicionOrigen.offset(ejeX, capaBase + 6, ejeZ)).isAir()){
                    return false;
                }
            }
        }

        for (int ejeX = -3; ejeX <= 3; ejeX = ejeX + 2){
            for (int ejeZ = -3; ejeZ <= 3; ejeZ = ejeZ + 2){

                if (!mundo.getBlockState(posicionOrigen.offset(ejeX, capaBase + 10, ejeZ)).isAir()){
                    return false;
                }
            }
        }


        String[] rotacion = {"abeto_b1", "abeto_b1_r1", "abeto_b1_r2", "abeto_b1_r3"};
        int variante = randomizador.nextInt(3);
        if(variante == 1){
            rotacion = new String[]{"abeto_b2", "abeto_b2_r1", "abeto_b2_r2", "abeto_b2_r3"};
        } else if (variante == 2) {
            rotacion = new String[]{"abeto_b3", "abeto_b3_r1", "abeto_b3_r2", "abeto_b3_r3"};
        }

        String nbtElegido = rotacion[randomizador.nextInt(rotacion.length)];

        StructureTemplateManager administradorPlantillas = mundo.getLevel().getStructureManager();
        ResourceLocation ubicacionNbt = ResourceLocation.fromNamespaceAndPath(BiomasVanillaRenovadosMod.MODID, nbtElegido);
        Optional<StructureTemplate> plantillaOpcional = administradorPlantillas.get(ubicacionNbt);

        if (plantillaOpcional.isEmpty()) {
            return false;
        }

        StructureTemplate plantilla = plantillaOpcional.get();

        StructurePlaceSettings ajustes = new StructurePlaceSettings()
                .setRotation(Rotation.NONE)
                .setMirror(Mirror.NONE)
                .setIgnoreEntities(false)
                .setKnownShape(true)
                .setLiquidSettings(LiquidSettings.IGNORE_WATERLOGGING);

        BlockPos posicionColocacion = posicionOrigen.offset(-5, desplazamientoY, -5);

        return plantilla.placeInWorld(mundo, posicionColocacion, posicionColocacion, ajustes, randomizador, 2);
    }
}
