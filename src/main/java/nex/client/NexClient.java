package nex.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public final class NexClient implements ClientModInitializer {
    public static final String MOD_ID = "nexclient";
    private static KeyMapping openGui;
    private static double previousGamma = 1.0;
    private static boolean gammaCaptured = false;

    @Override
    public void onInitializeClient() {
        openGui = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.nexclient.open_gui",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyMapping.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.consumeClick()) {
                if (client.screen == null) client.setScreen(new NexClickScreen());
            }
            applyFullbright(client);
        });
    }

    private static void applyFullbright(Minecraft client) {
        if (client.options == null) return;
        if (NexClickScreen.isEnabled("Fullbright")) {
            if (!gammaCaptured) {
                previousGamma = client.options.gamma().get();
                gammaCaptured = true;
            }
            client.options.gamma().set(16.0);
        } else if (gammaCaptured) {
            client.options.gamma().set(previousGamma);
            gammaCaptured = false;
        }
    }
}
