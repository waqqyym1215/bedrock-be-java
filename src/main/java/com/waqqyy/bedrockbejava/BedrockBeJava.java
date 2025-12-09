package com.waqqyy.bedrockbejava;

import org.bukkit.plugin.java.JavaPlugin;
import java.util.logging.Level;

public class BedrockBeJava extends JavaPlugin {
    private static BedrockBeJava instance;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(new PvpListener(this), this);
        getLogger().log(Level.INFO, "Bedrock-Be-Java enabled (1.9 combat mode).");
    }

    public static BedrockBeJava getInstance() {
        return instance;
    }
}
