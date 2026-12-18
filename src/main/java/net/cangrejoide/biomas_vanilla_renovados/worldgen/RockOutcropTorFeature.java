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
 * Afloramiento rocoso que, según la probabilidad, también genera una roca tor
 * encima. En MCreator eran dos features separadas; aquí la tor se apoya sobre el
 * afloramiento que acabamos de colocar.
 *
 * Mapa del flujo:
 * 1. Gate de afloramientos.
 * 2. Base en cruz y suelo sólido debajo.
 * 3. Colocar el afloramiento.
 * 4. Si corresponde, revisar espacio y colocar una tor normal o musgosa.
 */
public class RockOutcropTorFeature extends Feature<NoneFeatureConfiguration> {

    private final int probabilidadTor;
    private final boolean torMusgoso;

    public RockOutcropTorFeature(Codec<NoneFeatureConfiguration> codec, int probabilidadTor, boolean torMusgoso) {
        super(codec);
        this.probabilidadTor = probabilidadTor;
        this.torMusgoso = torMusgoso;
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        // 1. Gate de afloramientos.
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationRockOutcrops.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        // 2. Base en cruz: centro y cuatro vecinos.
        BlockPos[] posicionesBase = {
                posicionOrigen.offset(0, -1, 0),
                posicionOrigen.offset(0, -1, -1),
                posicionOrigen.offset(0, -1, 1),
                posicionOrigen.offset(1, -1, 0),
                posicionOrigen.offset(-1, -1, 0)
        };

        for (BlockPos posicionBase : posicionesBase) {
            BlockState estadoBase = mundo.getBlockState(posicionBase);

            boolean esSuelo = estadoBase.is(Blocks.GRASS_BLOCK)
                    || estadoBase.is(Blocks.PODZOL)
                    || estadoBase.is(Blocks.COARSE_DIRT)
                    || estadoBase.is(Blocks.DIRT)
                    || estadoBase.is(Blocks.PACKED_MUD);

            if (!esSuelo) {
                return false;
            }
        }

        // Suelo sólido debajo: 5x5 a y=-4.
        for (int desplazamientoX = -2; desplazamientoX <= 2; desplazamientoX++) {
            for (int desplazamientoZ = -2; desplazamientoZ <= 2; desplazamientoZ++) {
                BlockPos posicionAbajo = posicionOrigen.offset(desplazamientoX, -4, desplazamientoZ);
                BlockState estadoAbajo = mundo.getBlockState(posicionAbajo);

                if (estadoAbajo.isAir() || estadoAbajo.getFluidState().is(FluidTags.WATER)) {
                    return false;
                }
            }
        }

        // 3. Colocar el afloramiento.
        String[] variantes = {
                "afloramiento_rocoso_a1",
                "afloramiento_rocoso_a2",
                "afloramiento_rocoso_a3",
                "afloramiento_rocoso_a4"
        };
        String varianteElegida = variantes[randomizador.nextInt(variantes.length)];
        String[] rotaciones = {
                varianteElegida,
                varianteElegida + "_r1",
                varianteElegida + "_r2",
                varianteElegida + "_r3"
        };
        String nbtElegido = rotaciones[randomizador.nextInt(rotaciones.length)];

        int colocacionAfloramiento = 3;
        int entierro = 6;

        StructureTemplateManager administradorPlantillas = mundo.getLevel().getStructureManager();
        ResourceLocation ubicacionAfloramiento = ResourceLocation.fromNamespaceAndPath(BiomasVanillaRenovadosMod.MODID, nbtElegido);
        Optional<StructureTemplate> afloramientoOpcional = administradorPlantillas.get(ubicacionAfloramiento);

        if (afloramientoOpcional.isEmpty()) {
            return false;
        }

        StructureTemplate afloramiento = afloramientoOpcional.get();

        StructurePlaceSettings ajustes = new StructurePlaceSettings()
                .setRotation(Rotation.NONE)
                .setMirror(Mirror.NONE)
                .setIgnoreEntities(false)
                .setKnownShape(true)
                .setLiquidSettings(LiquidSettings.IGNORE_WATERLOGGING);

        BlockPos posicionAfloramiento = posicionOrigen.offset(-colocacionAfloramiento, -entierro, -colocacionAfloramiento);
        boolean colocoAfloramiento = afloramiento.placeInWorld(
                mundo, posicionAfloramiento, posicionAfloramiento, ajustes, randomizador, 2);

        if (!colocoAfloramiento) {
            return false;
        }

        // 4. Tor opcional.
        boolean correspondeTor = probabilidadTor > 0
                && BiomasVanillaRenovadosConfig.CONFIG.generationTorRocks.get()
                && randomizador.nextInt(100) < probabilidadTor;

        if (!correspondeTor) {
            return true;
        }

        // Espacio libre arriba: 5x5 a y=+2.
        for (int desplazamientoX = -2; desplazamientoX <= 2; desplazamientoX++) {
            for (int desplazamientoZ = -2; desplazamientoZ <= 2; desplazamientoZ++) {
                BlockPos posicionArriba = posicionOrigen.offset(desplazamientoX, 2, desplazamientoZ);

                if (!mundo.getBlockState(posicionArriba).isAir()) {
                    return true;
                }
            }
        }

        boolean torGrande = randomizador.nextBoolean();
        int alturaTope = torGrande ? 6 : 4;
        entierro = torGrande ? 8 : 6;

        if (!mundo.getBlockState(posicionOrigen.offset(0, alturaTope, 0)).isAir()) {
            return true;
        }

        String prefijo = torMusgoso ? "roca_tor_musgosa_" : "roca_tor_";
        String tamano = torGrande ? "b" : "a";
        String varianteTor = prefijo + tamano + (1 + randomizador.nextInt(4));
        String[] rotacionesTor = {
                varianteTor,
                varianteTor + "_r1",
                varianteTor + "_r2",
                varianteTor + "_r3"
        };
        String nbtTor = rotacionesTor[randomizador.nextInt(rotacionesTor.length)];

        int colocacionTor = torGrande ? 4 : 3;
        ResourceLocation ubicacionTor = ResourceLocation.fromNamespaceAndPath(BiomasVanillaRenovadosMod.MODID, nbtTor);
        Optional<StructureTemplate> torOpcional = administradorPlantillas.get(ubicacionTor);

        if (torOpcional.isEmpty()) {
            return true;
        }

        StructureTemplate tor = torOpcional.get();
        BlockPos posicionTor = posicionOrigen.offset(-colocacionTor, -entierro, -colocacionTor);

        tor.placeInWorld(mundo, posicionTor, posicionTor, ajustes, randomizador, 2);

        return true;
    }
}
