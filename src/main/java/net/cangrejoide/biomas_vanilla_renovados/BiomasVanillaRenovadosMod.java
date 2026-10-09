package net.cangrejoide.biomas_vanilla_renovados;

import com.mojang.serialization.MapCodec;
import net.cangrejoide.biomas_vanilla_renovados.worldgen.BiomeColorModifier;
import net.cangrejoide.biomas_vanilla_renovados.worldgen.ModFeatures;
import net.cangrejoide.biomas_vanilla_renovados.worldgen.RemoveVanillaFeaturesModifier;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;

import java.util.function.Supplier;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(BiomasVanillaRenovadosMod.MODID)
public class BiomasVanillaRenovadosMod {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "biomas_vanilla_renovados";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    // 1. Declaramos el DeferredRegister para los modificadores
    public static final DeferredRegister<MapCodec<? extends BiomeModifier>> BIOME_MODIFIER_SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, MODID);

    // 2. Registramos el codec de nuestras clases de Java
    public static final Supplier<MapCodec<RemoveVanillaFeaturesModifier>> REMOVER_ARBOLES_CODEC =
            BIOME_MODIFIER_SERIALIZERS.register("remove_vanilla_features", () -> RemoveVanillaFeaturesModifier.CODEC);

    public static final Supplier<MapCodec<BiomeColorModifier>> BIOME_COLOR_CODEC =
            BIOME_MODIFIER_SERIALIZERS.register("biome_color", () -> BiomeColorModifier.CODEC);

    public BiomasVanillaRenovadosMod(IEventBus modEventBus, ModContainer modContainer) {
        ModFeatures.FEATURES.register(modEventBus);

        BIOME_MODIFIER_SERIALIZERS.register(modEventBus);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.SERVER, BiomasVanillaRenovadosConfig.SPEC);
    }
}
