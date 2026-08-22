
package net.mcreator.biomas_vanilla_renovados.world.features;

import net.minecraft.world.level.levelgen.feature.configurations.SimpleRandomFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.SimpleRandomSelectorFeature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.WorldGenLevel;

import net.mcreator.biomas_vanilla_renovados.procedures.ConsultaGeneracionRocasFarallonProcedure;

public class RocaFarallonOceanoCalidoA1Feature extends SimpleRandomSelectorFeature {
	public RocaFarallonOceanoCalidoA1Feature() {
		super(SimpleRandomFeatureConfiguration.CODEC);
	}

	public boolean place(FeaturePlaceContext<SimpleRandomFeatureConfiguration> context) {
		WorldGenLevel world = context.level();
		int x = context.origin().getX();
		int y = context.origin().getY();
		int z = context.origin().getZ();
		if (!ConsultaGeneracionRocasFarallonProcedure.execute())
			return false;
		return super.place(context);
	}
}
