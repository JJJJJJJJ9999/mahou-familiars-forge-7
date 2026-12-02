package com.mtfamiliars.client;

import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;

public final class ClientSetup {
    private ClientSetup() {}

    public static void init(IEventBus modBus) {
        modBus.addListener(ClientSetup::registerKeys);
        modBus.addListener(ClientSetup::registerRenderers);
        ClientEvents.register(MinecraftForge.EVENT_BUS);
    }

    private static void registerRenderers(net.minecraftforge.client.event.EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(com.mtfamiliars.registry.ModEntities.BODY.get(), FamiliarBodyRenderer::new);
    }

    private static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(Keybinds.OPEN_INVENTORY);
        event.register(Keybinds.SIGNAL_ATTACK);
        event.register(Keybinds.EXIT_EXPERIENCE);
        event.register(Keybinds.DESCEND);
    }
}
