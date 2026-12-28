package pl.zzorin;

import net.minecraft.client.CloudStatus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.server.level.ParticleStatus;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.network.chat.Component;
import java.util.function.Consumer;

public class ZzorinScreen extends OptionsSubScreen {
    private static final String[] TABS = {"Wydajność", "Grafika", "Świat", "Obiekty", "Ekran", "Zoom", "Cząstki", "Byty", "Bloki"};
    private final int tab;

    public ZzorinScreen(Screen parent, int tab) {
        super(parent, Minecraft.getInstance().options, Component.literal("Zzorin"));
        this.tab = tab;
    }

    @Override
    protected void addTitle() {
        LinearLayout row = LinearLayout.horizontal().spacing(2);
        int w = Math.min(70, (width - 16) / TABS.length);
        for (int i = 0; i < TABS.length; i++) {
            int n = i;
            Button b = Button.builder(Component.literal(TABS[i]),
                x -> minecraft.setScreen(new ZzorinScreen(lastScreen, n))).size(w, 20).build();
            b.active = i != tab;
            row.addChild(b);
        }
        layout.addToHeader(row);
    }

    private static OptionInstance<Boolean> bool(String name, boolean value, Consumer<Boolean> set) {
        return OptionInstance.createBoolean(name, value, set);
    }

    private static OptionInstance<Integer> num(String name, int min, int max, int value, Consumer<Integer> set) {
        return new OptionInstance<>(name, OptionInstance.noTooltip(),
            (label, v) -> Component.empty().append(label).append(": " + v),
            new OptionInstance.IntRange(min, max), value, set);
    }

    private OptionInstance<Boolean> toggle(String name, String key) {
        return bool(name, Config.on(key), v -> {
            if (v) Config.get.off.remove(key); else Config.get.off.add(key);
        });
    }

    private Button preset(String name, Runnable action) {
        return Button.builder(Component.literal(name), b -> {
            action.run();
            Config.save();
            options.save();
            minecraft.setScreen(new ZzorinScreen(lastScreen, tab));
        }).width(150).build();
    }

    private void apply(boolean fast) {
        Config c = Config.get;
        options.renderDistance().set(fast ? 8 : 16);
        options.simulationDistance().set(fast ? 5 : 10);
        options.cloudStatus().set(fast ? CloudStatus.OFF : CloudStatus.FANCY);
        options.particles().set(fast ? ParticleStatus.DECREASED : ParticleStatus.ALL);
        options.ambientOcclusion().set(!fast);
        options.entityShadows().set(!fast);
        options.biomeBlendRadius().set(fast ? 0 : 2);
        options.enableVsync().set(false);
        options.framerateLimit().set(260);
        c.particlePercent = fast ? 30 : 100;
        c.entityDistance = fast ? 48 : 128;
        c.blockEntityDistance = fast ? 32 : 64;
        c.weather = c.fog = c.animations = c.blockEffects = !fast;
    }

    @Override
    protected void addOptions() {
        Options o = options;
        Config c = Config.get;
        switch (tab) {
            case 0 -> {
                list.addSmall(preset("§aPreset: maks. FPS", () -> apply(true)), preset("§dPreset: jakość", () -> apply(false)));
                list.addSmall(preset("§cPreset: słaby komputer", () -> {
                    apply(true);
                    options.renderDistance().set(5);
                    options.mipmapLevels().set(0);
                    c.particlePercent = 5; c.entityDistance = 32; c.blockEntityDistance = 16;
                }), preset("§ePrzywróć wszystko", () -> {
                    c.off.clear(); apply(false);
                    c.armorStands = c.itemFrames = c.droppedItems = c.paintings = c.xpOrbs = c.nameTags = true;
                }));
                list.addSmall(o.framerateLimit(), o.enableVsync(), o.renderDistance(), o.simulationDistance(),
                    o.prioritizeChunkUpdates(), o.inactivityFpsLimit(), o.entityDistanceScaling(),
                    bool("Ogranicz FPS w tle", c.unfocusedLimit, v -> c.unfocusedLimit = v),
                    num("FPS w tle", 5, 60, c.unfocusedFps, v -> c.unfocusedFps = v));
            }
            case 1 -> list.addSmall(o.cutoutLeaves(), o.improvedTransparency(), o.textureFiltering(), o.maxAnisotropyBit(),
                    o.weatherRadius(), o.cloudRange(), o.chunkSectionFadeInTime(), o.vignette(), o.ambientOcclusion(), o.biomeBlendRadius(), o.mipmapLevels(),
                    o.entityShadows(), o.gamma(), o.glintSpeed(), o.glintStrength(),
                    bool("Animacje tekstur", c.animations, v -> c.animations = v),
                    bool("Mgła", c.fog, v -> c.fog = v));
            case 2 -> list.addSmall(o.cloudStatus(), o.particles(),
                    num("Cząsteczki %", 0, 100, c.particlePercent, v -> c.particlePercent = v),
                    bool("Deszcz i śnieg", c.weather, v -> c.weather = v),
                    bool("Efekty bloków", c.blockEffects, v -> c.blockEffects = v));
            case 3 -> list.addSmall(
                    num("Zasięg mobów", 16, 256, c.entityDistance, v -> c.entityDistance = v),
                    num("Zasięg skrzyń itp.", 8, 128, c.blockEntityDistance, v -> c.blockEntityDistance = v),
                    bool("Stojaki na zbroję", c.armorStands, v -> c.armorStands = v),
                    bool("Ramki", c.itemFrames, v -> c.itemFrames = v),
                    bool("Leżące przedmioty", c.droppedItems, v -> c.droppedItems = v),
                    bool("Obrazy", c.paintings, v -> c.paintings = v),
                    bool("Kule XP", c.xpOrbs, v -> c.xpOrbs = v),
                    bool("Nazwy nad głowami", c.nameTags, v -> c.nameTags = v));
            case 4 -> list.addSmall(o.fullscreen(), o.guiScale(), o.fov(), o.fovEffectScale(), o.bobView(),
                    o.attackIndicator(), o.screenEffectScale(), o.darknessEffectScale(), o.damageTiltStrength(),
                    o.menuBackgroundBlurriness(), o.showAutosaveIndicator(),
                    bool("Licznik FPS", c.fpsCounter, v -> c.fpsCounter = v),
                    bool("Powiadomienia", c.toasts, v -> c.toasts = v),
                    bool("Pasek bossa", c.bossBar, v -> c.bossBar = v),
                    bool("Ikony efektów", c.effectIcons, v -> c.effectIcons = v),
                    bool("Tablica wyników", c.scoreboard, v -> c.scoreboard = v),
                    toggle("Celownik", "h.crosshair"),
                    toggle("Napisy na środku", "h.title"),
                    toggle("Napisy nad paskiem", "h.actionbar"),
                    toggle("Nazwa przedmiotu", "h.itemname"),
                    toggle("Nakładka portalu", "h.portal"),
                    toggle("Nakładka nudności", "h.nausea"),
                    toggle("Ogień na ekranie", "h.fire"), toggle("Woda na ekranie", "h.water"));
            case 5 -> list.addSmall(
                    num("Przybliżenie x", 2, 10, c.zoomLevel, v -> c.zoomLevel = v),
                    bool("Płynny zoom", c.smoothZoom, v -> c.smoothZoom = v),
                    bool("Zoom kółkiem", c.scrollZoom, v -> c.scrollZoom = v),
                    bool("Kamera filmowa", c.cinematicZoom, v -> c.cinematicZoom = v));
            case 6 -> list.addSmall(
                    toggle("Dym", "p.smoke"),
                    toggle("Dym z ogniska", "p.campfire"),
                    toggle("Płomienie", "p.flame"),
                    toggle("Wybuchy", "p.explosion"),
                    toggle("Krople i bąbelki", "p.water"),
                    toggle("Lawa", "p.lava"),
                    toggle("Portal", "p.portal"),
                    toggle("Mikstury", "p.effect"),
                    toggle("Fajerwerki", "p.firework"),
                    toggle("Totem", "p.totem"),
                    toggle("Zaklinanie", "p.enchant"),
                    toggle("Trafienia krytyczne", "p.crit"),
                    toggle("Niszczenie bloków", "p.block"));
            case 7 -> list.addSmall(
                    toggle("Potwory", "e.monster"),
                    toggle("Zwierzęta", "e.animal"),
                    toggle("Wieśniacy", "e.villager"),
                    toggle("Ryby i kałamarnice", "e.fish"),
                    toggle("Nietoperze", "e.bat"),
                    toggle("Wagoniki", "e.minecart"),
                    toggle("Łódki", "e.boat"),
                    toggle("Strzały i pociski", "e.arrow"),
                    toggle("Spadające bloki", "e.falling"),
                    toggle("Zapalone TNT", "e.tnt"));
            default -> list.addSmall(
                    toggle("Skrzynie", "b.chest"),
                    toggle("Skrzynie Endu", "b.ender"),
                    toggle("Shulkery", "b.shulker"),
                    toggle("Tabliczki", "b.sign"),
                    toggle("Sztandary", "b.banner"),
                    toggle("Łóżka", "b.bed"),
                    toggle("Głowy", "b.skull"),
                    toggle("Promień magicznej latarni", "b.beacon"),
                    toggle("Księga stołu", "b.enchant"),
                    toggle("Jedzenie na ognisku", "b.campfire"),
                    toggle("Dzwony", "b.bell"),
                    toggle("Przewodniki", "b.conduit"),
                    toggle("Ozdobne dzbany", "b.pot"));
        }
    }

    @Override
    public void removed() {
        Config.save();
        minecraft.updateMaxMipLevel(options.mipmapLevels().get());
        minecraft.delayTextureReload();
        super.removed();
    }
}
