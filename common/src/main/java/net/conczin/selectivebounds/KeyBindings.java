package net.conczin.selectivebounds;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import org.lwjgl.glfw.GLFW;

public class KeyBindings {
    public static final KeyMapping TOGGLE = new KeyMapping(
            "key.selectivebounds.toggle",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_UNKNOWN,
            "key.categories.selectivebounds"
    );

    public static void tick() {
        while (TOGGLE.consumeClick()) {
            Common.toggleEnabled();
            Player player = Minecraft.getInstance().player;
            if (player != null) {
                player.displayClientMessage(Component.translatable(
                        Common.isEnabled() ? "message.selectivebounds.enabled" : "message.selectivebounds.disabled"
                ), true);
            }
        }
    }
}
