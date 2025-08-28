package xyz.luobo.playtime;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayTimeManager {
    private static final Map<UUID, Long> playTimeMap = new HashMap<>();

    public static void loadPlayTime(UUID uuid) {
        long time = TimeStorage.load(uuid);
        playTimeMap.put(uuid, time);
    }

    public static void addPlayTime(UUID uuid, long millis) {
        long current = playTimeMap.getOrDefault(uuid, 0L);
        playTimeMap.put(uuid, current + millis);
        TimeStorage.save(uuid, current + millis);
    }

    public static long getPlayTime(UUID uuid) {
        return playTimeMap.getOrDefault(uuid, 0L);
    }
}
