package net.Wekston.musrooms_realm.events;

import net.Wekston.musrooms_realm.MushoomsRealm;
import net.Wekston.musrooms_realm.registry.Entity.entity.BrownMushroomEntity;
import net.Wekston.musrooms_realm.registry.Entity.entity.RedMushroomEntity;
import net.Wekston.musrooms_realm.registry.RegisterModEntity;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MushoomsRealm.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)


public class CommonModEvents {
    @SubscribeEvent
    public static void entityAttributes(EntityAttributeCreationEvent event) {
        event.put(RegisterModEntity.RED_MUSHROOM_ENTITY.get(), RedMushroomEntity.createAttributes().build());
        event.put(RegisterModEntity.BROWN_MUSHROOM_ENTITY.get(), BrownMushroomEntity.createAttributes().build());

    }



}
