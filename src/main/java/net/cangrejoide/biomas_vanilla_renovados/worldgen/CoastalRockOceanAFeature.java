package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosMod;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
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
 * Roca costera de la categoría A en biomas de océano.
 *
 * Mapa del flujo:
 * 1. Gate de configuración.
 * 2. Base en el bloque debajo del origen.
 * 3. Agua arriba del centro.
 * 4. Los cuatro vecinos de la base tienen que ser sólidos (no aire, no agua).
 * 5. Espacio libre alrededor de la parte alta: 3x3 a y=+1.
 * 6. Elegir variante (a1..a4) y rotación.
 * 7. Colocar la plantilla centrada y enterrada tres bloques.
 */
public class CoastalRockOceanAFeature extends Feature<NoneFeatureConfiguration> {

    public CoastalRockOceanAFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        // 1. Gate de configuración.
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationCoastalRocks.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        // 2. Base en el bloque debajo del origen.
        BlockPos posicionBase = posicionOrigen.offset(0, -1, 0);
        BlockState estadoBase = mundo.getBlockState(posicionBase);

        boolean esSueloOceano = estadoBase.is(Blocks.DIRT)
                || estadoBase.is(Blocks.CLAY)
                || estadoBase.is(Blocks.SAND)
                || estadoBase.is(Blocks.GRAVEL)
                || estadoBase.is(Blocks.STONE)
                || estadoBase.is(Blocks.GRANITE)
                || estadoBase.is(Blocks.DIORITE)
                || estadoBase.is(Blocks.ANDESITE)
                || estadoBase.is(Blocks.TUFF);

        if (!esSueloOceano) {
            return false;
        }

        // 3. Agua arriba del centro.
        if (!mundo.getFluidState(posicionOrigen.offset(0, 1, 0)).is(FluidTags.WATER)) {
            return false;
        }

        // 4. Los cuatro vecinos de la base tienen que ser sólidos (no aire, no agua).
        BlockPos posicionNorte = posicionBase.offset(0, 0, -1);
        BlockPos posicionSur = posicionBase.offset(0, 0, 1);
        BlockPos posicionEste = posicionBase.offset(1, 0, 0);
        BlockPos posicionOeste = posicionBase.offset(-1, 0, 0);

        BlockState estadoNorte = mundo.getBlockState(posicionNorte);
        BlockState estadoSur = mundo.getBlockState(posicionSur);
        BlockState estadoEste = mundo.getBlockState(posicionEste);
        BlockState estadoOeste = mundo.getBlockState(posicionOeste);

        boolean vecinosSolidos = !estadoNorte.isAir() && !estadoNorte.getFluidState().is(FluidTags.WATER)
                && !estadoSur.isAir() && !estadoSur.getFluidState().is(FluidTags.WATER)
                && !estadoEste.isAir() && !estadoEste.getFluidState().is(FluidTags.WATER)
                && !estadoOeste.isAir() && !estadoOeste.getFluidState().is(FluidTags.WATER);

        if (!vecinosSolidos) {
            return false;
        }

        // 5. Espacio libre alrededor de la parte alta: 3x3 a y=+1.
        int colocacion = 1;

        for (int desplazamientoX = -colocacion; desplazamientoX <= colocacion; desplazamientoX++) {
            for (int desplazamientoZ = -colocacion; desplazamientoZ <= colocacion; desplazamientoZ++) {
                BlockPos posicionArriba = posicionOrigen.offset(desplazamientoX, 1, desplazamientoZ);
                BlockState estadoArriba = mundo.getBlockState(posicionArriba);
                boolean esBorde = desplazamientoX == -colocacion || desplazamientoX == colocacion
                        || desplazamientoZ == -colocacion || desplazamientoZ == colocacion;
                boolean esAireOAgua = estadoArriba.isAir()
                        || estadoArriba.getFluidState().is(FluidTags.WATER);

                if (esBorde) {
                    boolean esAireAguaORoca = esAireOAgua
                            || estadoArriba.is(Blocks.STONE)
                            || estadoArriba.is(Blocks.GRANITE)
                            || estadoArriba.is(Blocks.DIORITE)
                            || estadoArriba.is(Blocks.ANDESITE)
                            || estadoArriba.is(Blocks.TUFF);

                    if (!esAireAguaORoca) {
                        return false;
                    }
                } else {
                    if (!esAireOAgua) {
                        return false;
                    }
                }
            }
        }

        // 6. Variante y rotación.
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

        // 7. Colocar la plantilla centrada. Los NBT de la categoría A miden 3x3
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

        BlockPos posicionColocacion = posicionOrigen.offset(-colocacion, -3, -colocacion);

        return plantilla.placeInWorld(mundo, posicionColocacion, posicionColocacion, ajustes, randomizador, 2);
    }
}
