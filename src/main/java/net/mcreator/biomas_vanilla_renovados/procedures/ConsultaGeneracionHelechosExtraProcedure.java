package net.mcreator.biomas_vanilla_renovados.procedures;

import net.mcreator.biomas_vanilla_renovados.configuration.ConfigurationBiomasVanillaRenovadosConfiguration;

public class ConsultaGeneracionHelechosExtraProcedure {
	public static boolean execute() {
		boolean retorno = false;
		retorno = ConfigurationBiomasVanillaRenovadosConfiguration.GENERATION_EXTRA_FERN.get();
		return retorno;
	}
}
