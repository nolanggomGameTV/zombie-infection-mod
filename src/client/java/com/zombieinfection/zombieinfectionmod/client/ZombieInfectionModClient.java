package com.zombieinfection.zombieinfectionmod.client;

import com.zombieinfection.zombieinfectionmod.ZombieInfectionMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.ZombieEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;

public class ZombieInfectionClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // 커스텀 좀비 엔티티에 기본 좀비의 외형(모델+텍스처)을 입힘
        EntityRendererRegistry.register(ZombieInfectionMod.CUSTOM_ZOMBIE_TYPE, (context) -> 
            new ZombieEntityRenderer(
                context, 
                EntityModelLayers.ZOMBIE, 
                EntityModelLayers.ZOMBIE_INNER_ARMOR, 
                EntityModelLayers.ZOMBIE_OUTER_ARMOR
            )
        );
    }
}