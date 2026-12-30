package net.conczin.selectivebounds;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

public class KeyBindings {
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath(Common.MOD_ID, "main")
    );

    public static final KeyMapping TOGGLE = new KeyMapping(
            "key.selectivebounds.toggle",
            InputConstants.Type.KEYBOARD,
            InputConstants.UNKNOWN.getValue(),
            CATEGORY
    );

    public static void tick() {
        while (TOGGLE.consumeClick()) {
            Common.toggleEnabled();
            Player player = Minecraft.getInstance().player;
            if (player != null) {
                player.sendOverlayMessage(Component.translatable(
                        Common.isEnabled() ? "message.selectivebounds.enabled" : "message.selectivebounds.disabled"
                ));
            }
        }
    }
}
