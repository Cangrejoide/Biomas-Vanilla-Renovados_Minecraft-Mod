package net.cangrejoide.biomas_vanilla_renovados;

import com.mojang.serialization.Codec;
import com.mojang.logging.LogUtils;
import net.cangrejoide.biomas_vanilla_renovados.worldgen.BiomeColorModifier;
import net.cangrejoide.biomas_vanilla_renovados.worldgen.ModFeatures;
import net.cangrejoide.biomas_vanilla_renovados.worldgen.RemoveVanillaFeaturesModifier;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(BiomasVanillaRenovadosMod.MODID)
public class BiomasVanillaRenovadosMod {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "biomas_vanilla_renovados";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    // 1. Declaramos el DeferredRegister para los modificadores
    public static final DeferredRegister<Codec<? extends BiomeModifier>> BIOME_MODIFIER_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, MODID);

    // 2. Registramos el codec de nuestras clases de Java
    public static final RegistryObject<Codec<RemoveVanillaFeaturesModifier>> REMOVER_ARBOLES_CODEC =
            BIOME_MODIFIER_SERIALIZERS.register("remove_vanilla_features", () -> RemoveVanillaFeaturesModifier.CODEC);

    public static final RegistryObject<Codec<BiomeColorModifier>> BIOME_COLOR_CODEC =
            BIOME_MODIFIER_SERIALIZERS.register("biome_color", () -> BiomeColorModifier.CODEC);

    public BiomasVanillaRenovadosMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModFeatures.FEATURES.register(modEventBus);

        BIOME_MODIFIER_SERIALIZERS.register(modEventBus);

        // Register our mod's ForgeConfigSpec so that FML can create and load the config file for us
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, BiomasVanillaRenovadosConfig.SPEC);
    }
    // Ignora este mensaje
}
