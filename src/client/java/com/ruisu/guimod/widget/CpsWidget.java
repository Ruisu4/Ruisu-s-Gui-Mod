package com.ruisu.guimod.widget;

import com.ruisu.guimod.hud.ClickTracker;
import com.ruisu.guimod.hud.TextHudWidget;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;

/**
 * Shows clicks per second for the attack and use keys, e.g. "8 | 2 CPS".
 */
public class CpsWidget extends TextHudWidget {
	public CpsWidget() {
		super("cps", 0.0, 0.22);
	}

	@Override
	protected Component text() {
		return label(ClickTracker.attackCps(), ClickTracker.useCps());
	}

	@Override
	protected int textWidth(Font font, Component text) {
		// At least as wide as two-digit counts, so the box doesn't twitch while clicking.
		return Math.max(font.width(text), font.width(label(88, 88)));
	}

	private static Component label(int attack, int use) {
		return Component.translatable("hud.ruisusgui.cps.text", attack, use);
	}
}
