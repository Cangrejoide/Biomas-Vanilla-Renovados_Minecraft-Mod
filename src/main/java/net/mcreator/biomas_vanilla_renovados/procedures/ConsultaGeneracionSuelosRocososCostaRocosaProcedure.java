package net.mcreator.biomas_vanilla_renovados.procedures;

import net.mcreator.biomas_vanilla_renovados.configuration.ConfigurationBiomasVanillaRenovadosConfiguration;

public class ConsultaGeneracionSuelosRocososCostaRocosaProcedure {
	public static boolean execute() {
		boolean retorno = false;
		retorno = ConfigurationBiomasVanillaRenovadosConfiguration.GENERATION_STONY_SOILS.get();
		if (retorno) {
			retorno = ConfigurationBiomasVanillaRenovadosConfiguration.GENERATION_STONY_SHORE_STONY_SOILS.get();
		}
		return retorno;
	}
}
