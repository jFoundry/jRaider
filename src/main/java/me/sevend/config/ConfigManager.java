package me.sevend.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import me.sevend.objects.Location;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.concurrent.CompletableFuture;

/**
 * Handles loading, saving, and caching of plugin configuration (config.json)
 * and messages (messages.json) in a single manager.
 */
public class ConfigManager {

    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .disableHtmlEscaping()
            .create();

    private final Path pluginFolder;
    private final Path configPath;

    /** Cached AppConfig instance */
    private volatile AppConfig cachedConfig;
    /** Cached spawn location */
    private volatile Location cachedSpawn;

    /**
     * Initializes the ConfigManager and ensures the plugin folder exists.
     *
     * @param pluginPath Path to the plugin's folder.
     */
    public ConfigManager(String pluginPath) {
        this.pluginFolder = Paths.get(pluginPath);
        this.configPath = pluginFolder.resolve("config.json");

        createDirectoryIfNeeded();
        reloadConfig();
    }

    // ================================
    // AppConfig (config.json) methods
    // ================================

    /**
     * Saves the AppConfig asynchronously.
     *
     * @param config AppConfig instance to save.
     */
    public void saveConfig(AppConfig config) {
        this.cachedConfig = config;
        CompletableFuture.runAsync(() -> {
            try {
                String json = GSON.toJson(config);
                Files.writeString(this.configPath, json,
                        StandardOpenOption.CREATE,
                        StandardOpenOption.TRUNCATE_EXISTING);
            } catch (IOException e) {
                System.err.println("[ConfigManager] Error saving config.json: " + e.getMessage());
            }
        });
    }

    /**
     * Loads or reloads the AppConfig from config.json.
     * If the file does not exist, defaults are created.
     */
    public void reloadConfig() {
        if (!Files.exists(this.configPath)) {
            this.cachedConfig = new AppConfig();
            saveConfig(this.cachedConfig);
            return;
        }

        try (Reader reader = Files.newBufferedReader(this.configPath)) {
            this.cachedConfig = GSON.fromJson(reader, AppConfig.class);
            if (this.cachedConfig == null)
                this.cachedConfig = new AppConfig();
        } catch (IOException e) {
            System.err.println("[ConfigManager] Could not load config.json, using defaults.");
            this.cachedConfig = new AppConfig();
        }
    }

    /**
     * Gets the currently cached AppConfig instance.
     *
     * @return The cached AppConfig or a new default instance if null.
     */
    public AppConfig getAppConfig() {
        return (this.cachedConfig != null) ? this.cachedConfig : new AppConfig();
    }

    // ================================
    // Spawn location methods
    // ================================

    /**
     * Saves the spawn location in memory and persists it in config.json.
     *
     * @param loc Location to save as the spawn.
     */
    public void saveSpawn(Location loc) {
        this.cachedSpawn = loc;
        getAppConfig().gameControl.spawn = loc.toString();
        saveConfig(getAppConfig());
    }

    /**
     * Returns the cached spawn location, or parses it from config.json if not cached.
     *
     * @return The spawn Location.
     */
    public Location getSpawn() {
        if (this.cachedSpawn == null) {
            this.cachedSpawn = new Location(getAppConfig().gameControl.spawn);
        }
        return this.cachedSpawn;
    }

    // ================================
    // Helper methods
    // ================================

    /** Creates the plugin folder if it does not already exist. */
    private void createDirectoryIfNeeded() {
        try {
            Files.createDirectories(this.pluginFolder);
        } catch (IOException ignored) {}
    }
}