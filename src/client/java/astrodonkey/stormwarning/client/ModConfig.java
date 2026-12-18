package astrodonkey.stormwarning.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ModConfig {
    public String _messageTypeOptions = "chat, actionbar, title";
    public String messageType = "actionbar";
    public String startMessage = "⚡ Thunderstorm Started ⚡";
    public String stopMessage = "⛅ Thunderstorm Stopped ⛅";

    private static final Logger LOGGER = LoggerFactory.getLogger("storm-warning");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH =
            FabricLoader.getInstance().getConfigDir().resolve("storm-warning.json");

    public static ModConfig load() {
        try {
            if (Files.exists(CONFIG_PATH)) {
                return GSON.fromJson(Files.readString(CONFIG_PATH), ModConfig.class);
            }
        } catch (IOException e) {
            LOGGER.error("Failed to load config", e);
        }
        ModConfig config = new ModConfig();
        save(config);
        return config;
    }

    public static void save(ModConfig config) {
        try {
            Files.writeString(CONFIG_PATH, GSON.toJson(config));
        } catch (IOException e) {
            LOGGER.error("Failed to save config", e);
        }
    }
}