package net.cangrejoide.biomas_vanilla_renovados;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod.EventBusSubscriber(modid = BiomasVanillaRenovadosMod.MODID, value = Dist.CLIENT)
public class BiomasVanillaRenovadosClient {
}
