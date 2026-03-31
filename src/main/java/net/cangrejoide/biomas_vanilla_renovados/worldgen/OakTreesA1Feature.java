// /home/cangrejoide/proyectosIDEA/Biomas-Vanilla-Renovados_Minecraft-Mod/src/main/java/net/cangrejoide/biomas_vanilla_renovados/worldgen/OakTreesA1Feature.java
package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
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

        // --- FILTRO DE SUELO ---
        // Chequeamos el bloque que está justo DEBAJO de donde se quiere poner el árbol
        BlockState suelo = level.getBlockState(pos.below());

        // Opción A: Solo si es bloque de césped (Grass Block)
        if (!suelo.is(Blocks.GRASS_BLOCK)) {
            return false; // Si no hay césped, cancelamos la generación aquí
        }

        /* // Opción B (Más flexible): Si es cualquier tipo de tierra/pasto
        if (!suelo.is(BlockTags.DIRT)) {
            return false;
        }
        */

        // 1. Cargamos el administrador de estructuras
        StructureTemplateManager manager = level.getLevel().getStructureManager();

        // 2. Ruta de tu archivo NBT (en resources/data/modid/structure/mi_arbol.nbt)
        ResourceLocation nbtLocation = ResourceLocation.fromNamespaceAndPath("biomas_vanilla_renovados", "arbol");
        Optional<StructureTemplate> templateOpt = manager.get(nbtLocation);

        if (templateOpt.isEmpty()) {
            return false;
        }

        StructureTemplate template = templateOpt.get();

        // 3. Configuración de placement (rotación aleatoria para que no todos se vean iguales)
        StructurePlaceSettings settings = new StructurePlaceSettings()
                .setRotation(Rotation.getRandom(random))
                .setMirror(Mirror.NONE)
                .setIgnoreEntities(false);

        // Opcional: Ajustar la posición para que el árbol no quede flotando
        // (depende de cómo guardaste el NBT, a veces hay que bajarlo 1 bloque)
        BlockPos placementPos = pos.offset(-4, 0, -4);

        // 4. ¡Poner el árbol en el mundo!
        return template.placeInWorld(level, placementPos, placementPos, settings, random, 2);
    }

}
