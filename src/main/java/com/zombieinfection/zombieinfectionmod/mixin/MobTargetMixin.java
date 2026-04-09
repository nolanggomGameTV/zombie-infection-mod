package com.zombieinfection.zombieinfectionmod.mixin;

import com.zombieinfection.zombieinfectionmod.entity.CustomInfectionZombie;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MobEntity.class)
public abstract class MobTargetMixin {
    @Inject(method = "setTarget", at = @At("HEAD"), cancellable = true)
    private void onSetTarget(LivingEntity target, CallbackInfo ci) {
        if (target instanceof PlayerEntity player && player.getVehicle() instanceof CustomInfectionZombie) {
            ci.cancel(); // 타겟팅 취소
        }
    }
}