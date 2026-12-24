package de.bynks;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;
import java.io.*;
import java.nio.file.*;
import java.util.Properties;

public class Bynks implements ClientModInitializer {
    public static boolean dropProtection = false;
    public static float itemScale = 1.0f;
    public static int theme = 0;
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("bynks.properties");

    @Override
    public void onInitializeClient() {
        load();
        KeyBinding key = KeyBindingHelper.registerKeyBinding(
            new KeyBinding("Bynks Menü", GLFW.GLFW_KEY_Y, "Bynks Essentials"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (key.wasPressed()) client.setScreen(new MenuScreen());
        });
    }

    static void load() {
        try (Reader r = Files.newBufferedReader(FILE)) {
            Properties p = new Properties();
            p.load(r);
            dropProtection = Boolean.parseBoolean(p.getProperty("drop", "false"));
            itemScale = Float.parseFloat(p.getProperty("scale", "1.0"));
            theme = Integer.parseInt(p.getProperty("theme", "0"));
        } catch (IOException | NumberFormatException ignored) { }
    }

    static void save() {
        try (Writer w = Files.newBufferedWriter(FILE)) {
            Properties p = new Properties();
            p.setProperty("drop", String.valueOf(dropProtection));
            p.setProperty("scale", String.valueOf(itemScale));
            p.setProperty("theme", String.valueOf(theme));
            p.store(w, "Bynks Essentials");
        } catch (IOException e) { e.printStackTrace(); }
    }
}
