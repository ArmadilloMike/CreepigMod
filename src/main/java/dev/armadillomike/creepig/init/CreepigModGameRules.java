/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package dev.armadillomike.creepig.init;

import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.GameRules;

@EventBusSubscriber
public class CreepigModGameRules {
	public static GameRules.Key<GameRules.IntegerValue> CREEPWEEDDROPS;

	@SubscribeEvent
	public static void registerGameRules(FMLCommonSetupEvent event) {
		CREEPWEEDDROPS = GameRules.register("creepweeddrops", GameRules.Category.DROPS, GameRules.IntegerValue.create(4));
	}
}