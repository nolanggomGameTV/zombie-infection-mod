package com.zombieinfection.zombieinfectionmod.mixin;

import com.zombieinfection.zombieinfectionmod.ZombieInfectionMod;
import com.zombieinfection.zombieinfectionmod.effect.InfectionEffect;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class PlayerDeathMixin {
    @Inject(method = "onDeath", at = @At("HEAD"))
    private void onInfectedDeath(DamageSource source, CallbackInfo ci) {
        PlayerEntity player = (PlayerEntity)(Object)this;
        if (player.hasStatusEffect(Registries.STATUS_EFFECT.getEntry(ZombieInfectionMod.INFECTION).get())) {
            InfectionEffect.spawnInfectionZombie(player);
        }
    }
}