package me.sevend.managers;

import me.sevend.config.storage.MapStorageManager;
import me.sevend.objects.Location;
import me.sevend.objects.MapCuboid;

import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

public class CuboidManager {

    private final List<MapCuboid> maps;
    private final MapStorageManager storage;

    public CuboidManager() {
        this.storage = new MapStorageManager(Paths.get("./mods/jRaider", "cuboids.json"));
        this.maps = storage.getMaps();
    }

    public void createMap(String name) {
        MapCuboid map = new MapCuboid(null, null);
        maps.add(map);
        storage.save();
    }

    public void removeMap(MapCuboid map) {
        maps.remove(map);
        storage.save();
    }

    public boolean canPlace(UUID uuid, Location location) {
        boolean canBreak = true;
        if(maps.stream().anyMatch(mapCuboid -> mapCuboid.contains(location.getX(), location.getY(), location.getZ()))) {
            canBreak = false;
        }

        return canBreak;
    }

    public void saveMaps(){
        storage.save();
    }

    public List<MapCuboid> getMaps() {
        return maps;
    }
}