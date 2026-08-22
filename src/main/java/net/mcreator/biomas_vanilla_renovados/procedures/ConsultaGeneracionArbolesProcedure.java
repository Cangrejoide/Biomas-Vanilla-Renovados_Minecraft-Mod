package net.mcreator.biomas_vanilla_renovados.procedures;

import net.minecraftforge.fml.ModList;

import net.mcreator.biomas_vanilla_renovados.configuration.ConfigurationBiomasVanillaRenovadosConfiguration;

public class ConsultaGeneracionArbolesProcedure {
	public static boolean execute() {
		boolean retorno = false;
		retorno = ConfigurationBiomasVanillaRenovadosConfiguration.GENERATION_TREES.get();
		if (ModList.get().isLoaded("dynamictrees")) {
			retorno = false;
		}
		return retorno;
	}
}
