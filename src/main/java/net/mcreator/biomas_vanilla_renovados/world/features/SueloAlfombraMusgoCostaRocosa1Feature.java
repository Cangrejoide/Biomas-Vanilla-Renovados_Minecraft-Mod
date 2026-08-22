
package net.mcreator.biomas_vanilla_renovados.world.features;

import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.RandomPatchFeature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.WorldGenLevel;

import net.mcreator.biomas_vanilla_renovados.procedures.ConsultaGeneracionSuelosTerrososCostaRocosaProcedure;

public class SueloAlfombraMusgoCostaRocosa1Feature extends RandomPatchFeature {
	public SueloAlfombraMusgoCostaRocosa1Feature() {
		super(RandomPatchConfiguration.CODEC);
	}

	public boolean place(FeaturePlaceContext<RandomPatchConfiguration> context) {
		WorldGenLevel world = context.level();
		int x = context.origin().getX();
		int y = context.origin().getY();
		int z = context.origin().getZ();
		if (!ConsultaGeneracionSuelosTerrososCostaRocosaProcedure.execute())
			return false;
		return super.place(context);
	}
}
