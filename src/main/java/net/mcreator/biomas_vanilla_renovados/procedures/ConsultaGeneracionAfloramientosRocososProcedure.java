package net.mcreator.biomas_vanilla_renovados.procedures;

import net.mcreator.biomas_vanilla_renovados.configuration.ConfigurationBiomasVanillaRenovadosConfiguration;

public class ConsultaGeneracionAfloramientosRocososProcedure {
	public static boolean execute() {
		boolean retorno = false;
		retorno = ConfigurationBiomasVanillaRenovadosConfiguration.GENERATION_ROCK_OUTCROPS.get();
		return retorno;
	}
}
