package net.cangrejoide.biomas_vanilla_renovados.event;

import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosMod;
import net.cangrejoide.biomas_vanilla_renovados.worldgen.SaplingsAcaciaTrees;
import net.cangrejoide.biomas_vanilla_renovados.worldgen.SaplingsBirchTrees;
import net.cangrejoide.biomas_vanilla_renovados.worldgen.SaplingsCherryTrees;
import net.cangrejoide.biomas_vanilla_renovados.worldgen.SaplingsDarkOakTrees;
import net.cangrejoide.biomas_vanilla_renovados.worldgen.SaplingsJungleTrees;
import net.cangrejoide.biomas_vanilla_renovados.worldgen.SaplingsMangroveTrees;
import net.cangrejoide.biomas_vanilla_renovados.worldgen.SaplingsOakTrees;
import net.cangrejoide.biomas_vanilla_renovados.worldgen.SaplingsSpruceTrees;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockGrowFeatureEvent;

/**
 * Intercepta el crecimiento de brotes cuando generationVanillaSaplings = false
 * y coloca los arboles del mod en su lugar.
 */
@EventBusSubscriber(modid = BiomasVanillaRenovadosMod.MODID)
public class SaplingGrowthHandler {

    @SubscribeEvent
    public static void onBlockGrowFeature(BlockGrowFeatureEvent event) {
        if (BiomasVanillaRenovadosConfig.CONFIG.generationVanillaSaplings.get()) {
            return;
        }

        LevelAccessor mundo = event.getLevel();
        if (!(mundo instanceof ServerLevel nivelServidor)) {
            return;
        }

        BlockPos posicionOrigen = event.getPos();
        BlockState estado = mundo.getBlockState(posicionOrigen);

        if (estado.is(Blocks.OAK_SAPLING)) {
            event.setCanceled(true);
            SaplingsOakTrees.placeOakTree(nivelServidor, posicionOrigen, nivelServidor.getRandom());
        } else if (estado.is(Blocks.BIRCH_SAPLING)) {
            event.setCanceled(true);
            SaplingsBirchTrees.placeBirchTree(nivelServidor, posicionOrigen, nivelServidor.getRandom());
        } else if (estado.is(Blocks.SPRUCE_SAPLING)) {
            event.setCanceled(true);
            SaplingsSpruceTrees.placeSpruceTree(nivelServidor, posicionOrigen, nivelServidor.getRandom());
        } else if (estado.is(Blocks.JUNGLE_SAPLING)) {
            event.setCanceled(true);
            SaplingsJungleTrees.placeJungleTree(nivelServidor, posicionOrigen, nivelServidor.getRandom());
        } else if (estado.is(Blocks.ACACIA_SAPLING)) {
            event.setCanceled(true);
            SaplingsAcaciaTrees.placeAcaciaTree(nivelServidor, posicionOrigen, nivelServidor.getRandom());
        } else if (estado.is(Blocks.DARK_OAK_SAPLING)) {
            event.setCanceled(true);
            SaplingsDarkOakTrees.placeDarkOakTree(nivelServidor, posicionOrigen, nivelServidor.getRandom());
        } else if (estado.is(Blocks.CHERRY_SAPLING)) {
            event.setCanceled(true);
            SaplingsCherryTrees.placeCherryTree(nivelServidor, posicionOrigen, nivelServidor.getRandom());
        } else if (estado.is(Blocks.MANGROVE_PROPAGULE)) {
            event.setCanceled(true);
            SaplingsMangroveTrees.placeMangroveTree(nivelServidor, posicionOrigen, nivelServidor.getRandom());
        }
    }
}
