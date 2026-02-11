package me.sevend.config;

import me.sevend.objects.MapCuboid;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents all saved maps for the plugin.
 * Serialized/deserialized to maps.json using Gson.
 */
public class MapsConfig {

    /** List of all maps saved in the plugin */
    public List<MapCuboid> maps = new ArrayList<>();
}