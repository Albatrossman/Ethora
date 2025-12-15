plugins {
    id("ethora.kotlin.jvm")
}

dependencies {
    implementation(libs.jetbrains.kotlinx.coroutines.core)
    implementation(libs.jetbrains.kotlinx.serialization.json)

    implementation(libs.ktor.client.core)
}