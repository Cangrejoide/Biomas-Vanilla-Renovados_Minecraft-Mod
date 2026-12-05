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
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

import java.util.Optional;

/**
 * Pico de la categoria B (5 de ancho, entierro 8).
 *
 * Mapa del flujo:
 * 1. Gate de configuracion.
 * 2. Roca debajo del origen (o dos bloques abajo si hay nieve en el medio).
 * 3. Aire a dos bloques del origen en la huella de 3x3.
 * 4. Solido a tres bloques del origen y en el fondo del NBT.
 * 5. Elegir variante (b1..b4) y rotacion.
 * 6. Colocar centrado y enterrado.
 */
public class PeakBFeature extends Feature<NoneFeatureConfiguration> {

    public PeakBFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        // 1. Gate de configuracion.
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationPeaks.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        // 2. Roca debajo: directa, o un bloque mas abajo si hay nieve en el medio.
        int entierro = 8;
        BlockState estadoRoca = mundo.getBlockState(posicionOrigen.offset(0, -1, 0));

        if (!estadoRoca.is(BlockTags.BASE_STONE_OVERWORLD)) {
            estadoRoca = mundo.getBlockState(posicionOrigen.offset(0, -2, 0));

            if (!estadoRoca.is(BlockTags.BASE_STONE_OVERWORLD)) {
                return false;
            }

            entierro = entierro + 1;
        }

        // 3. Aire a dos bloques del origen, en la huella de 3x3.
        for (int desplazamientoX = -1; desplazamientoX <= 1; desplazamientoX++) {
            for (int desplazamientoZ = -1; desplazamientoZ <= 1; desplazamientoZ++) {
                if (!mundo.getBlockState(posicionOrigen.offset(desplazamientoX, 2, desplazamientoZ)).isAir()) {
                    return false;
                }
            }
        }

        // 4. Solido a tres bloques del origen y en el fondo del NBT.
        for (int desplazamientoX = -1; desplazamientoX <= 1; desplazamientoX++) {
            for (int desplazamientoZ = -1; desplazamientoZ <= 1; desplazamientoZ++) {
                if (mundo.getBlockState(posicionOrigen.offset(desplazamientoX, -3, desplazamientoZ)).isAir()) {
                    return false;
                }
                if (mundo.getBlockState(posicionOrigen.offset(desplazamientoX, -entierro, desplazamientoZ)).isAir()) {
                    return false;
                }
            }
        }

        // 5. Variante y rotacion.
        String[] variantes = {
                "pico_b1",
                "pico_b2",
                "pico_b3",
                "pico_b4"
        };
        String varianteElegida = variantes[randomizador.nextInt(variantes.length)];
        String[] rotaciones = {
                varianteElegida,
                varianteElegida + "_r1",
                varianteElegida + "_r2",
                varianteElegida + "_r3"
        };
        String nbtElegido = rotaciones[randomizador.nextInt(rotaciones.length)];

        // 6. Colocar centrado y enterrado.
        int colocacion = 2;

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

        BlockPos posicionColocacion = posicionOrigen.offset(-colocacion, randomizador.nextInt(-entierro - 2,-entierro), -colocacion);

        return plantilla.placeInWorld(mundo, posicionColocacion, posicionColocacion, ajustes, randomizador, 2);
    }
}
