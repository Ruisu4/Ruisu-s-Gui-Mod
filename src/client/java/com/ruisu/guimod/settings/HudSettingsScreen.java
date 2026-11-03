package com.ruisu.guimod.settings;

import com.ruisu.guimod.HudEditScreen;
import com.ruisu.guimod.hud.HudLayout;
import com.ruisu.guimod.hud.HudWidget;
import com.ruisu.guimod.hud.HudWidgets;
import com.ruisu.guimod.hud.TextColors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

import java.util.List;

/**
 * The settings page Mod Menu opens. Laid out like vanilla's options screens: a section per widget with its
 * settings, a section for the hotbar key labels, and a button that opens the drag-and-drop layout editor.
 */
public class HudSettingsScreen extends OptionsSubScreen {
	private static final int MIN_SIZE = 50;
	private static final int MAX_SIZE = 400;
	private static final int SIZE_STEP = 10;
	private static final int OPACITY_STEP = 5;

	public HudSettingsScreen(Screen parent) {
		super(parent, Minecraft.getInstance().options, Component.translatable("screen.ruisusgui.settings"));
	}

	@Override
	protected void addOptions() {
		list.addBig(Button.builder(Component.translatable("screen.ruisusgui.edit_layout"),
						button -> minecraft.setScreenAndShow(new HudEditScreen(this)))
				.tooltip(Tooltip.create(Component.translatable("screen.ruisusgui.edit_layout.tooltip")))
				.build());

		for (HudWidget widget : HudWidgets.all()) {
			list.addHeader(widget.name());
			list.addSmall(shownButton(widget), sizeSlider(widget));
			if (widget.usesTextStyle()) {
				list.addSmall(textColorButton(widget), shadowButton(widget));
			}
			list.addSmall(backgroundSlider(widget), resetButton(widget));
		}

		list.addHeader(Component.translatable("screen.ruisusgui.section.hotbar_keys"));
		list.addSmall(List.of(hotbarKeysButton(), hotbarKeysLayerButton()));
	}

	@Override
	public void removed() {
		HudLayout.save();
		super.removed();
	}

	private static AbstractWidget shownButton(HudWidget widget) {
		return CycleButton.onOffBuilder(HudLayout.isEnabled(widget))
				.create(Component.translatable("screen.ruisusgui.option.shown"), (button, shown) -> HudLayout.setEnabled(widget, shown));
	}

	private static AbstractWidget sizeSlider(HudWidget widget) {
		return new StepSlider(Component.translatable("screen.ruisusgui.option.size"), MIN_SIZE, MAX_SIZE, SIZE_STEP,
				Math.round(HudLayout.scale(widget) * 100),
				HudSettingsScreen::percent,
				size -> HudLayout.setScale(widget, size / 100f));
	}

	private static AbstractWidget textColorButton(HudWidget widget) {
		List<Integer> colors = TextColors.ALL.stream().map(TextColors.NamedColor::rgb).toList();
		return CycleButton.builder(TextColors::name, HudLayout.textColor(widget))
				.withValues(colors)
				.create(Component.translatable("screen.ruisusgui.option.text_color"), (button, rgb) -> HudLayout.setTextColor(widget, rgb));
	}

	private static AbstractWidget shadowButton(HudWidget widget) {
		return CycleButton.onOffBuilder(HudLayout.textShadow(widget))
				.create(Component.translatable("screen.ruisusgui.option.shadow"), (button, shadow) -> HudLayout.setTextShadow(widget, shadow));
	}

	private static AbstractWidget backgroundSlider(HudWidget widget) {
		return new StepSlider(Component.translatable("screen.ruisusgui.option.background"), 0, 100, OPACITY_STEP,
				HudLayout.backgroundOpacity(widget),
				opacity -> opacity == 0 ? CommonComponents.OPTION_OFF : percent(opacity),
				opacity -> HudLayout.setBackgroundOpacity(widget, opacity));
	}

	private AbstractWidget resetButton(HudWidget widget) {
		return Button.builder(Component.translatable("screen.ruisusgui.reset_widget"), button -> {
			HudLayout.reset(widget);
			// Rebuild so every control shows the default again, keeping the list where it was scrolled to.
			double scroll = list.scrollAmount();
			rebuildWidgets();
			list.setScrollAmount(scroll);
		}).tooltip(Tooltip.create(Component.translatable("screen.ruisusgui.reset_widget.tooltip"))).build();
	}

	private static AbstractWidget hotbarKeysButton() {
		CycleButton<Boolean> button = CycleButton.onOffBuilder(HudLayout.showHotbarKeys())
				.create(Component.translatable("screen.ruisusgui.option.hotbar_keys"), (b, show) -> HudLayout.setShowHotbarKeys(show));
		button.setTooltip(Tooltip.create(Component.translatable("screen.ruisusgui.option.hotbar_keys.tooltip")));
		return button;
	}

	private static AbstractWidget hotbarKeysLayerButton() {
		CycleButton<Boolean> button = CycleButton.booleanBuilder(
						Component.translatable("screen.ruisusgui.option.hotbar_keys_layer.behind"),
						Component.translatable("screen.ruisusgui.option.hotbar_keys_layer.front"),
						HudLayout.hotbarKeysBehindItems())
				.create(Component.translatable("screen.ruisusgui.option.hotbar_keys_layer"), (b, behind) -> HudLayout.setHotbarKeysBehindItems(behind));
		button.setTooltip(Tooltip.create(Component.translatable("screen.ruisusgui.option.hotbar_keys_layer.tooltip")));
		return button;
	}

	private static Component percent(int value) {
		return Component.translatable("screen.ruisusgui.percent", value);
	}
}
