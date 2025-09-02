package net.Wekston.musrooms_realm.registry;

import com.google.common.collect.ImmutableMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.Wekston.musrooms_realm.MushoomsRealm;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.List;

public class ModVillagers {
    public static final DeferredRegister<PoiType> POI_TYPES =
            DeferredRegister.create(ForgeRegistries.POI_TYPES, MushoomsRealm.MODID);
    public static final DeferredRegister<VillagerProfession> VILLAGER_PROFESSIONS =
            DeferredRegister.create(ForgeRegistries.VILLAGER_PROFESSIONS, MushoomsRealm.MODID);




    public static void register(IEventBus eventBus) {
        POI_TYPES.register(eventBus);
        VILLAGER_PROFESSIONS.register(eventBus);
    }

    public static final Int2ObjectMap<VillagerTrades.ItemListing[]> MUSHROOMS =
            toIntMap(ImmutableMap.of(1, new VillagerTrades.ItemListing[]{
                    new EnchantedSwordTrade(Items.DIAMOND_SWORD, 1,Items.DIAMOND_SWORD, 1, Items.EMERALD, 16,
                            2,
                            5),
                    new EnchantedToolsTrade(Items.DIAMOND_AXE, 1, Items.DIAMOND_AXE, 1, Items.EMERALD, 12,
                            2,
                            5),
                    new EnchantedToolsTrade(Items.DIAMOND_PICKAXE, 1, Items.DIAMOND_PICKAXE, 1, Items.EMERALD, 12,
                             3,
                            5),
                    new EnchantedArmorTradeItems(Items.DIAMOND_HELMET, 1,Items.DIAMOND_HELMET, 1, Items.EMERALD,18, 1, 5),
                    new EnchantedArmorTradeItems(Items.DIAMOND_CHESTPLATE, 1,Items.DIAMOND_CHESTPLATE, 1, Items.EMERALD,24, 1, 5),
                    new EnchantedArmorTradeItems(Items.DIAMOND_LEGGINGS,  1,Items.DIAMOND_LEGGINGS, 1, Items.EMERALD,20, 1, 5),
                    new EnchantedArmorTradeItems(Items.DIAMOND_BOOTS,  1,Items.DIAMOND_BOOTS, 1, Items.EMERALD,14, 1, 5),
                    new EmeraldForItems(Items.EMERALD, 1, Items.LAPIS_LAZULI, 10, Items.AIR, 0, 20, 12),
                    new EmeraldForItems(Items.EMERALD, 1, Items.IRON_INGOT, 2, Items.AIR, 0, 10,  8),
                    new EmeraldForItems(Items.EMERALD, 1, Items.COPPER_INGOT, 16, Items.AIR, 0, 15, 6)
            },
                    2, new VillagerTrades.ItemListing[]{
                            new EnchantedSwordTrade(Items.NETHERITE_SWORD, 1,Items.NETHERITE_SWORD, 1,  Items.NETHERITE_INGOT,1,
                                    2,
                                    5),
                            new EnchantedToolsTrade(Items.NETHERITE_AXE, 1,Items.DIAMOND_AXE, 1, Items.NETHERITE_INGOT,1,
                                    2,
                                    5),
                            new EnchantedToolsTrade(Items.NETHERITE_PICKAXE, 1,Items.DIAMOND_PICKAXE, 1, Items.NETHERITE_INGOT,1,
                                    3,
                                    5),
                            new EnchantedArmorTradeItems(Items.NETHERITE_HELMET, 1,Items.DIAMOND_HELMET, 1, Items.NETHERITE_INGOT,1, 1, 5),
                            new EnchantedArmorTradeItems(Items.NETHERITE_CHESTPLATE, 1, Items.DIAMOND_CHESTPLATE, 1, Items.NETHERITE_INGOT,1, 1, 5),
                            new EnchantedArmorTradeItems(Items.NETHERITE_LEGGINGS, 1, Items.DIAMOND_LEGGINGS, 1, Items.NETHERITE_INGOT, 1, 1, 5),
                            new EnchantedArmorTradeItems(Items.NETHERITE_BOOTS, 1, Items.DIAMOND_BOOTS, 1, Items.NETHERITE_INGOT,1, 1, 5),
                            new EmeraldForItems(Items.DIAMOND, 1, Items.EMERALD, 1, Items.AIR, 0, 20, 12),
                            new EmeraldForItems(Items.NETHERITE_SCRAP, 3, Items.ANCIENT_DEBRIS, 2, Items.AIR, 0, 10,  8),
                            new EmeraldForItems(Items.ENCHANTED_GOLDEN_APPLE, 1, Items.EMERALD, 64, Items.GOLDEN_APPLE, 1, 15, 6)
                    }
            ));

    private static Int2ObjectMap<VillagerTrades.ItemListing[]> toIntMap(ImmutableMap<Integer, VillagerTrades.ItemListing[]> p_35631_) {
        return new Int2ObjectOpenHashMap<>(p_35631_);
    }

    static class EnchantedArmorTradeItems implements VillagerTrades.ItemListing {
        private final Item resultItem;
        private final int resultCount;
        private final Item requiredItem;
        private final int requiredCount;
        private final Item requiredItem2;
        private final int requiredCount2;
        private final int maxUses;
        private final int villagerXp;
        private final float priceMultiplier;

        public EnchantedArmorTradeItems(Item resultItem, int resultCount, Item requiredItem,
                                   int requiredCount, Item requiredItem2,
                                        int requiredCount2,
                                   int maxUses, int villagerXp) {
            this.resultItem = resultItem;
            this.resultCount = resultCount;
            this.requiredItem = requiredItem;
            this.requiredCount = requiredCount;
            this.requiredItem2 = requiredItem2;
            this.requiredCount2 = requiredCount2;
            this.maxUses = maxUses;
            this.villagerXp = villagerXp;
            this.priceMultiplier = 0.05F;
        }

        @Override
        public MerchantOffer getOffer(Entity trader, RandomSource random) {
            ItemStack resultStack = new ItemStack(resultItem, resultCount);
            addEnchantments(resultStack, random);
            ItemStack emeraldCost = new ItemStack(requiredItem2, requiredCount2);
            ItemStack itemCost = new ItemStack(requiredItem, requiredCount);

            return new MerchantOffer(
                    emeraldCost,
                    itemCost,
                    resultStack,
                    maxUses,
                    villagerXp,
                    priceMultiplier
            );
        }

        private void addEnchantments(ItemStack stack, RandomSource random) {
            addSmartEnchantment(stack, random, 4, 5);

        }

        private void addSmartEnchantment(ItemStack stack, RandomSource random,
                                         int minLevel, int maxLevel) {
            List<Enchantment> possibleEnchants = List.of(
                            Enchantments.ALL_DAMAGE_PROTECTION,
                            Enchantments.FIRE_PROTECTION,
                            Enchantments.BLAST_PROTECTION,
                            Enchantments.PROJECTILE_PROTECTION,
                            Enchantments.UNBREAKING,
                            Enchantments.MENDING
                    ).stream()
                    .filter(e -> e.canEnchant(stack) && !stack.isEnchanted())
                    .toList();

            if (!possibleEnchants.isEmpty()) {
                Enchantment enchant = possibleEnchants.get(random.nextInt(possibleEnchants.size()));
                int level = random.nextIntBetweenInclusive(
                        Math.min(minLevel, enchant.getMaxLevel()),
                        Math.min(maxLevel, enchant.getMaxLevel())
                );
                stack.enchant(enchant, level);
            }
        }
    }
    static class EnchantedToolsTrade implements VillagerTrades.ItemListing {
        private final Item resultItem;
        private final int resultCount;
        private final Item requiredItem;
        private final int requiredCount;
        private final Item requiredItem2;
        private final int requiredCount2;
        private final int maxUses;
        private final int villagerXp;
        private final float priceMultiplier;

        public EnchantedToolsTrade(Item resultItem, int resultCount, Item requiredItem,
                                   int requiredCount,Item requiredItem2,
                                   int requiredCount2,
                                   int maxUses, int villagerXp) {
            this.resultItem = resultItem;
            this.resultCount = resultCount;
            this.requiredItem = requiredItem;
            this.requiredCount = requiredCount;
            this.requiredItem2 = requiredItem2;
            this.requiredCount2 = requiredCount2;
            this.maxUses = maxUses;
            this.villagerXp = villagerXp;
            this.priceMultiplier = 0.05F;
        }

        @Override
        public MerchantOffer getOffer(Entity trader, RandomSource random) {
            ItemStack resultStack = new ItemStack(resultItem, resultCount);
            addEnchantments(resultStack, random);
            ItemStack emeraldCost = new ItemStack(requiredItem2, requiredCount2);
            ItemStack itemCost = new ItemStack(requiredItem, requiredCount);

            return new MerchantOffer(
                    emeraldCost,
                    itemCost,
                    resultStack,
                    maxUses,
                    villagerXp,
                    priceMultiplier
            );
        }

        private void addEnchantments(ItemStack stack, RandomSource random) {
            addSmartEnchantment(stack, random, 4, 5);

        }

        private void addSmartEnchantment(ItemStack stack, RandomSource random,
                                         int minLevel, int maxLevel) {
            List<Enchantment> possibleEnchants = List.of(
                            Enchantments.BLOCK_EFFICIENCY,
                            Enchantments.UNBREAKING,
                            Enchantments.MENDING
                    ).stream()
                    .filter(e -> e.canEnchant(stack) && !stack.isEnchanted())
                    .toList();

            if (!possibleEnchants.isEmpty()) {
                Enchantment enchant = possibleEnchants.get(random.nextInt(possibleEnchants.size()));
                int level = random.nextIntBetweenInclusive(
                        Math.min(minLevel, enchant.getMaxLevel()),
                        Math.min(maxLevel, enchant.getMaxLevel())
                );
                stack.enchant(enchant, level);
            }
        }
    }
    static class EnchantedSwordTrade implements VillagerTrades.ItemListing {
        private final Item resultItem;
        private final int resultCount;
        private final Item requiredItem;
        private final int requiredCount;
        private final Item requiredItem2;
        private final int requiredCount2;
        private final int maxUses;
        private final int villagerXp;
        private final float priceMultiplier;

        public EnchantedSwordTrade(Item resultItem, int resultCount, Item requiredItem,
                                   int requiredCount, Item requiredItem2,
                                   int requiredCount2,
                                   int maxUses, int villagerXp) {
            this.resultItem = resultItem;
            this.resultCount = resultCount;
            this.requiredItem = requiredItem;
            this.requiredCount = requiredCount;
            this.requiredItem2 = requiredItem2;
            this.requiredCount2 = requiredCount2;
            this.maxUses = maxUses;
            this.villagerXp = villagerXp;
            this.priceMultiplier = 0.05F;
        }

        @Override
        public MerchantOffer getOffer(Entity trader, RandomSource random) {
            ItemStack resultStack = new ItemStack(resultItem, resultCount);
            addEnchantments(resultStack, random);
            ItemStack emeraldCost = new ItemStack(requiredItem2, requiredCount2);
            ItemStack itemCost = new ItemStack(requiredItem, requiredCount);

            return new MerchantOffer(
                    emeraldCost,
                    itemCost,
                    resultStack,
                    maxUses,
                    villagerXp,
                    priceMultiplier
            );
        }

        private void addEnchantments(ItemStack stack, RandomSource random) {
            addSmartEnchantment(stack, random, 4, 5);

        }

        private void addSmartEnchantment(ItemStack stack, RandomSource random,
                                         int minLevel, int maxLevel) {
            List<Enchantment> possibleEnchants = List.of(
                            Enchantments.SHARPNESS,
                            Enchantments.UNBREAKING,
                            Enchantments.SMITE,
                            Enchantments.MOB_LOOTING,
                            Enchantments.SWEEPING_EDGE,
                            Enchantments.MENDING
                    ).stream()
                    .filter(e -> e.canEnchant(stack) && !stack.isEnchanted())
                    .toList();

            if (!possibleEnchants.isEmpty()) {
                Enchantment enchant = possibleEnchants.get(random.nextInt(possibleEnchants.size()));
                int level = random.nextIntBetweenInclusive(
                        Math.min(minLevel, enchant.getMaxLevel()),
                        Math.min(maxLevel, enchant.getMaxLevel())
                );
                stack.enchant(enchant, level);
            }
        }
    }
    static class EmeraldForItems implements VillagerTrades.ItemListing {
        private final Item resultItem;
        private final int resultCount;
        private final Item requiredItem;
        private final Item requiredItem2;
        private final int requiredCount;
        private final int requiredCount2;
        private final int maxUses;
        private final int villagerXp;
        private final float priceMultiplier;
        public EmeraldForItems(Item resultItem, int resultCount, Item requiredItem,
                               int requiredCount,Item requiredItem2,
                               int requiredCount2,
                               int maxUses, int villagerXp) {
            this.resultItem = resultItem;
            this.resultCount = resultCount;
            this.requiredItem = requiredItem;
            this.requiredItem2 = requiredItem2;
            this.requiredCount = requiredCount;
            this.requiredCount2 = requiredCount2;
            this.maxUses = maxUses;
            this.villagerXp = villagerXp;
            this.priceMultiplier = 0.05F;
        }

        @Override
        public MerchantOffer getOffer(Entity trader, RandomSource random) {
            ItemStack resultStack = new ItemStack(resultItem, resultCount);

            ItemStack emeraldCost = new ItemStack(requiredItem, requiredCount);
            ItemStack itemCost = new ItemStack(requiredItem2, requiredCount2);

            return new MerchantOffer(
                    emeraldCost,
                    itemCost,
                    resultStack,
                    maxUses,
                    villagerXp,
                    priceMultiplier
            );
        }
    }

}