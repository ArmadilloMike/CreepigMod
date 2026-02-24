/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package dev.armadillomike.creepig.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;

import dev.armadillomike.creepig.item.CreepweedItem;
import dev.armadillomike.creepig.CreepigMod;

public class CreepigModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(CreepigMod.MODID);
	public static final DeferredItem<Item> CREEPWEED;
	static {
		CREEPWEED = REGISTRY.register("creepweed", CreepweedItem::new);
	}
	// Start of user code block custom items
	// End of user code block custom items
}