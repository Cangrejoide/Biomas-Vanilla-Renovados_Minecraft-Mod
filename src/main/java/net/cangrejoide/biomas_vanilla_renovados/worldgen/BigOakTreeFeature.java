package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosMod;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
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

public class BigOakTreeFeature extends Feature<NoneFeatureConfiguration> {
    public BigOakTreeFeature(Codec<NoneFeatureConfiguration> codec){ super(codec); }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationTrees.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();


        if (!mundo.getBlockState(posicionOrigen.offset(0, -1, 0)).is(BlockTags.DIRT)
                || !mundo.getBlockState(posicionOrigen.offset(0, -1, 1)).is(BlockTags.DIRT)
                || !mundo.getBlockState(posicionOrigen.offset(1, -1, 0)).is(BlockTags.DIRT)
                || !mundo.getBlockState(posicionOrigen.offset(1, -1, 1)).is(BlockTags.DIRT)){
            return false;
        }

        for (int ejeX = -7; ejeX <= 7; ejeX = ejeX + 2){
            for (int ejeZ = -7; ejeZ <= 7; ejeZ = ejeZ + 2){
                if (ejeX < -5 || ejeX > 5 || ejeZ < -5 || ejeZ > 5){
                    if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 4, ejeZ)).isAir()
                            && !mundo.getBlockState(posicionOrigen.offset(ejeX, 4, ejeZ)).is(BlockTags.LEAVES)) {
                        return false;
                    }
                } else if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 4, ejeZ)).isAir()){
                    return false;
                }
            }
        }

        for (int ejeX = -6; ejeX <= 6; ejeX = ejeX + 2){
            for (int ejeZ = -6; ejeZ <= 6; ejeZ = ejeZ + 2){
                if (ejeX < -5 || ejeX > 5 || ejeZ < -5 || ejeZ > 5){
                    if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 10, ejeZ)).isAir()
                            && !mundo.getBlockState(posicionOrigen.offset(ejeX, 10, ejeZ)).is(BlockTags.LEAVES)) {
                        return false;
                    }
                } else if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 10, ejeZ)).isAir()){
                    return false;
                }
            }
        }


        String[] rotacion = {"roble_ancho", "roble_ancho_r1", "roble_ancho_r2", "roble_ancho_r3"};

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

        BlockPos posicionColocacion = posicionOrigen.offset(-7, -1, -7);

        return plantilla.placeInWorld(mundo, posicionColocacion, posicionColocacion, ajustes, randomizador, 2);
    }
}
