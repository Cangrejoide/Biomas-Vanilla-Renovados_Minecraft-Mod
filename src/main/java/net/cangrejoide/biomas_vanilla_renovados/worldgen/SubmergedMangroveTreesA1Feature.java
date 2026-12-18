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

public class SubmergedMangroveTreesA1Feature extends Feature<NoneFeatureConfiguration> {
    public SubmergedMangroveTreesA1Feature(Codec<NoneFeatureConfiguration> codec){ super(codec);}

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationTrees.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        // Sumergido: 2 bloques de agua y aire arriba.
        boolean agua1 = mundo.getBlockState(posicionOrigen.offset(0, 1, 0)).is(Blocks.WATER);
        boolean agua2 = mundo.getBlockState(posicionOrigen.offset(0, 2, 0)).is(Blocks.WATER);
        boolean agua3 = mundo.getBlockState(posicionOrigen.offset(0, 3, 0)).isAir();
        if (!agua1 || !agua2 || !agua3) {
            return false;
        }

        if (!mundo.getBlockState(posicionOrigen.below()).is(BlockTags.DIRT)) {
            return false;
        }
        // Suelo: cuadrado de ancho - 4 (permite que el fondo esté 1 bloque más abajo).
        for (int sueloX = -1; sueloX <= 1; sueloX+=2) {
            for (int sueloZ = -1; sueloZ <= 1; sueloZ+=2) {
                if (!mundo.getBlockState(posicionOrigen.offset(sueloX, -1, sueloZ)).is(BlockTags.DIRT)
                    && !mundo.getBlockState(posicionOrigen.offset(sueloX, -1, sueloZ)).is(Blocks.SAND)
                    && !mundo.getBlockState(posicionOrigen.offset(sueloX, -1, sueloZ)).is(Blocks.CLAY)
                    && !mundo.getBlockState(posicionOrigen.offset(sueloX, -1, sueloZ)).is(Blocks.GRAVEL)) {
                    return false;
                }
            }
        }

        for (int ejeX = -3; ejeX <= 3; ejeX = ejeX + 2){
            for (int ejeZ = -3; ejeZ <= 3; ejeZ = ejeZ + 2){
                if (ejeX < -1 || ejeX > 1 || ejeZ < -1 || ejeZ > 1){
                    if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 5, ejeZ)).isAir()
                            && !mundo.getBlockState(posicionOrigen.offset(ejeX, 5, ejeZ)).is(BlockTags.LEAVES)) {
                        return false;
                    }
                } else if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 5, ejeZ)).isAir()){
                    return false;
                }
            }
        }

        for (int ejeX = -2; ejeX <= 2; ejeX = ejeX + 2){
            for (int ejeZ = -2; ejeZ <= 2; ejeZ = ejeZ + 2){
                if (ejeX < -1 || ejeX > 1 || ejeZ < -1 || ejeZ > 1){
                    if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 7, ejeZ)).isAir()
                            && !mundo.getBlockState(posicionOrigen.offset(ejeX, 7, ejeZ)).is(BlockTags.LEAVES)) {
                        return false;
                    }
                } else if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 7, ejeZ)).isAir()){
                    return false;
                }
            }
        }

        for (int ejeX = -3; ejeX <= 3; ejeX = ejeX + 2){
            for (int ejeZ = -3; ejeZ <= 3; ejeZ = ejeZ + 2){
                if (ejeX < -1 || ejeX > 1 || ejeZ < -1 || ejeZ > 1){
                    if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 9, ejeZ)).isAir()
                            && !mundo.getBlockState(posicionOrigen.offset(ejeX, 9, ejeZ)).is(BlockTags.LEAVES)) {
                        return false;
                    }
                } else if (!mundo.getBlockState(posicionOrigen.offset(ejeX, 9, ejeZ)).isAir()){
                    return false;
                }
            }
        }

        String[] rotacion = {"mangle_sumergido_a1", "mangle_sumergido_a1_r1", "mangle_sumergido_a1_r2", "mangle_sumergido_a1_r3"};
        int variante = randomizador.nextInt(3);
        if(variante == 1){
            rotacion = new String[]{"mangle_sumergido_a2", "mangle_sumergido_a2_r1", "mangle_sumergido_a2_r2", "mangle_sumergido_a2_r3"};
        } else if (variante == 2) {
            rotacion = new String[]{"mangle_sumergido_a3", "mangle_sumergido_a3_r1", "mangle_sumergido_a3_r2", "mangle_sumergido_a3_r3"};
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

        BlockPos posicionColocacion = posicionOrigen.offset(-3, -1, -3);

        return plantilla.placeInWorld(mundo, posicionColocacion, posicionColocacion, ajustes, randomizador, 2);
    }
}
