package net.cangrejoide.biomas_vanilla_renovados.event;

import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosConfig;
import net.cangrejoide.biomas_vanilla_renovados.BiomasVanillaRenovadosMod;
import net.cangrejoide.biomas_vanilla_renovados.worldgen.SaplingsOakTrees;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockGrowFeatureEvent;

@EventBusSubscriber(modid = BiomasVanillaRenovadosMod.MODID)
public class SaplingGrowthHandler {
    @SubscribeEvent
    public static void onBlockGrowFeature(BlockGrowFeatureEvent event) {
        if(!BiomasVanillaRenovadosConfig.CONFIG.generationVanillaSaplings.get()){
            LevelAccessor mundo = event.getLevel();
            BlockPos posicionOrigen = event.getPos();

            // 1. Verificar si es el brote de roble y si estamos en el servidor
            if(mundo instanceof ServerLevel serverLevel){
                if (mundo.getBlockState(posicionOrigen).is(Blocks.OAK_SAPLING)) {
                    event.setCanceled(true);
                    SaplingsOakTrees.placeOakTree(serverLevel, posicionOrigen, serverLevel.getRandom());

                } else if (mundo.getBlockState(posicionOrigen).is(Blocks.BIRCH_SAPLING)){
                    event.setCanceled(true);

                } else if (mundo.getBlockState(posicionOrigen).is(Blocks.SPRUCE_SAPLING)){
                    event.setCanceled(true);

                } else if (mundo.getBlockState(posicionOrigen).is(Blocks.JUNGLE_SAPLING)){
                    event.setCanceled(true);

                } else if (mundo.getBlockState(posicionOrigen).is(Blocks.ACACIA_SAPLING)) {
                    event.setCanceled(true);

                } else if (mundo.getBlockState(posicionOrigen).is(Blocks.DARK_OAK_SAPLING)) {
                    event.setCanceled(true);

                } else if (mundo.getBlockState(posicionOrigen).is(Blocks.MANGROVE_PROPAGULE)){
                    event.setCanceled(true);

                } else if (mundo.getBlockState(posicionOrigen).is(Blocks.CHERRY_SAPLING)){
                    event.setCanceled(true);

                }
            }
        }

    }

}
