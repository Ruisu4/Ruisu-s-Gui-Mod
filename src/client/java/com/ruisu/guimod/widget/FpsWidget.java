package com.ruisu.guimod.widget;

import com.ruisu.guimod.hud.TextHudWidget;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;

/**
 * Shows frames per second, e.g. "144 FPS".
 */
public class FpsWidget extends TextHudWidget {
	public FpsWidget() {
		super("fps", 0.0, 0.15);
	}

	@Override
	protected Component text() {
		return label(Minecraft.getInstance().getFps());
	}

	@Override
	protected int textWidth(Font font, Component text) {
		// At least as wide as a three-digit count, so the box doesn't twitch as the number changes.
		return Math.max(font.width(text), font.width(label(999)));
	}

	private static Component label(int fps) {
		return Component.translatable("hud.ruisusgui.fps.text", fps);
	}
}
