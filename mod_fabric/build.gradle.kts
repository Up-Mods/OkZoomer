plugins {
	id("mod_conventions_loader")
	alias(libs.plugins.fabric.loom)
}

repositories {
	maven("https://maven.terraformersmc.com/releases")
}

base.archivesName = "ok_zoomer-fabric"

java {
	withSourcesJar()

	toolchain {
		languageVersion.set(JavaLanguageVersion.of(25))
	}
}

dependencies {
	minecraft(libs.minecraft)
	implementation(libs.fabric.loader)

	implementation(libs.fabric.api)

	compileOnly(libs.modmenu)
	localRuntime(libs.modmenu)

	implementation(libs.wrench.wrapper.api.fabric)

	include(libs.bundles.wrench.wrapper.fabric)
}

loom {
	mods {
		register("ok_zoomer") {
			sourceSet("main")
		}
	}

	runs {
		named("client") {
			client()
			displayName = "Fabric Client"
			generateRunConfig = true
			runDirectory = projectDir.resolve("run")
		}
	}
}
