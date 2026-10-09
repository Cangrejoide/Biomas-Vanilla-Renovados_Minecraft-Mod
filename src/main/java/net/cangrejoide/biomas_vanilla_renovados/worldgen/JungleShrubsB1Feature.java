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

public class JungleShrubsB1Feature extends Feature<NoneFeatureConfiguration> {
    public JungleShrubsB1Feature(Codec<NoneFeatureConfiguration> codec){ super(codec);}

    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationShrubs.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        if (!mundo.getBlockState(posicionOrigen.below()).is(BlockTags.DIRT)) {
            return false;
        }

        for (int ejeX = -3; ejeX <= 3; ejeX++){
            for (int ejeZ = -3; ejeZ <= 3; ejeZ++){
                if (ejeX < -2 || ejeX > 2 || ejeZ < -2 || ejeZ > 2){
                    if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 2, ejeZ)).isAir()
                            && !mundo.getBlockState(posicionOrigen.offset(ejeX, 2, ejeZ)).is(BlockTags.LEAVES)) {
                        return false;
                    }
                } else if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 2, ejeZ)).isAir()){
                    return false;
                }
            }
        }

        for (int ejeX = -3; ejeX <= 3; ejeX++){
            for (int ejeZ = -3; ejeZ <= 3; ejeZ++){
                if (ejeX < -2 || ejeX > 2 || ejeZ < -2 || ejeZ > 2){
                    if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 4, ejeZ)).isAir()
                            && !mundo.getBlockState(posicionOrigen.offset(ejeX, 4, ejeZ)).is(BlockTags.LEAVES)) {
                        return false;
                    }
                } else if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 4, ejeZ)).isAir()){
                    return false;
                }
            }
        }

        String[] rotacion = {"jungla_arbusto_b1", "jungla_arbusto_b1_r1", "jungla_arbusto_b1_r2", "jungla_arbusto_b1_r3"};
        int variante = randomizador.nextInt(3);
        if(variante == 1){
            rotacion = new String[]{"jungla_arbusto_b2", "jungla_arbusto_b2_r1", "jungla_arbusto_b2_r2", "jungla_arbusto_b2_r3"};
        } else if (variante == 2) {
            rotacion = new String[]{"jungla_arbusto_b3", "jungla_arbusto_b3_r1", "jungla_arbusto_b3_r2", "jungla_arbusto_b3_r3"};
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

        BlockPos placementPos = posicionOrigen.offset(-3, -1, -3);

        return template.placeInWorld(mundo, placementPos, placementPos, settings, randomizador, 2);
    }
}
