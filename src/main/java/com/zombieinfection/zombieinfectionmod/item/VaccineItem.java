package com.zombieinfection.zombieinfectionmod.item;

import com.zombieinfection.zombieinfectionmod.ZombieInfectionMod;
import com.zombieinfection.zombieinfectionmod.entity.CustomInfectionZombie;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class VaccineItem extends Item {
    public VaccineItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        var entry = Registries.STATUS_EFFECT.getEntry(ZombieInfectionMod.INFECTION).get();

        if (user.hasStatusEffect(entry)) {
            if (!world.isClient) {
                user.removeStatusEffect(entry);
                user.removeStatusEffect(StatusEffects.NIGHT_VISION);
                if (user.getVehicle() instanceof CustomInfectionZombie zombie) {
                    user.stopRiding();
                    zombie.discard();
                }
                if (!user.isCreative()) stack.decrement(1);
            }
            user.playSound(SoundEvents.ENTITY_PLAYER_LEVELUP, 1.0f, 2.0f);
            return TypedActionResult.success(stack);
        }
        return TypedActionResult.pass(stack);
    }
}