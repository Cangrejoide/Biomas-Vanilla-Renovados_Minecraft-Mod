package net.mcreator.biomas_vanilla_renovados.procedures;

import net.mcreator.biomas_vanilla_renovados.configuration.ConfigurationBiomasVanillaRenovadosConfiguration;

public class ConsultaGeneracionSuelosTerrososCostaRocosaProcedure {
	public static boolean execute() {
		boolean retorno = false;
		retorno = ConfigurationBiomasVanillaRenovadosConfiguration.GENERATION_DIRT_SOILS.get();
		if (retorno) {
			retorno = ConfigurationBiomasVanillaRenovadosConfiguration.GENERATION_STONY_SHORE_DIRT_SOILS.get();
		}
		return retorno;
	}
}
