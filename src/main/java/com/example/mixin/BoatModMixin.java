package com.example.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.item.Item;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Supplier;

@Mixin(AbstractBoatEntity.class)
public abstract class BoatModMixin extends Entity {

	@Shadow
	private boolean pressingRight;

	@Shadow
	private boolean pressingLeft;

	@Shadow
	private boolean pressingForward;

	private static final Logger log = LoggerFactory.getLogger(BoatModMixin.class);

	public BoatModMixin(EntityType<?> type, World world) {
		super(type, world);
	}

	@Inject(
			method = {"updatePaddles"},
			at = {@At("TAIL")}
	)
	private void updatePaddles(CallbackInfo info) {

		if (this.pressingRight && this.pressingLeft && this.pressingForward) {

			float f = 0.4F;

			this.setVelocity(this.getVelocity().add((double)(MathHelper.sin(-this.getYaw() * ((float)Math.PI / 180F)) * f), (double)0.0F, (double)(MathHelper.cos(this.getYaw() * ((float)Math.PI / 180F)) * f)));

		}

	}
}