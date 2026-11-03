package com.ruisu.guimod.hud;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Util;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Counts presses of the attack and use keys over the last second, for clicks-per-second widgets.
 * Fed by {@code KeyMappingMixin}, which only sees presses made in game (not in menus).
 */
public final class ClickTracker {
	private static final long WINDOW_MILLIS = 1000;

	private static final Deque<Long> ATTACK = new ArrayDeque<>();
	private static final Deque<Long> USE = new ArrayDeque<>();

	private ClickTracker() {
	}

	/** Called whenever a bound key or mouse button is pressed in game. */
	public static void onPress(InputConstants.Key key) {
		Minecraft mc = Minecraft.getInstance();
		long now = Util.getMillis();
		if (key.equals(KeyMappingHelper.getBoundKeyOf(mc.options.keyAttack))) {
			ATTACK.addLast(now);
		}
		if (key.equals(KeyMappingHelper.getBoundKeyOf(mc.options.keyUse))) {
			USE.addLast(now);
		}
	}

	/** Attack presses (usually left clicks) in the last second. */
	public static int attackCps() {
		return count(ATTACK);
	}

	/** Use presses (usually right clicks) in the last second. */
	public static int useCps() {
		return count(USE);
	}

	private static int count(Deque<Long> presses) {
		long cutoff = Util.getMillis() - WINDOW_MILLIS;
		while (!presses.isEmpty() && presses.peekFirst() < cutoff) {
			presses.removeFirst();
		}
		return presses.size();
	}
}
