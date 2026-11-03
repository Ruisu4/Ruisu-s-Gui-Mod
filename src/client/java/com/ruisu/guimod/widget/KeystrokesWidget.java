package com.ruisu.guimod.widget;

import com.ruisu.guimod.hud.ClickTracker;
import com.ruisu.guimod.hud.HudWidget;
import com.ruisu.guimod.hud.WidgetStyle;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

/**
 * Shows movement keys, mouse buttons and jump, lighting each one up while it's held:
 * <pre>
 *        [ W ]
 *  [ A ] [ S ] [ D ]
 *  [  LMB  ] [  RMB  ]
 *  [      ----       ]
 * </pre>
 * Keys show whatever they're bound to, so other layouts (e.g. ZQSD) display correctly.
 * The mouse buttons also show clicks per second.
 */
public class KeystrokesWidget extends HudWidget {
	private static final int KEY_SIZE = 22;
	private static final int GAP = 2;
	private static final int WIDTH = KEY_SIZE * 3 + GAP * 2;
	private static final int MOUSE_WIDTH = (WIDTH - GAP) / 2;
	private static final int SPACE_HEIGHT = 12;
	private static final int HEIGHT = (KEY_SIZE + GAP) * 3 + SPACE_HEIGHT;

	/** Pressed keys are filled with the text colour at this opacity, with dark text on top. */
	private static final int PRESSED_ALPHA = 0xD0;
	private static final int PRESSED_TEXT = 0xFF000000;

	public KeystrokesWidget() {
		super("keystrokes", 0.0, 0.32);
	}

	@Override
	protected int padding() {
		return 0;
	}

	@Override
	protected boolean drawsOwnBackground() {
		return true;
	}

	@Override
	protected int contentWidth(Font font, boolean editing) {
		return WIDTH;
	}

	@Override
	protected int contentHeight(Font font, boolean editing) {
		return HEIGHT;
	}

	@Override
	protected void drawContent(GuiGraphicsExtractor graphics, Font font, boolean editing, WidgetStyle style) {
		Options options = Minecraft.getInstance().options;
		int row = KEY_SIZE + GAP;

		drawKey(graphics, font, style, options.keyUp, row, 0);
		drawKey(graphics, font, style, options.keyLeft, 0, row);
		drawKey(graphics, font, style, options.keyDown, row, row);
		drawKey(graphics, font, style, options.keyRight, row * 2, row);

		drawMouseButton(graphics, font, style, options.keyAttack, Component.translatable("hud.ruisusgui.keystrokes.lmb"),
				ClickTracker.attackCps(), 0, row * 2);
		drawMouseButton(graphics, font, style, options.keyUse, Component.translatable("hud.ruisusgui.keystrokes.rmb"),
				ClickTracker.useCps(), MOUSE_WIDTH + GAP, row * 2);

		drawSpace(graphics, style, options.keyJump.isDown(), row * 3);
	}

	private static void drawKey(GuiGraphicsExtractor graphics, Font font, WidgetStyle style, KeyMapping key, int x, int y) {
		boolean down = key.isDown();
		drawBox(graphics, style, down, x, y, KEY_SIZE, KEY_SIZE);

		String label = font.plainSubstrByWidth(key.getTranslatedKeyMessage().getString(), KEY_SIZE - 4);
		drawCentered(graphics, font, style, down, label, x, y + (KEY_SIZE - 8) / 2, KEY_SIZE);
	}

	private static void drawMouseButton(GuiGraphicsExtractor graphics, Font font, WidgetStyle style, KeyMapping key,
										Component name, int cps, int x, int y) {
		boolean down = key.isDown();
		drawBox(graphics, style, down, x, y, MOUSE_WIDTH, KEY_SIZE);

		drawCentered(graphics, font, style, down, name.getString(), x, y + 3, MOUSE_WIDTH);
		String cpsText = Component.translatable("hud.ruisusgui.keystrokes.cps", cps).getString();
		drawCentered(graphics, font, style, down, cpsText, x, y + 12, MOUSE_WIDTH);
	}

	/** The jump key, drawn as a wide bar with a line across it like a space bar. */
	private static void drawSpace(GuiGraphicsExtractor graphics, WidgetStyle style, boolean down, int y) {
		drawBox(graphics, style, down, 0, y, WIDTH, SPACE_HEIGHT);

		int lineY = y + SPACE_HEIGHT / 2;
		int lineColor = down ? PRESSED_TEXT : style.textColor();
		graphics.fill(WIDTH / 4, lineY, WIDTH * 3 / 4, lineY + 1, lineColor);
	}

	private static void drawBox(GuiGraphicsExtractor graphics, WidgetStyle style, boolean down, int x, int y, int width, int height) {
		if (down) {
			int pressed = (PRESSED_ALPHA << 24) | (style.textColor() & 0xFFFFFF);
			graphics.fill(x, y, x + width, y + height, pressed);
		} else if (style.hasBackground()) {
			graphics.fill(x, y, x + width, y + height, style.backgroundColor());
		}
	}

	private static void drawCentered(GuiGraphicsExtractor graphics, Font font, WidgetStyle style, boolean down,
									 String text, int x, int y, int width) {
		int color = down ? PRESSED_TEXT : style.textColor();
		boolean shadow = !down && style.textShadow();
		graphics.text(font, text, x + (width - font.width(text) + 1) / 2, y, color, shadow);
	}
}
