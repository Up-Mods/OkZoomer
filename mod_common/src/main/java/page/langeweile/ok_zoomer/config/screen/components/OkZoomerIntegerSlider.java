package page.langeweile.ok_zoomer.config.screen.components;

import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.Mth;
import org.quiltmc.config.api.values.TrackedValue;
import page.langeweile.ok_zoomer.config.metadata.DisplayInSeconds;
import page.langeweile.ok_zoomer.config.metadata.RangeSubset;

import java.util.function.Consumer;

public class OkZoomerIntegerSlider extends AbstractSliderButton {
	private final Component optionText;
	private final int minValue;
	private final int maxValue;
	private final Consumer<Integer> responder;
	private final boolean displayInSeconds;
	private float internalValue;

	public OkZoomerIntegerSlider(TrackedValue<Integer> trackedValue, Component optionText, int x, int y, int width, int height, int value, Consumer<Integer> responder) {
		super(x, y, width, height, CommonComponents.optionNameValue(
			optionText,
			Component.literal(String.valueOf(value))
		), 0.0);
		this.optionText = optionText;
		this.responder = responder;
		this.displayInSeconds = trackedValue.hasMetadata(DisplayInSeconds.TYPE) && trackedValue.metadata(DisplayInSeconds.TYPE);
		this.internalValue = this.displayInSeconds ? (value * 10.0F / 200.0F) : value;

		int minValue = 0;
		int maxValue = 100;

		if (trackedValue.hasMetadata(RangeSubset.TYPE)) {
			var range = trackedValue.metadata(RangeSubset.TYPE);
			minValue = range.min();
			maxValue = range.max();
		}

		this.minValue = minValue;
		this.maxValue = maxValue;

		this.value = (double) Math.clamp(value, minValue, maxValue) / (maxValue - minValue);
		this.updateMessage();
	}

	// FIXME - Determine whether a custom narrator message is needed here
	@Override
	protected void updateMessage() {
		this.message = CommonComponents.optionNameValue(
			optionText,
			this.displayInSeconds
				? Component.translatable("config.ok_zoomer.seconds", String.format("%.2f", this.internalValue))
				: Component.literal(Float.toString(this.internalValue))
		);
	}

	@Override
	protected void applyValue() {
		int value = Mth.floor(Mth.lerp(Math.clamp(this.value, 0.0, 1.0), this.minValue, this.maxValue));
		this.responder.accept(value);
		this.internalValue = this.displayInSeconds ? value / 20.0F : value;
	}
}
