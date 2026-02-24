package dev.armadillomike.creepig.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;

public class CreepweedItem extends Item {
	public CreepweedItem() {
		super(new Item.Properties().food((new FoodProperties.Builder()).nutrition(6).saturationModifier(1f).build()));
	}
}