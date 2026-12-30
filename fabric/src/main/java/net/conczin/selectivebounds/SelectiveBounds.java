package net.conczin.selectivebounds;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;

public class SelectiveBounds implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Common.init();

        KeyMappingHelper.registerKeyMapping(KeyBindings.TOGGLE);

        ClientTickEvents.END_CLIENT_TICK.register(client -> KeyBindings.tick());
    }
}
