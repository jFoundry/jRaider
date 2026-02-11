package me.sevend;

import com.hypixel.hytale.server.core.io.adapter.PacketAdapters;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import me.sevend.config.ConfigManager;
import me.sevend.events.PacketListener;
import me.sevend.managers.CuboidManager;

import javax.annotation.Nonnull;

public class JRaider extends JavaPlugin {

    private static JRaider instance;

    private ConfigManager configManager;
    private CuboidManager mapManager;

    public JRaider(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        instance = this;
        registerManagers();
        registerListeners();
    }

    private void registerManagers() {
        configManager = new ConfigManager("./mods/jRaider");
        mapManager = new CuboidManager();
    }

    private void registerListeners() {
        PacketAdapters.registerInbound(new PacketListener());
    }

    public static JRaider getInstance() {
        return instance;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public CuboidManager getMapManager() {
        return mapManager;
    }
}

