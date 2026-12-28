package pl.zzorin;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.resources.Identifier;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.options.VideoSettingsScreen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class Zzorin implements ClientModInitializer {
    public static KeyMapping zoomKey;
    public static double scroll = 1;
    private static double current = 1;
    private static long last = System.nanoTime();

    public static boolean zooming() {
        return zoomKey != null && zoomKey.isDown() && Minecraft.getInstance().screen == null;
    }

    public static double zoomFactor() {
        long now = System.nanoTime();
        double dt = Math.min((now - last) / 1e9, 0.1);
        last = now;
        if (!zooming()) scroll = 1;
        double target = zooming() ? Config.get.zoomLevel * scroll : 1;
        current = Config.get.smoothZoom ? current + (target - current) * (1 - Math.exp(-14 * dt)) : target;
        return current;
    }

    @Override
    public void onInitializeClient() {
        Config.load();
        zoomKey = KeyBindingHelper.registerKeyBinding(
            new KeyMapping("Zoom", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_Z,
                KeyMapping.Category.register(Identifier.fromNamespaceAndPath("zzorin", "main"))));

        ScreenEvents.AFTER_INIT.register((mc, screen, w, h) -> {
            if (screen instanceof VideoSettingsScreen) {
                Screens.getButtons(screen).add(Button.builder(Component.literal("§b⚡ Zzorin"),
                        b -> mc.setScreen(new ZzorinScreen(screen, 0)))
                    .bounds(w - 86, 6, 80, 20).build());
            }
        });

        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("zzorin", "fps"), (graphics, delta) -> {
            Minecraft mc = Minecraft.getInstance();
            if (Config.get.fpsCounter && !mc.options.hideGui)
                graphics.drawString(mc.font, mc.getFps() + " FPS", 4, 4, 0xFF55FFFF);
        });
    }
}
