package xyz.luobo.playtime;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

public class TimeStorage {
    private static final Path SAVE_DIR = Paths.get("playtime_data");

    public static void save(UUID uuid, long millis) {
        try {
            if (!Files.exists(SAVE_DIR)) Files.createDirectories(SAVE_DIR);
            Path file = SAVE_DIR.resolve(uuid + ".json");
            JsonObject json = new JsonObject();
            json.addProperty("playtime", millis);
            Files.write(file, new Gson().toJson(json).getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static long load(UUID uuid) {
        try {
            Path file = SAVE_DIR.resolve(uuid + ".json");
            if (Files.exists(file)) {
                String content = Files.readString(file);
                JsonObject json = new Gson().fromJson(content, JsonObject.class);
                return json.get("playtime").getAsLong();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return 0L;
    }
}
