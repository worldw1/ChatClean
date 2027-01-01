package dev.worldw1.chatclean;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.world.item.*;

public final class ChatClean implements ClientModInitializer {
  private static final Config C = new Config("seconds", "0", "timestamps", "1", "stack", "1");

  public static int num(String key, int fallback) {
    return switch (key) {
      case "seconds" -> C.number(key, fallback, 0, 1);
      case "timestamps" -> C.number(key, fallback, 0, 1);
      case "stack" -> C.number(key, fallback, 0, 1);
      default -> fallback;
    };
  }

  public void onInitializeClient() {}
}
