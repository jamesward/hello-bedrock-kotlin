plugins {
    kotlin("multiplatform") version "2.2.21"
}

kotlin {
    jvmToolchain(21)

    jvm {
        @OptIn(org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi::class)
        mainRun {
            mainClass = "MainKt"
        }
    }

    sourceSets {
        jvmMain {
            dependencies {
                implementation("aws.sdk.kotlin:bedrockruntime:1.5.70")
                runtimeOnly("org.slf4j:slf4j-simple:2.0.13")
            }
        }
    }
}
