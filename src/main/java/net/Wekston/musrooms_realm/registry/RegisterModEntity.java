package net.Wekston.musrooms_realm.registry;

import net.Wekston.musrooms_realm.MushoomsRealm;
import net.Wekston.musrooms_realm.registry.Entity.entity.BrownMushroomEntity;
import net.Wekston.musrooms_realm.registry.Entity.entity.RedMushroomEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class RegisterModEntity {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MushoomsRealm.MODID);

    public static final RegistryObject<EntityType<RedMushroomEntity>> RED_MUSHROOM_ENTITY = ENTITIES.register("red_mushroom_entity",
            () -> EntityType.Builder.<RedMushroomEntity>of(RedMushroomEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 1f)
                    .build(new ResourceLocation(MushoomsRealm.MODID, "red_mushroom_entity").toString())
    );

    public static final RegistryObject<EntityType<BrownMushroomEntity>> BROWN_MUSHROOM_ENTITY = ENTITIES.register("brown_mushroom_entity",
            () -> EntityType.Builder.<BrownMushroomEntity>of(BrownMushroomEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 1f)
                    .build(new ResourceLocation(MushoomsRealm.MODID, "brown_mushroom_entity").toString())
    );
}
