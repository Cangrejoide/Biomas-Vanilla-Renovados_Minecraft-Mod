/**
 * The code of this mod element is always locked.
 *
 * You can register new events in this class too.
 *
 * If you want to make a plain independent class, create it using
 * Project Browser -> New... and make sure to make the class
 * outside net.mcreator.biomas_vanilla_renovados as this package is managed by MCreator.
 *
 * If you change workspace package, modid or prefix, you will need
 * to manually adapt this file to these changes or remake it.
 *
 * This class will be added in the mod root package.
*/
package net.mcreator.biomas_vanilla_renovados;

import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.level.SaplingGrowTreeEvent;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import net.mcreator.biomas_vanilla_renovados.procedures.CrecerBroteRobleProcedure;
import net.mcreator.biomas_vanilla_renovados.procedures.CrecerBroteAbedulProcedure;
import net.mcreator.biomas_vanilla_renovados.procedures.CrecerBroteAbetoProcedure;
import net.mcreator.biomas_vanilla_renovados.procedures.CrecerBroteJunglaProcedure;
import net.mcreator.biomas_vanilla_renovados.procedures.CrecerBroteRobleOscuroProcedure;
import net.mcreator.biomas_vanilla_renovados.procedures.CrecerBroteAcaciaProcedure;
import net.mcreator.biomas_vanilla_renovados.procedures.CrecerBroteManglarProcedure;
import net.mcreator.biomas_vanilla_renovados.procedures.CrecerBroteCerezoProcedure;

import net.minecraftforge.fml.ModList;


@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CancelarCrecimientoBrotes {
	public CancelarCrecimientoBrotes() {
	}

	@SubscribeEvent
	public static void onSaplingGrowTree(SaplingGrowTreeEvent event) {
		Block block = event.getLevel().getBlockState(event.getPos()).getBlock();

		if (ModList.get().isLoaded("dynamictrees")) {
			return;
		}
		else{
			if (block == Blocks.OAK_SAPLING){
	        	CrecerBroteRobleProcedure.execute(
	        	event.getLevel(), 
	        	event.getPos().getX(), 
	        	event.getPos().getY(), 
	        	event.getPos().getZ()
	        	);
	        }
	        else if (block == Blocks.BIRCH_SAPLING){
	        	CrecerBroteAbedulProcedure.execute(
	        	event.getLevel(), 
	        	event.getPos().getX(), 
	        	event.getPos().getY(), 
	        	event.getPos().getZ()
	        	);
	        }
	        else if (block == Blocks.SPRUCE_SAPLING){
	        	CrecerBroteAbetoProcedure.execute(
	        	event.getLevel(), 
	        	event.getPos().getX(), 
	        	event.getPos().getY(), 
	        	event.getPos().getZ()
	        	);
	        }
	        else if (block == Blocks.JUNGLE_SAPLING){
	        	CrecerBroteJunglaProcedure.execute(
	        	event.getLevel(), 
	        	event.getPos().getX(), 
	        	event.getPos().getY(), 
	        	event.getPos().getZ()
	        	);
	        }
	        else if (block == Blocks.DARK_OAK_SAPLING){
	        	CrecerBroteRobleOscuroProcedure.execute(
	        	event.getLevel(), 
	        	event.getPos().getX(), 
	        	event.getPos().getY(), 
	        	event.getPos().getZ()
	        	);
	        }
	        else if (block == Blocks.ACACIA_SAPLING){
	        	CrecerBroteAcaciaProcedure.execute(
	        	event.getLevel(), 
	        	event.getPos().getX(), 
	        	event.getPos().getY(), 
	        	event.getPos().getZ()
	        	);
	        }
	        else if (block == Blocks.MANGROVE_PROPAGULE){
	        	CrecerBroteManglarProcedure.execute(
	        	event.getLevel(), 
	        	event.getPos().getX(), 
	        	event.getPos().getY(), 
	        	event.getPos().getZ()
	        	);
	        }
	        else if (block == Blocks.CHERRY_SAPLING){
	        	CrecerBroteCerezoProcedure.execute(
	        	event.getLevel(), 
	        	event.getPos().getX(), 
	        	event.getPos().getY(), 
	        	event.getPos().getZ()
	        	);
	        }
	        else{
	        	return;
	        }
		}
			
        

        event.setResult(Event.Result.DENY);

    }
}
