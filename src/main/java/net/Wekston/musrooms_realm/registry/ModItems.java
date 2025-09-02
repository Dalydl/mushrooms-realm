package net.Wekston.musrooms_realm.registry;

import net.Wekston.musrooms_realm.MushoomsRealm;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MushoomsRealm.MODID);
    public static final RegistryObject<ForgeSpawnEggItem> RED_MUSHROOM_SPAWN_EGG = ITEMS.register("red_mushroom_spawn_egg", () -> new ForgeSpawnEggItem(RegisterModEntity.RED_MUSHROOM_ENTITY, 0xA10000, 0xD1D1D1, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> BROWN_MUSHROOM_SPAWN_EGG = ITEMS.register("brown_mushroom_spawn_egg", () -> new ForgeSpawnEggItem(RegisterModEntity.BROWN_MUSHROOM_ENTITY, 0xB57E55, 0xC7BD9C, new Item.Properties()));

}
