package net.Wekston.musrooms_realm.registry.Entity.client.renderer;

import net.Wekston.musrooms_realm.MushoomsRealm;
import net.Wekston.musrooms_realm.registry.Entity.client.model.BrownMushroomEntityModel;
import net.Wekston.musrooms_realm.registry.Entity.entity.BrownMushroomEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class BrownMusroomEntityRenderer extends MobRenderer<BrownMushroomEntity, BrownMushroomEntityModel<BrownMushroomEntity>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(MushoomsRealm.MODID, "textures/entity/brown_mushroom_entity.png");

    public BrownMusroomEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new BrownMushroomEntityModel<>(context.bakeLayer(BrownMushroomEntityModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(BrownMushroomEntity p_114482_) {
        return TEXTURE;
    }


}
