package net.mcreator.biomas_vanilla_renovados.procedures;

import net.mcreator.biomas_vanilla_renovados.configuration.ConfigurationBiomasVanillaRenovadosConfiguration;

public class ConsultaGeneracionCharcosCostaRocosaProcedure {
	public static boolean execute() {
		boolean retorno = false;
		retorno = ConfigurationBiomasVanillaRenovadosConfiguration.GENERATION_PUDDLES.get();
		if (retorno) {
			retorno = ConfigurationBiomasVanillaRenovadosConfiguration.GENERATION_STONY_SHORE_PUDDLES.get();
		}
		return retorno;
	}
}
