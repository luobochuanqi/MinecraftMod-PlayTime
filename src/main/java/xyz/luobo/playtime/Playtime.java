package xyz.luobo.playtime;

import com.mojang.logging.LogUtils;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.IModBusEvent;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod(Playtime.MODID)
public class Playtime {
    public static final String MODID = "playtime";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Playtime(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.register(this);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    @EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
    public static class ModEvents implements IModBusEvent {
        private static final Map<UUID, Long> loginTime = new HashMap<>();

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
        }
        @SubscribeEvent
        public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
            UUID uuid = event.getEntity().getUUID();

            loginTime.put(uuid, System.currentTimeMillis());
            PlayTimeManager.loadPlayTime(uuid); // 加载之前的时长
        }
        @SubscribeEvent
        public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
            UUID uuid = event.getEntity().getUUID();
            if (loginTime.containsKey(uuid)) {
                long duration = System.currentTimeMillis() - loginTime.get(uuid);
                PlayTimeManager.addPlayTime(uuid, duration);
                loginTime.remove(uuid);
            }
        }
        @SubscribeEvent
        public static void onRegisterCommands(RegisterCommandsEvent event) {
            event.getDispatcher().register(
                    Commands.literal("playtime")
                            .executes(ctx -> {
                                ServerPlayer player = ctx.getSource().getPlayerOrException();
                                long time = PlayTimeManager.getPlayTime(player.getUUID());
                                long minutes = time / 1000 / 60;
                                player.sendSystemMessage(Component.literal("总游戏时长: " + minutes + " 分钟"));
                                return 1;
                            })
            );
        }
    }
}
