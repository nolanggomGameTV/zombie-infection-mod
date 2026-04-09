package com.zombieinfection.zombieinfectionmod.mixin;

import com.zombieinfection.zombieinfectionmod.ZombieInfectionMod;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.Registries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ZombieEntity.class)
public class ZombieAttackMixin {
    @Inject(method = "tryAttack", at = @At("TAIL"))
    private void onAttack(Entity target, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValue() && target instanceof PlayerEntity player) {
            player.addStatusEffect(new StatusEffectInstance(
                Registries.STATUS_EFFECT.getEntry(ZombieInfectionMod.INFECTION).get(), 600, 0));
        }
    }
}