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

public class YoungBirchTreesA1Feature extends Feature<NoneFeatureConfiguration> {
    public YoungBirchTreesA1Feature(Codec<NoneFeatureConfiguration> codec){ super(codec); }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationYoungTrees.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        if (!mundo.getBlockState(posicionOrigen.below()).is(BlockTags.DIRT)) {
            return false;
        } else if (!mundo.getBlockState(posicionOrigen.offset(0, 9, 0)).isAir()
                && !mundo.getBlockState(posicionOrigen.offset(0, 9, 0)).is(BlockTags.LEAVES)) {
            return false;
        }
        for (int ejeX = -2; ejeX <= 2; ejeX++){
            for (int ejeZ = -2; ejeZ <= 2; ejeZ++){
                if (ejeX < -1 || ejeX > 1 || ejeZ < -1 || ejeZ > 1){
                    if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 3, ejeZ)).isAir()
                            && !mundo.getBlockState(posicionOrigen.offset(ejeX, 3, ejeZ)).is(BlockTags.LEAVES)) {
                        return false;
                    }
                } else if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 3, ejeZ)).isAir()){
                    return false;
                }
            }
        }

        String[] rotacion = {"abedul_latizo_a1", "abedul_latizo_a1_r1", "abedul_latizo_a1_r2", "abedul_latizo_a1_r3"};
        int variante = randomizador.nextInt(4);
        if(variante == 1){
            rotacion = new String[]{"abedul_latizo_a2", "abedul_latizo_a2_r1", "abedul_latizo_a2_r2", "abedul_latizo_a2_r3"};
        } else if (variante == 2) {
            rotacion = new String[]{"abedul_latizo_a3", "abedul_latizo_a3_r1", "abedul_latizo_a3_r2", "abedul_latizo_a3_r3"};
        } else if (variante == 3) {
            rotacion = new String[]{"abedul_latizo_a4", "abedul_latizo_a4_r1", "abedul_latizo_a4_r2", "abedul_latizo_a4_r3"};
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

        BlockPos posicionColocacion = posicionOrigen.offset(-2, -1, -2);

        return plantilla.placeInWorld(mundo, posicionColocacion, posicionColocacion, ajustes, randomizador, 2);
    }
}
