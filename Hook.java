package dev.worldw1.chatclean.mixin;

import dev.worldw1.chatclean.ChatClean;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(net.minecraft.client.gui.components.ChatComponent.class)
public abstract class Hook {
  @Shadow @Final private java.util.List<GuiMessage> allMessages;

  @Shadow
  private void refreshTrimmedMessages() {
    throw new AssertionError();
  }

  @Unique private Component cleanLast, cleanOriginal;
  @Unique private int cleanCount;

  @ModifyVariable(
      method =
          "addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0)
  private Component clean(
      Component text,
      Component input,
      net.minecraft.network.chat.MessageSignature signature,
      GuiMessageTag tag) {
    if (signature == null
        && ChatClean.num("stack", 1) > 0
        && !allMessages.isEmpty()
        && allMessages.get(0).content() == cleanLast
        && text.equals(cleanOriginal)) {
      allMessages.remove(0);
      refreshTrimmedMessages();
      cleanCount++;
    } else cleanCount = 1;
    cleanOriginal = signature == null ? text : null;
    String prefix =
        ChatClean.num("timestamps", 1) > 0
            ? "["
                + java.time.LocalTime.now()
                    .format(java.time.format.DateTimeFormatter.ofPattern(ChatClean.num("seconds",0)==1?"HH:mm:ss":"HH:mm"))
                + "] "
            : "";
    return cleanLast =
        Component.literal(prefix).append(text).append(cleanCount > 1 ? " ×" + cleanCount : "");
  }
}
