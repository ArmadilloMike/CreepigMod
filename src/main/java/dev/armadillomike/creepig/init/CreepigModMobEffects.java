/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package dev.armadillomike.creepig.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.registries.Registries;

import dev.armadillomike.creepig.potion.InfestedMobEffect;
import dev.armadillomike.creepig.CreepigMod;

public class CreepigModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, CreepigMod.MODID);
	public static final DeferredHolder<MobEffect, MobEffect> INFESTED = REGISTRY.register("infested", () -> new InfestedMobEffect());
}