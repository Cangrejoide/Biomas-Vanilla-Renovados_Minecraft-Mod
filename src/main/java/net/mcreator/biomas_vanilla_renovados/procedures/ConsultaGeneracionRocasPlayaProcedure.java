package net.mcreator.biomas_vanilla_renovados.procedures;

import net.mcreator.biomas_vanilla_renovados.configuration.ConfigurationBiomasVanillaRenovadosConfiguration;

public class ConsultaGeneracionRocasPlayaProcedure {
	public static boolean execute() {
		boolean retorno = false;
		retorno = ConfigurationBiomasVanillaRenovadosConfiguration.GENERATION_BEACH_ROCKS.get();
		return retorno;
	}
}
