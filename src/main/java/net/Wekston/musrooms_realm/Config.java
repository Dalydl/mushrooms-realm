package net.Wekston.musrooms_realm;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

@Mod.EventBusSubscriber(modid = MushoomsRealm.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config
{
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    private static final ForgeConfigSpec.IntValue MIN_TIME = BUILDER
            .comment("Минимальное время до спавна сущности (в секундах)\nMinimum time before entity spawn (in seconds)")
            .defineInRange("min_time", 300, 1, Integer.MAX_VALUE);

    private static final ForgeConfigSpec.IntValue MAX_TIME = BUILDER
            .comment("Максимальное время до спавна сущности (в секундах)\nMaximum time before entity spawn (in seconds)")
            .defineInRange("max_time", 3600, 1, Integer.MAX_VALUE);

    private static final ForgeConfigSpec.IntValue DESPAWN_TIME = BUILDER
            .comment("Время до деспавна сущности (в секундах)\nTime until entity despawning (in seconds)")
            .defineInRange("despawn_time", 600, 1, Integer.MAX_VALUE);

    static final ForgeConfigSpec SPEC = BUILDER.build();

    public static int minNumber;

    public static int maxNumber;
    public static int despawnNumber;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event)
    {
        minNumber = MIN_TIME.get();
        maxNumber = MAX_TIME.get();
        despawnNumber = DESPAWN_TIME.get();
    }
}
