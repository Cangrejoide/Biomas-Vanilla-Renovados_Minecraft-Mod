package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosMod;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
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
 * Roca costera de la categoría A.
 *
 * Mapa del flujo:
 * 1. Gate de configuración.
 * 2. Toda la base (el ancho del NBT) tiene que ser roca.
 * 3. A dos bloques arriba del origen tiene que haber aire o agua.
 * 4. Elegir variante (a1..a4) y rotación.
 * 5. Colocar la plantilla centrada y enterrada tres bloques.
 */
public class CoastalRockAFeature extends Feature<NoneFeatureConfiguration> {

    public CoastalRockAFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        // 1. Gate de configuración.
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationStonyShoreCoastalRocks.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        // 2. Toda la base tiene que ser roca. El NBT mide 3x3, así que se
        //    comprueba el origen y las ocho celdas de alrededor.
        int colocacion = 1;

        for (int desplazamientoX = -colocacion; desplazamientoX <= colocacion; desplazamientoX++) {
            for (int desplazamientoZ = -colocacion; desplazamientoZ <= colocacion; desplazamientoZ++) {
                BlockPos posicionBase = posicionOrigen.offset(desplazamientoX, -1, desplazamientoZ);
                BlockState estadoBase = mundo.getBlockState(posicionBase);

                if (!estadoBase.is(BlockTags.BASE_STONE_OVERWORLD) && !estadoBase.is(Blocks.GRAVEL)) {
                    return false;
                }
            }
        }

        // 3. A dos bloques arriba del origen tiene que haber aire o agua, en
        //    toda la medida de la base.
        for (int desplazamientoX = -colocacion; desplazamientoX <= colocacion; desplazamientoX++) {
            for (int desplazamientoZ = -colocacion; desplazamientoZ <= colocacion; desplazamientoZ++) {
                BlockPos posicionArriba = posicionOrigen.offset(desplazamientoX, 2, desplazamientoZ);
                BlockState estadoArriba = mundo.getBlockState(posicionArriba);
                boolean esAireOAgua = estadoArriba.isAir()
                        || estadoArriba.getFluidState().is(FluidTags.WATER);

                if (!esAireOAgua) {
                    return false;
                }
            }
        }

        // 4. Variante y rotación.
        String[] variantes = {
                "roca_costera_a1",
                "roca_costera_a2",
                "roca_costera_a3",
                "roca_costera_a4"
        };
        String varianteElegida = variantes[randomizador.nextInt(variantes.length)];
        String[] rotaciones = {
                varianteElegida,
                varianteElegida + "_r1",
                varianteElegida + "_r2",
                varianteElegida + "_r3"
        };
        String nbtElegido = rotaciones[randomizador.nextInt(rotaciones.length)];

        // 5. Colocar la plantilla centrada. Los NBT de la categoría A miden 3x3
        //    y se entierran tres bloques bajo el origen.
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

        BlockPos posicionColocacion = posicionOrigen.offset(-1, randomizador.nextInt(-5, -4), -1);

        return plantilla.placeInWorld(mundo, posicionColocacion, posicionColocacion, ajustes, randomizador, 2);
    }
}
