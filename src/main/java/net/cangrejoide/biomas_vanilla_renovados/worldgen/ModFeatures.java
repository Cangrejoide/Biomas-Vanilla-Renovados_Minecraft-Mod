package net.cangrejoide.biomas_vanilla_renovados.worldgen;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.awt.*;

public class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, "biomas_vanilla_renovados");
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> OAK_TREES_A1 =
            FEATURES.register("oak_trees_a1",
                    () -> new OakTreesA1Feature(NoneFeatureConfiguration.CODEC));


}
