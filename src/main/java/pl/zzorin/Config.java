package pl.zzorin;

import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Files;
import java.nio.file.Path;

public class Config {
    public static Config get = new Config();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("zzorin.json");

    public int particlePercent = 100, entityDistance = 128, blockEntityDistance = 64, unfocusedFps = 15, zoomLevel = 4;
    public boolean weather = true, fog = true, animations = true, blockEffects = true;
    public boolean armorStands = true, itemFrames = true, droppedItems = true, paintings = true, xpOrbs = true, nameTags = true;
    public boolean vignette = true, toasts = true, bossBar = true, effectIcons = true, scoreboard = true;
    public boolean fpsCounter = true, unfocusedLimit = true;
    public boolean smoothZoom = true, scrollZoom = true, cinematicZoom = false;

    public java.util.Set<String> off = new java.util.HashSet<>();
    public static boolean on(String key) { return !get.off.contains(key); }

    public static void load() {
        try {
            if (Files.exists(FILE)) {
                Config c = new GsonBuilder().create().fromJson(Files.readString(FILE), Config.class);
                if (c != null) get = c;
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static void save() {
        try { Files.writeString(FILE, new GsonBuilder().setPrettyPrinting().create().toJson(get)); }
        catch (Exception e) { e.printStackTrace(); }
    }
}
