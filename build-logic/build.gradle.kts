plugins {
    `kotlin-dsl`
}

group = "com.ethora.buildlogic"

repositories {
    google()
    mavenCentral()
    gradlePluginPortal()
}

dependencies {
    compileOnly(libs.android.gradle.plugin)
    compileOnly(libs.jetbrains.kotlin.gradle.plugin)
    compileOnly(libs.google.devtools.ksp.gradle.plugin)
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "ethora.android.application"
            implementationClass = "com.ethora.buildlogic.AndroidApplicationPlugin"
        }
        register("androidLibrary") {
            id = "ethora.android.library"
            implementationClass = "com.ethora.buildlogic.AndroidLibraryPlugin"
        }
        register("androidCompose") {
            id = "ethora.android.compose"
            implementationClass = "com.ethora.buildlogic.AndroidComposePlugin"
        }
        register("androidHilt") {
            id = "ethora.android.hilt"
            implementationClass = "com.ethora.buildlogic.AndroidHiltPlugin"
        }
        register("androidFeature") {
            id = "ethora.android.feature"
            implementationClass = "com.ethora.buildlogic.AndroidFeaturePlugin"
        }
        register("kotlinJvm") {
            id = "ethora.kotlin.jvm"
            implementationClass = "com.ethora.buildlogic.KotlinJvmPlugin"
        }
        register("kotlinSerialization") {
            id = "ethora.kotlin.serialization"
            implementationClass = "com.ethora.buildlogic.SerializationPlugin"
        }
    }
}