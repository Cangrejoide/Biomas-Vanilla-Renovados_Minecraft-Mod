package net.cangrejoide.biomas_vanilla_renovados;

import com.mojang.serialization.MapCodec;
import net.cangrejoide.biomas_vanilla_renovados.worldgen.ModFeatures;
import net.cangrejoide.biomas_vanilla_renovados.worldgen.RemoveVanillaFeaturesModifier;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.registries.*;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

import java.util.function.Supplier;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(BiomasVanillaRenovadosMod.MODID)
public class BiomasVanillaRenovadosMod {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "biomas_vanilla_renovados";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    // 1. Declaramos el DeferredRegister para los modificadores
    public static final DeferredRegister<MapCodec<? extends BiomeModifier>> BIOME_MODIFIER_SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, "biomas_vanilla_renovados");

    // 2. Registramos el codec de nuestra clase de Java
    public static final Supplier<MapCodec<RemoveVanillaFeaturesModifier>> REMOVER_ARBOLES_CODEC =
            BIOME_MODIFIER_SERIALIZERS.register("remove_vanilla_features", () -> RemoveVanillaFeaturesModifier.CODEC);

    public BiomasVanillaRenovadosMod(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        ModFeatures.FEATURES.register(modEventBus);

        BIOME_MODIFIER_SERIALIZERS.register(modEventBus);

        // Register the item to a creative tab a
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.SERVER, BiomasVanillaRenovadosConfig.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }
}
