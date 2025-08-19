package dev.crystaworld.velocity.multiplatform.velocity

import com.google.inject.Inject
import com.velocitypowered.api.event.Subscribe
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent
import com.velocitypowered.api.plugin.Plugin
import com.velocitypowered.api.proxy.ProxyServer
import org.slf4j.Logger

@Plugin(
    id = "velocity-multiplatform",
    name = "velocity-multiplatform",
    version = "1.0.0",
    authors = ["crystaworld"],
    description = "Template plugin with Initialize block only"
)
class Main @Inject constructor(
    private val server: ProxyServer,
    private val logger: Logger
) {
    @Subscribe
    fun onProxyInitialization(event: ProxyInitializeEvent) {
        // Initialize only
        logger.info("velocity-multiplatform (Velocity) initialized")
    }
}
