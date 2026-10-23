plugins {
	id("net.fabricmc.fabric-loom") version "1.17-SNAPSHOT"
	// Kotlin 2.3.0 正式支持 Java 25
	id("org.jetbrains.kotlin.jvm") version "2.3.0"
}

version = "0.1.1-beta"
group = "com.dreamlidrays233"

repositories {
	maven { url = uri("https://maven.aliyun.com/repository/public") }
	maven { url = uri("https://maven.aliyun.com/repository/gradle-plugin") }
	mavenCentral()
	maven { url = uri("https://maven.fabricmc.net/") }
}

dependencies {
	minecraft("com.mojang:minecraft:26.3")

	implementation("net.fabricmc:fabric-loader:0.16.10")
	implementation("net.fabricmc.fabric-api:fabric-api:0.161.0+26.3")
	// 关键修正：使用真实存在的 Kotlin 2.3.0 语言包版本
	implementation("net.fabricmc:fabric-language-kotlin:1.13.8+kotlin.2.3.0")
}

// 明确使用 Java 25 工具链
kotlin {
	jvmToolchain(25)
}

loom {
	splitEnvironmentSourceSets()
	mods {
		register("can-normal-survival-peaceful-e") {
			sourceSet(sourceSets["main"])
			sourceSet(sourceSets["client"])
		}
	}
}

tasks.withType<Jar> {
	archiveFileName.set("cnsp-e+${project.version}.jar")
}