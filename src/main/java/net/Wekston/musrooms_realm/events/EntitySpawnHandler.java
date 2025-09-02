package net.Wekston.musrooms_realm.events;

import net.Wekston.musrooms_realm.registry.RegisterModEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

import static net.Wekston.musrooms_realm.Config.maxNumber;
import static net.Wekston.musrooms_realm.Config.minNumber;

public class EntitySpawnHandler {
    private static final Map<UUID, Long> playerTimers = new HashMap<>();
    private static final Random random = new Random();

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) return;
        if (event.player.level().isClientSide) return;

        Player player = event.player;
        UUID playerId = player.getUUID();
        long currentTime = player.level().getGameTime();
        if (!playerTimers.containsKey(playerId)) {
            long nextSpawnTime = currentTime + getRandomInterval();
            playerTimers.put(playerId, nextSpawnTime);
            return;
        }
        long nextSpawnTime = playerTimers.get(playerId);
        if (currentTime >= nextSpawnTime) {
            spawnEntityBasedOnDimension(player);
            playerTimers.put(playerId, currentTime + getRandomInterval());
        }
    }

    private static long getRandomInterval() {
        int minTicks = 20 * minNumber;
        int maxTicks = 20 * maxNumber;
        return minTicks + random.nextInt(maxTicks - minTicks);
    }

    private static void spawnEntityBasedOnDimension(Player player) {
        Level level = player.level();
        if (level.dimension().equals(Level.OVERWORLD)) {
            spawnCustomEntityNearPlayer(player, RegisterModEntity.BROWN_MUSHROOM_ENTITY.get());
        }
        else if (level.dimension().equals(Level.NETHER)) {
            spawnCustomEntityNearPlayer(player, RegisterModEntity.RED_MUSHROOM_ENTITY.get());
        }
    }

    private static void spawnCustomEntityNearPlayer(Player player, EntityType<?> entityType) {
        Level level = player.level();
        double angle = random.nextDouble() * Math.PI * 2;
        double distance = 5 + random.nextDouble() * 10;

        double x = player.getX() + Math.cos(angle) * distance;
        double y = player.getY();
        double z = player.getZ() + Math.sin(angle) * distance;
        BlockPos spawnPos = new BlockPos((int)x, (int)y, (int)z);
        spawnPos = findSafeSpawnPosition(level, spawnPos);

        if (spawnPos != null) {
            Entity entity = entityType.create(level);

            if (entity != null) {
                entity.setPos(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5);
                level.addFreshEntity(entity);
            }
        }
    }

    private static BlockPos findSafeSpawnPosition(Level level, BlockPos pos) {
        for (int i = 0; i < 10; i++) {
            BlockPos testPos = new BlockPos(pos.getX(), pos.getY() + i, pos.getZ());
            BlockPos belowPos = testPos.below();
            if (level.getBlockState(testPos).isAir() &&
                    level.getBlockState(belowPos).isSolid()) {
                return testPos;
            }
        }
        return null;
    }
}