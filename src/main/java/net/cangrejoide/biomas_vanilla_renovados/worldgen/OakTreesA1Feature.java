// /home/cangrejoide/proyectosIDEA/Biomas-Vanilla-Renovados_Minecraft-Mod/src/main/java/net/cangrejoide/biomas_vanilla_renovados/worldgen/OakTreesA1Feature.java
package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

import java.util.Optional;

public class OakTreesA1Feature extends Feature<NoneFeatureConfiguration> {
    public OakTreesA1Feature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos pos = context.origin();
        RandomSource random = context.random();

        BlockState suelo = level.getBlockState(pos.below());
        if (!suelo.is(BlockTags.DIRT)) {
            return false;
        }

        BlockPos posicionObjetivo = pos.offset(0, 0, 0);

        BlockState bloqueEncontrado = level.getBlockState(posicionObjetivo);

        int ejeX=0;
        int ejeZ=0;

        for (ejeX = -2; ejeX <= 2; ejeX = ejeX + 2){
            for (ejeZ = -2; ejeZ <= 2; ejeZ = ejeZ + 2){
                posicionObjetivo = pos.offset(ejeX, 4, ejeZ);
                bloqueEncontrado = level.getBlockState(posicionObjetivo);
                if (!bloqueEncontrado.isAir()) {
                    return false;
                }
            }
        }

        for (ejeX = -3; ejeX <= 3; ejeX = ejeX + 2){
            for (ejeZ = -3; ejeZ <= 3; ejeZ = ejeZ + 2){
                posicionObjetivo = pos.offset(ejeX, 8, ejeZ);
                bloqueEncontrado = level.getBlockState(posicionObjetivo);
                if (ejeX < -2 || ejeX > 2 || ejeZ < -2 || ejeZ > 2){
                    if (!bloqueEncontrado.isAir() && !bloqueEncontrado.is(Blocks.OAK_LEAVES)) {
                        return false;
                    }
                }else {
                    if (!bloqueEncontrado.isAir()) {
                        return false;
                    }
                }

            }
        }


        String[] rotacion = {"roble_a1", "roble_a1_r1", "roble_a1_r2", "roble_a1_r3"};
        int variante = random.nextInt(3);
        if(variante == 1){
            rotacion = new String[]{"roble_a2", "roble_a2_r1", "roble_a2_r2", "roble_a2_r3"};
        } else if (variante == 2) {
            rotacion = new String[]{"roble_a3", "roble_a3_r1", "roble_a3_r2", "roble_a3_r3"};
        }

        String nbtElegido = rotacion[random.nextInt(rotacion.length)];

        StructureTemplateManager manager = level.getLevel().getStructureManager();
        ResourceLocation nbtLocation = ResourceLocation.fromNamespaceAndPath("biomas_vanilla_renovados", nbtElegido);
        Optional<StructureTemplate> templateOpt = manager.get(nbtLocation);

        if (templateOpt.isEmpty()) {
            return false;
        }

        StructureTemplate template = templateOpt.get();

        StructurePlaceSettings settings = new StructurePlaceSettings()
                .setRotation(Rotation.NONE)
                .setMirror(Mirror.NONE)
                .setIgnoreEntities(false);

        BlockPos placementPos = pos.offset(-4, -1, -4);

        return template.placeInWorld(level, placementPos, placementPos, settings, random, 2);
    }

}
