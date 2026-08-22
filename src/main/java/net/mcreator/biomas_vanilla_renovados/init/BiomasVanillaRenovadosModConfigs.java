package net.mcreator.biomas_vanilla_renovados.init;

import net.minecraftforge.fml.event.lifecycle.FMLConstructModEvent;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.mcreator.biomas_vanilla_renovados.configuration.ConfigurationBiomasVanillaRenovadosConfiguration;
import net.mcreator.biomas_vanilla_renovados.BiomasVanillaRenovadosMod;

@Mod.EventBusSubscriber(modid = BiomasVanillaRenovadosMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class BiomasVanillaRenovadosModConfigs {
	@SubscribeEvent
	public static void register(FMLConstructModEvent event) {
		event.enqueueWork(() -> {
			ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, ConfigurationBiomasVanillaRenovadosConfiguration.SPEC, "biomas_vanilla_renovados_configuration.toml");
		});
	}
}
