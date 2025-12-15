plugins {
    id("ethora.kotlin.jvm")
    id("ethora.kotlin.serialization")
}

dependencies {
    implementation(project(path = ":common"))

    implementation(libs.jetbrains.kotlinx.coroutines.core)
    implementation(libs.jetbrains.kotlinx.serialization.json)

    implementation(libs.javax.inject)
}