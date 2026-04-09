package com.zombieinfection.zombieinfectionmod.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;

public class CustomInfectionZombie extends ZombieEntity {
    public CustomInfectionZombie(EntityType<? extends ZombieEntity> type, World world) {
        super(type, world);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.getFirstPassenger() instanceof PlayerEntity player) {
            // 체력 동기화
            if (this.getHealth() != player.getHealth()) {
                player.setHealth(this.getHealth());
            }
            // 좀비 사망 시 플레이어 사망
            if (!this.isAlive() && !player.isCreative()) {
                player.kill();
            }
        }
    }

    @Override
    protected boolean canAddPassenger(net.minecraft.entity.Entity passenger) {
        return this.getPassengerList().isEmpty();
    }
}