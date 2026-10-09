package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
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

public class AcaciaTreesB1Feature extends Feature<NoneFeatureConfiguration> {
    public AcaciaTreesB1Feature(Codec<NoneFeatureConfiguration> codec){ super(codec);}

    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationTrees.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        if (!mundo.getBlockState(posicionOrigen.below()).is(BlockTags.DIRT)) {
            return false;
        }

        for (int ejeX = -5; ejeX <= 5; ejeX = ejeX + 2){
            for (int ejeZ = -5; ejeZ <= 5; ejeZ = ejeZ + 2){
                if (ejeX < -2 || ejeX > 2 || ejeZ < -2 || ejeZ > 2){
                    if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 7, ejeZ)).isAir()
                            && !mundo.getBlockState(posicionOrigen.offset(ejeX, 7, ejeZ)).is(BlockTags.LEAVES)) {
                        return false;
                    }
                } else if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 7, ejeZ)).isAir()){
                    return false;
                }
            }
        }

        String[] rotacion = {"acacia_b1", "acacia_b1_r1", "acacia_b1_r2", "acacia_b1_r3"};
        int variante = randomizador.nextInt(3);
        if(variante == 1){
            rotacion = new String[]{"acacia_b2", "acacia_b2_r1", "acacia_b2_r2", "acacia_b2_r3"};
        } else if (variante == 2) {
            rotacion = new String[]{"acacia_b3", "acacia_b3_r1", "acacia_b3_r2", "acacia_b3_r3"};
        }

        String nbtElegido = rotacion[randomizador.nextInt(rotacion.length)];

        StructureTemplateManager manager = mundo.getLevel().getStructureManager();
        ResourceLocation nbtLocation = ResourceLocation.fromNamespaceAndPath("biomas_vanilla_renovados", nbtElegido);
        Optional<StructureTemplate> templateOpt = manager.get(nbtLocation);

        if (templateOpt.isEmpty()) {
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

        return template.placeInWorld(mundo, placementPos, placementPos, settings, randomizador, 2);
    }
}
