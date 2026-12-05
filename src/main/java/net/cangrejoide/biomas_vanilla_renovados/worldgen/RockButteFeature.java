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
 * Butte (meseta rocosa) enterrado en una ladera. Tiene dos variantes visuales:
 * la enraizada, con pasto arriba, y la montanosa, sin pasto.
 *
 * Mapa del flujo:
 * 1. Gate de configuracion.
 * 2. Base apta en el centro.
 * 3. Al menos un lado con el terreno en caida.
 * 4. Suelo solido debajo de la base.
 * 5. Elegir variante (a1..a4) y rotacion.
 * 6. Colocar la plantilla centrada y enterrada catorce bloques.
 */
public class RockButteFeature extends Feature<NoneFeatureConfiguration> {

    private final boolean enraizada;

    public RockButteFeature(Codec<NoneFeatureConfiguration> codec, boolean enraizada) {
        super(codec);
        this.enraizada = enraizada;
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        // 1. Gate de configuracion.
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationButteRocks.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        // 2. Base apta en el centro: el bloque debajo del origen.
        BlockPos posicionBase = posicionOrigen.offset(0, -1, 0);
        BlockState estadoBase = mundo.getBlockState(posicionBase);

        boolean esSuelo = estadoBase.is(Blocks.GRASS_BLOCK)
                || estadoBase.is(Blocks.COARSE_DIRT)
                || estadoBase.is(Blocks.PODZOL)
                || estadoBase.is(Blocks.PACKED_MUD)
                || estadoBase.is(Blocks.STONE)
                || estadoBase.is(Blocks.GRANITE)
                || estadoBase.is(Blocks.DIORITE)
                || estadoBase.is(Blocks.ANDESITE)
                || estadoBase.is(Blocks.SNOW_BLOCK);

        if (!esSuelo) {
            return false;
        }

        // 3. Pendiente: una linea de tres bloques por lado, una al nivel de la
        //    base y otra cuatro bloques mas abajo. Basta con que un lado este
        //    libre para que el butte quede apoyado en una caida y no en llano.
        boolean hayCaidaAlNorte = true;
        for (int desplazamientoX = -1; desplazamientoX <= 1; desplazamientoX++) {
            BlockPos posicionNivelBase = posicionOrigen.offset(desplazamientoX, -1, -5);
            BlockPos posicionNivelBajo = posicionOrigen.offset(desplazamientoX, -5, -5);

            if (!mundo.getBlockState(posicionNivelBase).isAir()
                    || !mundo.getBlockState(posicionNivelBajo).isAir()) {
                hayCaidaAlNorte = false;
            }
        }

        boolean hayCaidaAlSur = true;
        for (int desplazamientoX = -1; desplazamientoX <= 1; desplazamientoX++) {
            BlockPos posicionNivelBase = posicionOrigen.offset(desplazamientoX, -1, 5);
            BlockPos posicionNivelBajo = posicionOrigen.offset(desplazamientoX, -5, 5);

            if (!mundo.getBlockState(posicionNivelBase).isAir()
                    || !mundo.getBlockState(posicionNivelBajo).isAir()) {
                hayCaidaAlSur = false;
            }
        }

        boolean hayCaidaAlOeste = true;
        for (int desplazamientoZ = -1; desplazamientoZ <= 1; desplazamientoZ++) {
            BlockPos posicionNivelBase = posicionOrigen.offset(-5, -1, desplazamientoZ);
            BlockPos posicionNivelBajo = posicionOrigen.offset(-5, -5, desplazamientoZ);

            if (!mundo.getBlockState(posicionNivelBase).isAir()
                    || !mundo.getBlockState(posicionNivelBajo).isAir()) {
                hayCaidaAlOeste = false;
            }
        }

        boolean hayCaidaAlEste = true;
        for (int desplazamientoZ = -1; desplazamientoZ <= 1; desplazamientoZ++) {
            BlockPos posicionNivelBase = posicionOrigen.offset(5, -1, desplazamientoZ);
            BlockPos posicionNivelBajo = posicionOrigen.offset(5, -5, desplazamientoZ);

            if (!mundo.getBlockState(posicionNivelBase).isAir()
                    || !mundo.getBlockState(posicionNivelBajo).isAir()) {
                hayCaidaAlEste = false;
            }
        }

        if (!hayCaidaAlNorte && !hayCaidaAlSur && !hayCaidaAlOeste && !hayCaidaAlEste) {
            return false;
        }

        // 4. Suelo solido: la base no puede quedar colgada sobre aire o agua.
        for (int desplazamientoX = -3; desplazamientoX <= 3; desplazamientoX++) {
            for (int desplazamientoZ = -3; desplazamientoZ <= 3; desplazamientoZ++) {
                BlockPos posicionAbajo = posicionOrigen.offset(desplazamientoX, -11, desplazamientoZ);
                BlockState estadoAbajo = mundo.getBlockState(posicionAbajo);

                if (estadoAbajo.isAir() || estadoAbajo.getFluidState().is(FluidTags.WATER)) {
                    return false;
                }
            }
        }

        // 5. Variante y rotacion.
        String prefijo = "roca_butte_a";
        if (this.enraizada) {
            prefijo = "roca_butte_enraizada_a";
        }

        String[] variantes = {
                prefijo + "1",
                prefijo + "2",
                prefijo + "3",
                prefijo + "4"
        };
        String varianteElegida = variantes[randomizador.nextInt(variantes.length)];
        String[] rotaciones = {
                varianteElegida,
                varianteElegida + "_r1",
                varianteElegida + "_r2",
                varianteElegida + "_r3"
        };
        String nbtElegido = rotaciones[randomizador.nextInt(rotaciones.length)];

        // 6. Colocar la plantilla centrada. Los NBT miden 9x15x9 y se entierran
        //    catorce bloques bajo el origen: solo asoma la parte alta y el
        //    flanco que da a la caida.
        int colocacion = 4;
        int entierro = 14;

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
