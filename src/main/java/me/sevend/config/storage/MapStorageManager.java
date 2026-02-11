package me.sevend.config.storage;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import me.sevend.config.MapsConfig;
import me.sevend.objects.MapCuboid;

import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static java.nio.file.StandardOpenOption.CREATE;
import static java.nio.file.StandardOpenOption.TRUNCATE_EXISTING;

/**
 * Handles loading, saving, and caching of game maps in maps.json.
 * <p>
 * This class uses Gson to serialize and deserialize {@link MapsConfig}.
 * </p>
 */
public class MapStorageManager {

    /** Gson instance for JSON serialization/deserialization */
    private static final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .disableHtmlEscaping()
            .create();

    /** Path to the maps.json file */
    private final Path mapsPath;

    /** Cached in-memory maps configuration */
    private MapsConfig cachedMaps;

    /**
     * Constructs a MapStorageManager for the given plugin folder.
     *
     * @param pluginFolder The folder where maps.json will be stored.
     */
    public MapStorageManager(Path pluginFolder) {
        this.mapsPath = pluginFolder.resolve("maps.json");
        load();
    }

    /**
     * Loads maps from maps.json into memory.
     * <p>
     * If the file does not exist or is invalid, initializes an empty {@link MapsConfig}
     * and creates the file.
     * </p>
     */
    public void load() {
        try {
            if (!Files.exists(mapsPath)) {
                cachedMaps = new MapsConfig();
                save();
                return;
            }

            try (Reader reader = Files.newBufferedReader(mapsPath)) {
                cachedMaps = gson.fromJson(reader, MapsConfig.class);
                if (cachedMaps == null) {
                    cachedMaps = new MapsConfig();
                }
            }
        } catch (Exception e) {
            cachedMaps = new MapsConfig();
            e.printStackTrace();
        }
    }

    /**
     * Saves the current in-memory maps to maps.json.
     */
    public void save() {
        try {
            Files.writeString(
                    mapsPath,
                    gson.toJson(cachedMaps),
                    CREATE,
                    TRUNCATE_EXISTING
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Gets the list of all cached maps.
     *
     * @return The list of {@link Map} objects.
     */
    public List<MapCuboid> getMaps() {
        return cachedMaps.maps;
    }
}