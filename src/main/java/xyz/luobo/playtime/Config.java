package xyz.luobo.playtime;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.IModBusEvent;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

@EventBusSubscriber(modid = Playtime.MODID)
public class Config implements IModBusEvent {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.BooleanValue RECORD_PLAY_TIME = BUILDER.comment("Whether to record the Play Time").define("recordPlayTime", true);

    static final ModConfigSpec SPEC = BUILDER.build();
    public static boolean recordPlayTime;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        recordPlayTime = RECORD_PLAY_TIME.get();
    }
}
