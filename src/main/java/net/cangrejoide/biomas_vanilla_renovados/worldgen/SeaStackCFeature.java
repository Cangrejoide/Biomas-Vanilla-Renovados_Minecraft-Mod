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
 * Farallon de la categoria C: la roca mas grande, con variantes normales y enraizadas.
 *
 * Mapa del flujo:
 * 1. Gate de configuracion.
 * 2. Base en el bloque debajo del origen.
 * 3. Agua arriba o a tres bloques en alguna direccion.
 * 4. Espacio libre arriba y solido abajo, en un cuadrado de 9x9.
 * 5. Elegir normal o enraizado, variante (c1..c4) y rotacion.
 * 6. Colocar la plantilla centrada y enterrada seis bloques.
 */
public class SeaStackCFeature extends Feature<NoneFeatureConfiguration> {

    private final int probabilidadEnraizado;

    public SeaStackCFeature(Codec<NoneFeatureConfiguration> codec, int probabilidadEnraizado) {
        super(codec);
        this.probabilidadEnraizado = probabilidadEnraizado;
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        // 1. Gate de configuracion.
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationStackRocks.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        // 2. Base en el bloque debajo del origen.
        BlockPos posicionBase = posicionOrigen.offset(0, -1, 0);
        BlockState estadoBase = mundo.getBlockState(posicionBase);

        boolean esSueloOceano = estadoBase.is(Blocks.GRASS_BLOCK)
                || estadoBase.is(Blocks.DIRT)
                || estadoBase.is(Blocks.SAND)
                || estadoBase.is(Blocks.GRAVEL)
                || estadoBase.is(Blocks.CLAY)
                || estadoBase.is(Blocks.STONE)
                || estadoBase.is(Blocks.GRANITE)
                || estadoBase.is(Blocks.DIORITE)
                || estadoBase.is(Blocks.ANDESITE)
                || estadoBase.is(Blocks.TUFF);

        if (!esSueloOceano) {
            return false;
        }

        // 3. Agua arriba o a tres bloques en alguna de las cuatro direcciones.
        boolean hayAgua = mundo.getFluidState(posicionOrigen.offset(0, 1, 0)).is(FluidTags.WATER)
                || mundo.getFluidState(posicionOrigen.offset(0, 0, 3)).is(FluidTags.WATER)
                || mundo.getFluidState(posicionOrigen.offset(3, 0, 0)).is(FluidTags.WATER)
                || mundo.getFluidState(posicionOrigen.offset(0, 0, -3)).is(FluidTags.WATER)
                || mundo.getFluidState(posicionOrigen.offset(-3, 0, 0)).is(FluidTags.WATER);

        if (!hayAgua) {
            return false;
        }

        // 4. Espacio: aire a y=+4 y solido a y=-4 en el cuadrado de 9x9.
        int colocacion = 5;
        int radioBase = 4;

        for (int desplazamientoX = -radioBase; desplazamientoX <= radioBase; desplazamientoX++) {
            for (int desplazamientoZ = -radioBase; desplazamientoZ <= radioBase; desplazamientoZ++) {
                BlockPos posicionArriba = posicionOrigen.offset(desplazamientoX, 4, desplazamientoZ);
                BlockPos posicionAbajo = posicionOrigen.offset(desplazamientoX, -4, desplazamientoZ);
                BlockState estadoAbajo = mundo.getBlockState(posicionAbajo);

                if (!mundo.getBlockState(posicionArriba).isAir()) {
                    return false;
                }

                if (estadoAbajo.isAir() || estadoAbajo.getFluidState().is(FluidTags.WATER)) {
                    return false;
                }
            }
        }

        // 5. Normal o enraizado, variante y rotacion.
        boolean esEnraizado = randomizador.nextInt(100) < probabilidadEnraizado;
        String[] variantes;

        if (esEnraizado) {
            variantes = new String[]{
                    "farallon_enraizado_c1",
                    "farallon_enraizado_c2",
                    "farallon_enraizado_c3",
                    "farallon_enraizado_c4"
            };
        } else {
            variantes = new String[]{
                    "farallon_c1",
                    "farallon_c2",
                    "farallon_c3",
                    "farallon_c4"
            };
        }

        String varianteElegida = variantes[randomizador.nextInt(variantes.length)];
        String[] rotaciones = {
                varianteElegida,
                varianteElegida + "_r1",
                varianteElegida + "_r2",
                varianteElegida + "_r3"
        };
        String nbtElegido = rotaciones[randomizador.nextInt(rotaciones.length)];

        // 6. Colocar la plantilla centrada. Los NBT de la categoria C miden 11x11
        //    y se entierran seis bloques bajo el origen.
        int entierro = 6;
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

        BlockPos posicionColocacion = posicionOrigen.offset(-colocacion, -entierro, -colocacion);

        return plantilla.placeInWorld(mundo, posicionColocacion, posicionColocacion, ajustes, randomizador, 2);
    }
}
