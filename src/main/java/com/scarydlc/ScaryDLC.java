package com.scarydlc;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ScaryDLC implements ClientModInitializer {
    public static final String MOD_ID = "scarydlc";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    
    public static boolean isSprintEnabled = true;
    private static KeyBinding menuKey;

    @Override
    public void onInitializeClient() {
        LOGGER.info("ScaryDLC загружен!");

        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.scarydlc.menu",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            "category.scarydlc"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (isSprintEnabled && client.player != null) {
                if (client.options.forwardKey.isPressed() && !client.player.isSneaking() && !client.player.isUsingItem()) {
                    client.player.setSprinting(true);
                }
            }

            while (menuKey.wasPressed()) {
                client.setScreen(new ClickGUI());
            }
        });
    }

    public static class ClickGUI extends Screen {
        public ClickGUI() {
            super(Text.literal("ScaryDLC"));
        }

        @Override
        public void render(DrawContext context, int mouseX, int mouseY, float delta) {
            this.renderBackground(context, mouseX, mouseY, delta);
            
            context.fill(40, 40, 290, 190, 0xCC1A1A1A);
            context.fill(40, 40, 290, 42, 0xFF00FF);
            context.drawTextWithShadow(this.textRenderer, "§l§cScaryDLC §7| §fNew Era", 50, 50, 0xFFFFFF);

            int color = isSprintEnabled ? 0x55FF55 : 0xAAAAAA;
            context.drawTextWithShadow(this.textRenderer, "Sprint", 60, 80, color);

            super.render(context, mouseX, mouseY, delta);
        }

        @Override
        public boolean mouseClicked(double mouseX, double mouseY, int button) {
            if (mouseX >= 60 && mouseX <= 100 && mouseY >= 80 && mouseY <= 90) {
                if (button == 0) {
                    isSprintEnabled = !isSprintEnabled;
                }
                return true;
            }
            return super.mouseClicked(mouseX, mouseY, button);
        }

        @Override
        public boolean shouldPause() {
            return false;
        }
    }
}
