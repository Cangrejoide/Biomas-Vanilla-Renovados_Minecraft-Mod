
package net.mcreator.biomas_vanilla_renovados.world.features;

import net.minecraft.world.level.levelgen.feature.configurations.RandomFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.RandomSelectorFeature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.WorldGenLevel;

import net.mcreator.biomas_vanilla_renovados.procedures.ConsultaGeneracionRocasCosteraCostaRocosaProcedure;

public class RocaCosteraCostaRocosaC2Feature extends RandomSelectorFeature {
	public RocaCosteraCostaRocosaC2Feature() {
		super(RandomFeatureConfiguration.CODEC);
	}

	public boolean place(FeaturePlaceContext<RandomFeatureConfiguration> context) {
		WorldGenLevel world = context.level();
		int x = context.origin().getX();
		int y = context.origin().getY();
		int z = context.origin().getZ();
		if (!ConsultaGeneracionRocasCosteraCostaRocosaProcedure.execute())
			return false;
		return super.place(context);
	}
}
