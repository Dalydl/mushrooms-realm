package net.Wekston.musrooms_realm.registry.Entity.client.renderer;

import net.Wekston.musrooms_realm.MushoomsRealm;
import net.Wekston.musrooms_realm.registry.Entity.client.model.RedMushroomEntityModel;
import net.Wekston.musrooms_realm.registry.Entity.entity.RedMushroomEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class RedMusroomEntityRenderer extends MobRenderer<RedMushroomEntity, RedMushroomEntityModel<RedMushroomEntity>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(MushoomsRealm.MODID, "textures/entity/red_mushroom_entity.png");

    public RedMusroomEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new RedMushroomEntityModel<>(context.bakeLayer(RedMushroomEntityModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(RedMushroomEntity p_114482_) {
        return TEXTURE;
    }


}
