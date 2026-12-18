package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import com.mojang.serialization.Codec;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosMod;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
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
 * Roca de río. Tiene dos categorías: la chica (3x3) y la grande (5x5).
 *
 * Se genera siempre en ríos fríos. En ríos templados solo aparece si hay un bioma
 * frío cerca, y la categoría chica también acepta un abedular cerca.
 *
 * Mapa del flujo:
 * 1. Gate de configuración.
 * 2. Lecho del río debajo del origen.
 * 3. Bioma frío (o abedular) en el origen o alrededor.
 * 4. Elegir variante (a1..a6 / b1..b6) y rotación.
 * 5. Colocar la plantilla centrada y enterrada.
 */
public class RiverRockFeature extends Feature<NoneFeatureConfiguration> {

    private static final TagKey<Biome> BIOMAS_FRIOS =
            TagKey.create(Registries.BIOME,
                    ResourceLocation.fromNamespaceAndPath(BiomasVanillaRenovadosMod.MODID, "cold_biomes"));
    private static final TagKey<Biome> BOSQUES_DE_ABEDUL =
            TagKey.create(Registries.BIOME,
                    ResourceLocation.fromNamespaceAndPath(BiomasVanillaRenovadosMod.MODID, "birch_biomes"));

    private final boolean rocaGrande;
    private final boolean aceptaAbedules;

    public RiverRockFeature(Codec<NoneFeatureConfiguration> codec, boolean rocaGrande, boolean aceptaAbedules) {
        super(codec);
        this.rocaGrande = rocaGrande;
        this.aceptaAbedules = aceptaAbedules;
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        // 1. Gate de configuración.
        if (!BiomasVanillaRenovadosConfig.CONFIG.generationRiverRocks.get()) {
            return false;
        }

        WorldGenLevel mundo = context.level();
        BlockPos posicionOrigen = context.origin();
        RandomSource randomizador = context.random();

        // 2. Lecho del río debajo del origen.
        BlockPos posicionBase = posicionOrigen.offset(0, -1, 0);
        BlockState estadoBase = mundo.getBlockState(posicionBase);

        boolean esLecho = estadoBase.is(Blocks.GRASS_BLOCK)
                || estadoBase.is(Blocks.DIRT)
                || estadoBase.is(Blocks.SAND)
                || estadoBase.is(Blocks.GRAVEL)
                || estadoBase.is(Blocks.CLAY)
                || estadoBase.is(Blocks.STONE)
                || estadoBase.is(Blocks.GRANITE)
                || estadoBase.is(Blocks.DIORITE)
                || estadoBase.is(Blocks.ANDESITE);

        if (!esLecho) {
            return false;
        }

        // 3. frozen_river entra por el tag de fríos. En un río templado se busca un
        //    bioma frío (o un abedular, si la categoría lo acepta) en un cuadrado de
        //    32x32 alrededor del origen.
        Holder<Biome> biomaOrigen = mundo.getUncachedNoiseBiome(
                QuartPos.fromBlock(posicionOrigen.getX()),
                QuartPos.fromBlock(posicionOrigen.getY()),
                QuartPos.fromBlock(posicionOrigen.getZ()));
        boolean hayBiomaApto = biomaOrigen.is(BIOMAS_FRIOS);

        for (int desplazamientoX = -16; desplazamientoX <= 16 && !hayBiomaApto; desplazamientoX += 8) {
            for (int desplazamientoZ = -16; desplazamientoZ <= 16 && !hayBiomaApto; desplazamientoZ += 8) {
                if (desplazamientoX == 0 && desplazamientoZ == 0) {
                    continue;
                }

                BlockPos posicionVecina = posicionOrigen.offset(desplazamientoX, 0, desplazamientoZ);
                Holder<Biome> biomaVecino = mundo.getUncachedNoiseBiome(
                        QuartPos.fromBlock(posicionVecina.getX()),
                        QuartPos.fromBlock(posicionVecina.getY()),
                        QuartPos.fromBlock(posicionVecina.getZ()));

                if (biomaVecino.is(BIOMAS_FRIOS)
                        || (this.aceptaAbedules && biomaVecino.is(BOSQUES_DE_ABEDUL))) {
                    hayBiomaApto = true;
                }
            }
        }

        if (!hayBiomaApto) {
            return false;
        }

        // 4. Variante y rotación.
        String prefijo = "roca_rio_a";
        if (this.rocaGrande) {
            prefijo = "roca_rio_b";
        }

        String[] variantes = {
                prefijo + "1",
                prefijo + "2",
                prefijo + "3",
                prefijo + "4",
                prefijo + "5",
                prefijo + "6"
        };
        String varianteElegida = variantes[randomizador.nextInt(variantes.length)];
        String[] rotaciones = {
                varianteElegida,
                varianteElegida + "_r1",
                varianteElegida + "_r2",
                varianteElegida + "_r3"
        };
        String nbtElegido = rotaciones[randomizador.nextInt(rotaciones.length)];

        // 5. Colocar la plantilla centrada. La categoría chica mide 3x3 y la grande
        //    5x5. El entierro sortea entre los dos valores que usaba MCreator:
        //    la chica entre 0 y 1, la grande entre 1 y 2.
        int colocacion = 1;
        int entierroMinimo = 0;
        if (this.rocaGrande) {
            colocacion = 2;
            entierroMinimo = 1;
        }
        int entierro = entierroMinimo + randomizador.nextInt(2);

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
