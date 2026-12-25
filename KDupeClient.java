package example.kdupe.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class KDupeClient implements ClientModInitializer {
    private static KeyBinding duplicateKey;

    @Override
    public void onInitializeClient() {
        duplicateKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.kdupe.duplicate",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_K,
            "category.kdupe"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (duplicateKey.wasPressed()) {
                if (client.getNetworkHandler() != null) {
                    client.getNetworkHandler().sendChatCommand("kdupe");
                }
            }
        });
    }
}
