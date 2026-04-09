package com.zombieinfection.zombieinfectionmod.effect;

import com.zombieinfection.zombieinfectionmod.ZombieInfectionMod;
import com.zombieinfection.zombieinfectionmod.entity.CustomInfectionZombie;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.Registries;
import net.minecraft.world.World;

public class InfectionEffect extends StatusEffect {
    public InfectionEffect() {
        super(StatusEffectCategory.HARMFUL, 0x4B5320);
    }

    @Override
    public boolean applyUpdateEffect(LivingEntity entity, int amplifier) {
        if (entity instanceof PlayerEntity player && !player.getWorld().isClient) {
            // 나이트 비전 유지
            if (player.getVehicle() instanceof CustomInfectionZombie) {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 40, 0, false, false));
            }

            var entry = Registries.STATUS_EFFECT.getEntry(ZombieInfectionMod.INFECTION).get();
            var effect = player.getStatusEffect(entry);
            
            if (effect != null && effect.getDuration() <= 1) {
                spawnInfectionZombie(player);
            }
        }
        return true;
    }

    public static void spawnInfectionZombie(PlayerEntity player) {
        World world = player.getWorld();
        CustomInfectionZombie zombie = new CustomInfectionZombie(ZombieInfectionMod.CUSTOM_ZOMBIE_TYPE, world);
        zombie.refreshPositionAndAngles(player.getX(), player.getY(), player.getZ(), player.getYaw(), player.getPitch());
        world.spawnEntity(zombie);
        player.startRiding(zombie, true);
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) { return true; }
}