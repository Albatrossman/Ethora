plugins {
    id("ethora.android.library")
    id("ethora.android.compose")
    id("ethora.kotlin.serialization")
}

android {
    namespace = "com.ethora.ui"
}

dependencies {
    implementation(project(path = ":common"))
    implementation(project(path = ":core:domain"))

    implementation(libs.jetbrains.kotlinx.serialization.json)

    implementation(libs.google.zxing.core)

    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.biometric)

    api(libs.androidx.navigation.compose)
    api(libs.androidx.hilt.navigation.compose)

    api(platform(libs.androidx.compose.bom))
    api(libs.androidx.compose.ui)
    api(libs.androidx.compose.ui.graphics)
    api(libs.androidx.compose.ui.tooling.preview)
    api(libs.androidx.compose.material3)
    androidTestApi(platform(libs.androidx.compose.bom))
    androidTestApi(libs.androidx.compose.ui.test.junit4)
    debugApi(libs.androidx.compose.ui.tooling)
    debugApi(libs.androidx.compose.ui.test.manifest)

    implementation(libs.airbnb.lottie.compose)

    implementation(libs.coil.compose)

    api("io.github.kyant0:backdrop:1.0.0")
    implementation("io.github.ehsannarmani:compose-charts:0.2.0")

    configurations.all {
        exclude(group = "androidx.lifecycle", module = "lifecycle-livedata-core")
    }
}