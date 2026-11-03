package com.ruisu.guimod.hud;

import com.ruisu.guimod.RuisusGuiClient;
import net.minecraft.network.chat.Component;

import java.util.List;

/**
 * The text colours players can pick for a widget, in the order the colour buttons cycle through them.
 */
public final class TextColors {
	public record NamedColor(String key, int rgb) {
		public Component name() {
			return Component.translatable("screen." + RuisusGuiClient.MOD_ID + ".color." + key).withColor(rgb);
		}
	}

	public static final List<NamedColor> ALL = List.of(
			new NamedColor("white", 0xFFFFFF),
			new NamedColor("gray", 0xAAAAAA),
			new NamedColor("yellow", 0xFFFF55),
			new NamedColor("gold", 0xFFAA00),
			new NamedColor("green", 0x55FF55),
			new NamedColor("aqua", 0x55FFFF),
			new NamedColor("blue", 0x5555FF),
			new NamedColor("pink", 0xFF55FF),
			new NamedColor("red", 0xFF5555)
	);

	private TextColors() {
	}

	/** Position of the colour in {@link #ALL}, or -1 if it's not one of them. */
	public static int indexOf(int rgb) {
		for (int i = 0; i < ALL.size(); i++) {
			if (ALL.get(i).rgb() == rgb) {
				return i;
			}
		}
		return -1;
	}

	/** The colour's name, written in that colour. */
	public static Component name(int rgb) {
		int index = indexOf(rgb);
		return index >= 0
				? ALL.get(index).name()
				: Component.translatable("screen." + RuisusGuiClient.MOD_ID + ".color.custom").withColor(rgb);
	}

	/** The colour after this one, wrapping back to the first. */
	public static int next(int rgb) {
		return ALL.get((indexOf(rgb) + 1) % ALL.size()).rgb();
	}
}
