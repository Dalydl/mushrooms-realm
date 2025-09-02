package net.Wekston.musrooms_realm.events;

import net.Wekston.musrooms_realm.MushoomsRealm;
import net.Wekston.musrooms_realm.registry.Entity.client.model.BrownMushroomEntityModel;
import net.Wekston.musrooms_realm.registry.Entity.client.model.RedMushroomEntityModel;
import net.Wekston.musrooms_realm.registry.Entity.client.renderer.BrownMusroomEntityRenderer;
import net.Wekston.musrooms_realm.registry.Entity.client.renderer.RedMusroomEntityRenderer;
import net.Wekston.musrooms_realm.registry.RegisterModEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
@Mod.EventBusSubscriber(modid = MushoomsRealm.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)

public class ClientModEvents {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(RegisterModEntity.RED_MUSHROOM_ENTITY.get(), RedMusroomEntityRenderer::new);
        event.registerEntityRenderer(RegisterModEntity.BROWN_MUSHROOM_ENTITY.get(), BrownMusroomEntityRenderer::new);
    }

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(RedMushroomEntityModel.LAYER_LOCATION, RedMushroomEntityModel::createBodyLayer);
        event.registerLayerDefinition(BrownMushroomEntityModel.LAYER_LOCATION, BrownMushroomEntityModel::createBodyLayer);

    }
}
