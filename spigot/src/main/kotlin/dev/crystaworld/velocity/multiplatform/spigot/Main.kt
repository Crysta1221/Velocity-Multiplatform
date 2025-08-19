package dev.crystaworld.velocity.multiplatform.spigot

import org.bukkit.plugin.java.JavaPlugin

class Main : JavaPlugin() {
    override fun onEnable() {
        // Initialize only
        logger.info("velocity-multiplatform (Spigot) initialized")
    }

    override fun onDisable() {
        // No-op
    }
}
