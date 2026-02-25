/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package dev.armadillomike.creepig.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;

import net.minecraft.world.item.Item;

import dev.armadillomike.creepig.item.CreepweedItem;
import dev.armadillomike.creepig.CreepigMod;

public class CreepigModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(CreepigMod.MODID);
	public static final DeferredItem<Item> CREEPWEED;
	public static final DeferredItem<Item> CREEPIG_SPAWN_EGG;
	static {
		CREEPWEED = REGISTRY.register("creepweed", CreepweedItem::new);
		CREEPIG_SPAWN_EGG = REGISTRY.register("creepig_spawn_egg", () -> new DeferredSpawnEggItem(CreepigModEntities.CREEPIG, -8657816, -11499194, new Item.Properties()));
	}
	// Start of user code block custom items
	// End of user code block custom items
}