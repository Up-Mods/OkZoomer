plugins {
	id("mod_conventions_loader")
	alias(libs.plugins.fabric.loom)
}

base.archivesName = "ok_zoomer-neo"

java {
	withSourcesJar()

	toolchain {
		languageVersion.set(JavaLanguageVersion.of(25))
	}
}

repositories {
	exclusiveContent {
		forRepository {
			maven("https://maven.neoforged.net/releases")
		}
		filter {
			includeGroupAndSubgroups("net.minecraftforge")
			includeGroupAndSubgroups("net.neoforged")
		}
	}
}

loom {
	mods {
		register("ok_zoomer") {
			sourceSet("main")
		}
	}
}

tasks.jar {
	from()
}

dependencies {
	minecraft(libs.minecraft)
	implementation(libs.neoforge)
	implementation(libs.fancymodloader)

	implementation(libs.wrench.wrapper.api.neoforge)

	compileOnly(libs.sodium.neoforge)

	include(libs.wrench.wrapper.api.neoforge)
}
