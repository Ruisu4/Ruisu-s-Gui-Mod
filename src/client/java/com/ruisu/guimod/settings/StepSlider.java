package com.ruisu.guimod.settings;

import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.util.Mth;

import java.util.function.IntConsumer;
import java.util.function.IntFunction;

/**
 * A vanilla-style slider over whole numbers from {@code min} to {@code max} in steps of {@code step},
 * e.g. 50% to 400% in steps of 10. Shows "Label: value" like the options screens do.
 */
public class StepSlider extends AbstractSliderButton {
	private final Component label;
	private final int min;
	private final int max;
	private final int step;
	private final IntFunction<Component> valueText;
	private final IntConsumer onChange;

	public StepSlider(Component label, int min, int max, int step, int initial,
					  IntFunction<Component> valueText, IntConsumer onChange) {
		super(0, 0, 150, 20, CommonComponents.EMPTY, toSliderValue(initial, min, max));
		this.label = label;
		this.min = min;
		this.max = max;
		this.step = step;
		this.valueText = valueText;
		this.onChange = onChange;
		updateMessage();
	}

	private static double toSliderValue(int value, int min, int max) {
		return Mth.clamp((double) (value - min) / (max - min), 0.0, 1.0);
	}

	/** The slider's current value, rounded to the nearest step. */
	public int intValue() {
		int raw = (int) Math.round(min + value * (max - min));
		return Mth.clamp(Math.round((float) (raw - min) / step) * step + min, min, max);
	}

	@Override
	protected void updateMessage() {
		setMessage(CommonComponents.optionNameValue(label, valueText.apply(intValue())));
	}

	@Override
	protected void applyValue() {
		onChange.accept(intValue());
	}
}
