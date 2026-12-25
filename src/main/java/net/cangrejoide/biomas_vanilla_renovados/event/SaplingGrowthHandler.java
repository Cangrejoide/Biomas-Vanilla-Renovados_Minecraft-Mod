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
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.level.SaplingGrowTreeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Intercepta el crecimiento de brotes cuando generationVanillaSaplings = false
 * y coloca los árboles del mod en su lugar.
 */
@Mod.EventBusSubscriber(modid = BiomasVanillaRenovadosMod.MODID)
public class SaplingGrowthHandler {

    @SubscribeEvent
    public static void onBlockGrowFeature(SaplingGrowTreeEvent event) {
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
            event.setResult(Event.Result.DENY);
            SaplingsOakTrees.placeOakTree(nivelServidor, posicionOrigen, nivelServidor.getRandom());
        } else if (estado.is(Blocks.BIRCH_SAPLING)) {
            event.setResult(Event.Result.DENY);
            SaplingsBirchTrees.placeBirchTree(nivelServidor, posicionOrigen, nivelServidor.getRandom());
        } else if (estado.is(Blocks.SPRUCE_SAPLING)) {
            event.setResult(Event.Result.DENY);
            SaplingsSpruceTrees.placeSpruceTree(nivelServidor, posicionOrigen, nivelServidor.getRandom());
        } else if (estado.is(Blocks.JUNGLE_SAPLING)) {
            event.setResult(Event.Result.DENY);
            SaplingsJungleTrees.placeJungleTree(nivelServidor, posicionOrigen, nivelServidor.getRandom());
        } else if (estado.is(Blocks.ACACIA_SAPLING)) {
            event.setResult(Event.Result.DENY);
            SaplingsAcaciaTrees.placeAcaciaTree(nivelServidor, posicionOrigen, nivelServidor.getRandom());
        } else if (estado.is(Blocks.DARK_OAK_SAPLING)) {
            event.setResult(Event.Result.DENY);
            SaplingsDarkOakTrees.placeDarkOakTree(nivelServidor, posicionOrigen, nivelServidor.getRandom());
        } else if (estado.is(Blocks.CHERRY_SAPLING)) {
            event.setResult(Event.Result.DENY);
            SaplingsCherryTrees.placeCherryTree(nivelServidor, posicionOrigen, nivelServidor.getRandom());
        } else if (estado.is(Blocks.MANGROVE_PROPAGULE)) {
            event.setResult(Event.Result.DENY);
            SaplingsMangroveTrees.placeMangroveTree(nivelServidor, posicionOrigen, nivelServidor.getRandom());
        }
    }
}
