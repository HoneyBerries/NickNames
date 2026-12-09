plugins {
	java
	alias(libs.plugins.shadow)
	alias(libs.plugins.run.paper)
}

group = providers.gradleProperty("maven_group").get()
version = providers.gradleProperty("plugin_version").get()

java.toolchain.languageVersion = JavaLanguageVersion.of(25)

repositories {
	maven {
		name = "papermc"
		url = uri("https://repo.papermc.io/repository/maven-public/")
	}
	mavenCentral()
}

dependencies {
	// Provided by the Paper server at runtime, so it is not bundled.
	compileOnly(libs.paper.api)

	// Bundled into the jar by shadow. Loaded through java.sql.DriverManager.
	implementation(libs.sqlite.jdbc)
}

tasks.withType<JavaCompile>().configureEach {
	options.release = 25
	options.encoding = "UTF-8"
}

tasks.processResources {
	inputs.property("version", version)

	// Replaces ${version} in plugin.yml with the plugin version.
	filesMatching("plugin.yml") {
		expand("version" to version)
	}
}

tasks.runServer {
	minecraftVersion("26.3")
}

tasks.shadowJar {
	archiveClassifier.set("")
	filesMatching("META-INF/services/**") {
		duplicatesStrategy = DuplicatesStrategy.INCLUDE
	}
	mergeServiceFiles()
	exclude("META-INF/*.SF", "META-INF/*.DSA", "META-INF/*.RSA", "module-info.class")
	// No relocation and no minimization: the sqlite-jdbc native library is bound to org.sqlite class names.
}

tasks.jar {
	enabled = false
}

tasks.assemble {
	dependsOn(tasks.shadowJar)
}
