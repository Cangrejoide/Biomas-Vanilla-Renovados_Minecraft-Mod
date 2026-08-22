package net.mcreator.biomas_vanilla_renovados.procedures;

import net.mcreator.biomas_vanilla_renovados.configuration.ConfigurationBiomasVanillaRenovadosConfiguration;

public class ConsultaGeneracionRocasCosteraCostaRocosaProcedure {
	public static boolean execute() {
		boolean retorno = false;
		retorno = ConfigurationBiomasVanillaRenovadosConfiguration.GENERATION_BEACH_ROCKS.get();
		if (retorno) {
			retorno = ConfigurationBiomasVanillaRenovadosConfiguration.GENERATION_STONY_SHORE_BEACH_ROCKS.get();
		}
		return retorno;
	}
}
