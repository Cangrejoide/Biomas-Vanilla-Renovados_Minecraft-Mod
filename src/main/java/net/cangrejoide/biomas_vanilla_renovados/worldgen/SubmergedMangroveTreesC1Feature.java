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

public class SubmergedMangroveTreesC1Feature extends Feature<NoneFeatureConfiguration> {
    public SubmergedMangroveTreesC1Feature(Codec<NoneFeatureConfiguration> codec){ super(codec);}

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationTrees.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        // Sumergido: 1 bloque de agua y aire arriba.
        boolean agua1 = mundo.getBlockState(posicionOrigen.offset(0, 1, 0)).is(Blocks.WATER);
        boolean agua2 = mundo.getBlockState(posicionOrigen.offset(0, 2, 0)).isAir();
        if (!agua1 || !agua2) {
            return false;
        }

        if (!mundo.getBlockState(posicionOrigen.below()).is(BlockTags.DIRT)) {
            return false;
        }
        // Suelo: cuadrado de ancho - 4 (permite que el fondo esté 1 bloque más abajo).
        for (int sueloX = -3; sueloX <= 3; sueloX+=2) {
            for (int sueloZ = -3; sueloZ <= 3; sueloZ+=2) {
                if (!mundo.getBlockState(posicionOrigen.offset(sueloX, -2, sueloZ)).is(BlockTags.DIRT)
                        && !mundo.getBlockState(posicionOrigen.offset(sueloX, -2, sueloZ)).is(Blocks.SAND)
                        && !mundo.getBlockState(posicionOrigen.offset(sueloX, -2, sueloZ)).is(Blocks.CLAY)
                        && !mundo.getBlockState(posicionOrigen.offset(sueloX, -2, sueloZ)).is(Blocks.GRAVEL)) {
                    return false;
                }
            }
        }

        for (int ejeX = -5; ejeX <= 5; ejeX = ejeX + 2){
            for (int ejeZ = -5; ejeZ <= 5; ejeZ = ejeZ + 2){
                if (ejeX < -3 || ejeX > 3 || ejeZ < -3 || ejeZ > 3){
                    if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 8, ejeZ)).isAir()
                            && !mundo.getBlockState(posicionOrigen.offset(ejeX, 8, ejeZ)).is(BlockTags.LEAVES)) {
                        return false;
                    }
                } else if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 8, ejeZ)).isAir()){
                    return false;
                }
            }
        }

        for (int ejeX = -4; ejeX <= 4; ejeX = ejeX + 2){
            for (int ejeZ = -4; ejeZ <= 4; ejeZ = ejeZ + 2){
                if (ejeX < -3 || ejeX > 3 || ejeZ < -3 || ejeZ > 3){
                    if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 10, ejeZ)).isAir()
                            && !mundo.getBlockState(posicionOrigen.offset(ejeX, 10, ejeZ)).is(BlockTags.LEAVES)) {
                        return false;
                    }
                } else if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 10, ejeZ)).isAir()){
                    return false;
                }
            }
        }

        for (int ejeX = -5; ejeX <= 5; ejeX = ejeX + 2){
            for (int ejeZ = -5; ejeZ <= 5; ejeZ = ejeZ + 2){
                if (ejeX < -3 || ejeX > 3 || ejeZ < -3 || ejeZ > 3){
                    if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 12, ejeZ)).isAir()
                            && !mundo.getBlockState(posicionOrigen.offset(ejeX, 12, ejeZ)).is(BlockTags.LEAVES)) {
                        return false;
                    }
                } else if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 12, ejeZ)).isAir()){
                    return false;
                }
            }
        }

        String[] rotacion = {"mangle_sumergido_c1", "mangle_sumergido_c1_r1", "mangle_sumergido_c1_r2", "mangle_sumergido_c1_r3"};
        int variante = randomizador.nextInt(3);
        if(variante == 1){
            rotacion = new String[]{"mangle_sumergido_c2", "mangle_sumergido_c2_r1", "mangle_sumergido_c2_r2", "mangle_sumergido_c2_r3"};
        } else if (variante == 2) {
            rotacion = new String[]{"mangle_sumergido_c3", "mangle_sumergido_c3_r1", "mangle_sumergido_c3_r2", "mangle_sumergido_c3_r3"};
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
                .setLiquidSettings(LiquidSettings.APPLY_WATERLOGGING);

        BlockPos posicionColocacion = posicionOrigen.offset(-5, -2, -5);

        return plantilla.placeInWorld(mundo, posicionColocacion, posicionColocacion, ajustes, randomizador, 2);
    }
}
