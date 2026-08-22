
package net.mcreator.biomas_vanilla_renovados.world.features;

import net.minecraft.world.level.levelgen.feature.configurations.RandomFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.RandomSelectorFeature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.WorldGenLevel;

import net.mcreator.biomas_vanilla_renovados.procedures.ConsultaGeneracionSuelosErosionHidricaProcedure;

public class SueloErosionHidricaTempladoA1Feature extends RandomSelectorFeature {
	public SueloErosionHidricaTempladoA1Feature() {
		super(RandomFeatureConfiguration.CODEC);
	}

	public boolean place(FeaturePlaceContext<RandomFeatureConfiguration> context) {
		WorldGenLevel world = context.level();
		int x = context.origin().getX();
		int y = context.origin().getY();
		int z = context.origin().getZ();
		if (!ConsultaGeneracionSuelosErosionHidricaProcedure.execute())
			return false;
		return super.place(context);
	}
}
