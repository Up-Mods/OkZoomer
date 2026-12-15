package page.langeweile.ok_zoomer.config;

import org.quiltmc.config.api.ReflectiveConfig;
import org.quiltmc.config.api.annotations.Comment;
import org.quiltmc.config.api.annotations.FloatRange;
import org.quiltmc.config.api.annotations.IntegerRange;
import org.quiltmc.config.api.annotations.SerializedNameConvention;
import org.quiltmc.config.api.metadata.NamingSchemes;
import org.quiltmc.config.api.values.TrackedValue;
import page.langeweile.ok_zoomer.config.ConfigEnums.*;
import page.langeweile.ok_zoomer.config.metadata.RangeSubset;
import page.langeweile.ok_zoomer.config.metadata.WidgetSize;
import page.langeweile.ok_zoomer.config.metadata.WidgetSize.Size;

@SerializedNameConvention(NamingSchemes.SNAKE_CASE)
public class OkZoomerConfig extends ReflectiveConfig {
	@Comment("Options affecting the transitions between zooming in and zooming out.")
	public final ZoomTransitionConfig zoomTransition = new ZoomTransitionConfig();

	@Comment("Options affecting the visual aspects of zooming.")
	public final AppearanceConfig appearance = new AppearanceConfig();

	@Comment("Options affecting the way zooming is controlled.")
	public final ControlsConfig controls = new ControlsConfig();

	@Comment("Options affecting the Zoom Scrolling feature.")
	public final ZoomScrollingConfig zoomScrolling = new ZoomScrollingConfig();

	@Comment("Technical options that don't fit elsewhere.")
	public final TweaksConfig tweaks = new TweaksConfig();

	public static final class ZoomTransitionConfig extends Section {
		@WidgetSize(Size.HALF)
		@Comment("""
			"INSTANT": The zoom will abruptly transition between its off and on states.
			"LINEAR": The zoom will linearly transition between its off and on states.
			"SMOOTH": The zoom will smoothly transition between its off and on states using the game's smooth curve.
			"SINE": The zoom will smoothly transition between its off and on states using a sine curve.
			"BALANCED": The zoom will smoothly transition between its off and on states using cubic interpolation, balancing between linearity and smoothness.
			"SPRING": The zoom will bouncily transition between its off and on states. Avoid using it too often!
			""")
		public final TrackedValue<ZoomTransitionModes> startTransition = this.value(ZoomTransitionModes.SMOOTH);

		@WidgetSize(Size.HALF)
		@Comment("""
			"INSTANT": The zoom will abruptly transition between its on and off states.
			"LINEAR": The zoom will linearly transition between its on and off states.
			"SMOOTH": The zoom will smoothly transition between its on and off states using the game's smooth curve.
			"SINE": The zoom will smoothly transition between its on and off states using a sine curve.
			"BALANCED": The zoom will smoothly transition between its on and off states using cubic interpolation, balancing between linearity and smoothness.
			"SPRING": The zoom will bouncily transition between its on and off states. Avoid using it too often!
			""")
		public final TrackedValue<ZoomTransitionModes> endTransition = this.value(ZoomTransitionModes.SMOOTH);

		@WidgetSize(Size.HALF)
		@Comment("Controls how long the end transition should last for. 20 ticks is equal to 1 second.")
		@IntegerRange(min = 0, max = Integer.MAX_VALUE)
		@RangeSubset(min = 0, max = 100)
		public final TrackedValue<Integer> startTransitionTicks = this.value(8);

		@WidgetSize(Size.HALF)
		@Comment("Controls how long the start transition should last for. 20 ticks is equal to 1 second.")
		@IntegerRange(min = 0, max = Integer.MAX_VALUE)
		@RangeSubset(min = 0, max = 100)
		public final TrackedValue<Integer> endTransitionTicks = this.value(8);

		@WidgetSize(Size.HALF)
		@Comment("Inverts the start transition's curve.")
		public final TrackedValue<Boolean> invertStartTransition = this.value(false);

		@WidgetSize(Size.HALF)
		@Comment("Inverts the end transition's curve.")
		public final TrackedValue<Boolean> invertEndTransition = this.value(false);
	}

	public static final class AppearanceConfig extends Section {
		@WidgetSize(Size.HALF)
		@Comment("Retains the interface when zooming.")
		public final TrackedValue<Boolean> persistentInterface = this.value(false);

		@WidgetSize(Size.HALF)
		@Comment("Hides the crosshair while zooming.")
		public final TrackedValue<Boolean> hideCrosshair = this.value(true);

		@WidgetSize(Size.HALF)
		@Comment("Divides the amount of view bobbing with the zoom divisor while zooming.")
		public final TrackedValue<Boolean> reduceViewBobbing = this.value(true);

		@WidgetSize(Size.HALF)
		@Comment("Zooms the hand when zooming.")
		public final TrackedValue<Boolean> zoomHands = this.value(true);

		@WidgetSize(Size.HALF)
		@Comment("""
			"OFF": Disables the zoom overlay.
			"VIGNETTE": Uses a vignette as the zoom overlay. The vignette texture can be found at assets/ok_zoomer/textures/misc/zoom_overlay.png
			"SPYGLASS": Uses the spyglass overlay as the zoom overlay.
			""")
		public final TrackedValue<ZoomOverlays> zoomOverlay = this.value(ZoomOverlays.OFF);

		@WidgetSize(Size.HALF)
		@Comment("Improves performance by making the game render less of the world while zoomed in.")
		public final TrackedValue<Boolean> smartOcclusion = this.value(true);

		@WidgetSize(Size.HALF)
		@Comment("Expands the entity distance while zooming in, allowing creatures and certain blocks to be seen from afar.")
		public final TrackedValue<Boolean> seeDistantEntities = this.value(true);
	}

	public static final class ControlsConfig extends Section {
		@WidgetSize(Size.HALF)
		@Comment("Uses the game's cinematic camera while zooming.")
		public final TrackedValue<Boolean> cinematicCamera = this.value(false);

		@WidgetSize(Size.HALF)
		@Comment("Changes the speed of the cinematic camera.")
		@FloatRange(min = Float.MIN_NORMAL, max = 32.0F)
		@RangeSubset(min = 1, max = 16)
		public final TrackedValue<Float> cinematicCameraSpeed = this.value(1.0F);

		@WidgetSize(Size.HALF)
		@Comment("Reduces the mouse sensitivity proportionally to how far the zoom is.")
		public final TrackedValue<Boolean> reduceSensitivity = this.value(true);

		@WidgetSize(Size.HALF)
		@Comment("The scale of the mouse sensitivity used during zoom.")
		@FloatRange(min = Float.MIN_NORMAL, max = 16.0F)
		@RangeSubset(min = 1, max = 8)
		public final TrackedValue<Float> sensitivityScale = this.value(1.0F);

		@WidgetSize(Size.HALF)
		@Comment("""
			"HOLD": The zoom will require the zoom key to be held.
			"TOGGLE": The zoom will be toggled by the zoom key.
			"PERSISTENT": The zoom will always be enabled, with the zoom key being used for zoom scrolling.
			""")
		public final TrackedValue<ZoomModes> zoomMode = this.value(ZoomModes.HOLD);

		@WidgetSize(Size.HALF)
		@Comment("Adds the spyglass's sounds effects on alternating zoom.")
		public final TrackedValue<Boolean> spyglassSounds = this.value(false);

		@WidgetSize(Size.HALF)
		@Comment("Adds zoom manipulation keys along with the zoom key. A game restart will be required in order to apply the changes.")
		public final TrackedValue<Boolean> extraKeyBinds = this.value(true);

		@WidgetSize(Size.HALF)
		@Comment("""
			"OFF": Zooming won't require a spyglass and won't replace its zoom.
			"REQUIRE_ITEM": Zooming will require a spyglass in order to work. This option is configurable through the ok_zoomer:zoom_dependencies item tag.
			"REPLACE_ZOOM": Zooming will replace the spyglass zoom but it won't require one in order to work.
			"BOTH": Zooming will act as a complete replacement of the spyglass zoom, requiring one to work and replacing its zoom as well.
			""")
		public final TrackedValue<SpyglassModes> spyglassMode = this.value(SpyglassModes.OFF);
	}

	public static final class ZoomScrollingConfig extends Section {
		@WidgetSize(Size.HALF)
		@Comment("Allows to increase or decrease the zoom by scrolling with the mouse wheel.")
		public final TrackedValue<Boolean> zoomScrolling = this.value(true);

		@WidgetSize(Size.HALF)
		@Comment("Allows for resetting the zoom with the middle mouse button.")
		public final TrackedValue<Boolean> resetZoomWithMouse = this.value(true);

		@WidgetSize(Size.HALF)
		@Comment("Adds sound effects on zoom scrolling.")
		public final TrackedValue<Boolean> scrollSounds = this.value(false);

		@WidgetSize(Size.HALF)
		@Comment("If enabled, the current scroll step is forgotten once zooming is finished.")
		public final TrackedValue<Boolean> forgetScrollStep = this.value(true);

		@WidgetSize(Size.HALF)
		@Comment("""
			"INSTANT": The zoom will abruptly transition between each increment.
			"LINEAR": The zoom will linearly transition between each increment.
			"SMOOTH": The zoom will smoothly transition between each increment using the game's smooth curve.
			"SINE": The zoom will smoothly transition between each increment using a sine curve.
			"BALANCED": The zoom will smoothly transition between each increment using cubic interpolation, balancing between linearity and smoothness.
			"SPRING": The zoom will bouncily transition between each increment. Avoid using it too often!
			""")
		public final TrackedValue<ZoomTransitionModes> transition = this.value(ZoomTransitionModes.SMOOTH);

		@WidgetSize(Size.HALF)
		@Comment("Controls how long should the transition last for. 20 ticks is equal to 1 second.")
		@IntegerRange(min = 0, max = Integer.MAX_VALUE)
		@RangeSubset(min = 0, max = 100)
		public final TrackedValue<Integer> transitionTicks = this.value(8);

		@WidgetSize(Size.HALF)
		@Comment("Determines the number to be used on the exponential curve. If unsure, keep this value at 2.")
		@IntegerRange(min = 2, max = Integer.MAX_VALUE)
		@RangeSubset(min = 2, max = 10)
		public final TrackedValue<Integer> scrollBase = this.value(2);

		@WidgetSize(Size.HALF)
		@Comment("Determines the resolution of zoom scrolling. This will effectively multiply the amount of scroll steps.")
		@IntegerRange(min = 1, max = Integer.MAX_VALUE)
		@RangeSubset(min = 1, max = 20)
		public final TrackedValue<Integer> scrollResolution = this.value(5);

		@WidgetSize(Size.HALF)
		@Comment("The default scroll step to use on zooming in.")
		@IntegerRange(min = 0, max = Integer.MAX_VALUE)
		@RangeSubset(min = 0, max = 100)
		public final TrackedValue<Integer> defaultScrollStep = this.value(10);

		@WidgetSize(Size.HALF)
		@Comment("The maximum amount of scroll steps that the zoom may reach.")
		@IntegerRange(min = 0, max = Integer.MAX_VALUE)
		@RangeSubset(min = 0, max = 100)
		public final TrackedValue<Integer> scrollStepLimit = this.value(30);
	}

	public static final class TweaksConfig extends Section  {
		@WidgetSize(Size.HALF)
		@Comment("Uses sliders for numeric options instead of number inputs, trading number range for ease of configuration.")
		public final TrackedValue<Boolean> numericSliders = this.value(true);

		@WidgetSize(Size.HALF)
		@Comment("Persists the closed captions even if Persistent Interface is disabled.")
		public final TrackedValue<Boolean> persistentCaptions = this.value(true);

		@WidgetSize(Size.HALF)
		@Comment("Displays debug information for exponential zoom scrolling. Currently it may help with configuring the zoom scrolling.")
		public final TrackedValue<Boolean> debugScrolling = this.value(false);

		// TODO - Disable it upon stable release!
		@WidgetSize(Size.HALF)
		@Comment("Prints a random owo in the console when the game starts.")
		public final TrackedValue<Boolean> printOwoOnStart = this.value(true);

		@WidgetSize(Size.FULL)
		@Comment("If enabled, the \"Save Toolbar Activator\" keybind will be unbound if there's a conflict with the zoom key. This option is ignored on NeoForge.")
		public final TrackedValue<Boolean> unbindConflictingKey = this.value(true);
	}

	// TODO - What if we had a secret Debug section?
}
