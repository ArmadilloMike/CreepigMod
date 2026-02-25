package dev.armadillomike.creepig.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;

import java.util.Comparator;

public class InfestedOnEffectActiveTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		{
			final Vec3 _center = new Vec3(x, y, z);
			for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(20 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
				if (entityiterator instanceof Monster) {
					if (entityiterator instanceof Mob _entity)
						_entity.setTarget(null);
					if (entityiterator instanceof Mob _entity)
						_entity.getNavigation().stop();
					if (entity instanceof Mob _entity)
						_entity.getNavigation().moveTo((x + Mth.nextInt(RandomSource.create(), -25, 25)), (y + Mth.nextInt(RandomSource.create(), -25, 25)), (z + Mth.nextInt(RandomSource.create(), -25, 25)), 1);
				} else if (entityiterator instanceof Creeper) {
					if (entityiterator instanceof Mob _entity)
						_entity.setTarget(null);
					if (entityiterator instanceof Mob _entity)
						_entity.getNavigation().stop();
					if (entity instanceof Mob _entity)
						_entity.getNavigation().moveTo((x + Mth.nextInt(RandomSource.create(), -25, 25)), (y + Mth.nextInt(RandomSource.create(), -25, 25)), (z + Mth.nextInt(RandomSource.create(), -25, 25)), 1);
				}
			}
		}
	}
}