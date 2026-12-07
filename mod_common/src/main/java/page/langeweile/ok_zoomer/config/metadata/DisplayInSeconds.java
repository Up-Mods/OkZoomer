package page.langeweile.ok_zoomer.config.metadata;

import org.quiltmc.config.api.annotations.ConfigFieldAnnotationProcessor;
import org.quiltmc.config.api.metadata.MetadataContainerBuilder;
import org.quiltmc.config.api.metadata.MetadataType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Optional;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface DisplayInSeconds {
	MetadataType<Boolean, Builder> TYPE = MetadataType.create(Optional::empty, Builder::new);

	final class Processor implements ConfigFieldAnnotationProcessor<DisplayInSeconds> {
		@Override
		public void process(DisplayInSeconds annotation, MetadataContainerBuilder<?> builder) {
			builder.metadata(TYPE, Builder::displayInSeconds);
		}
	}

	final class Builder implements MetadataType.Builder<Boolean> {
		private boolean displayInSeconds = false;

		public void displayInSeconds() {
			this.displayInSeconds = true;
		}

		@Override
		public Boolean build() {
			return this.displayInSeconds;
		}
	}
}
