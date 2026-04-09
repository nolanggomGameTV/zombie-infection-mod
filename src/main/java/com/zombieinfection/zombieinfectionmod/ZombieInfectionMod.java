package com.zombieinfection.zombieinfectionmod;

import com.zombieinfection.zombieinfectionmod.effect.InfectionEffect;
import com.zombieinfection.zombieinfectionmod.entity.CustomInfectionZombie;
import com.zombieinfection.zombieinfectionmod.item.VaccineItem;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ZombieInfectionMod implements ModInitializer {
    public static final String MOD_ID = "zombie_infection_mod";

    public static final StatusEffect INFECTION = new InfectionEffect();
    public static final Item VACCINE = new VaccineItem(new Item.Settings().maxCount(16));

    public static final EntityType<CustomInfectionZombie> CUSTOM_ZOMBIE_TYPE = Registry.register(
            Registries.ENTITY_TYPE,
            Identifier.of(MOD_ID, "custom_infection_zombie"),
            EntityType.Builder.create(CustomInfectionZombie::new, SpawnGroup.MONSTER)
                    .dimensions(0.6f, 1.95f).build()
    );

    @Override
    public void onInitialize() {
        Registry.register(Registries.STATUS_EFFECT, Identifier.of(MOD_ID, "infection"), INFECTION);
        Registry.register(Registries.ITEM, Identifier.of(MOD_ID, "vaccine"), VACCINE);
        
        // 좀비 능력치 등록 (이게 있어야 모델이 정상 작동해)
        FabricDefaultAttributeRegistry.register(CUSTOM_ZOMBIE_TYPE, ZombieEntity.createZombieAttributes());
    }
}