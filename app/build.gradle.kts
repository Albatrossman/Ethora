plugins {
    id("ethora.android.application")
    id("ethora.android.compose")
    id("ethora.android.hilt")
}

android {
    namespace = "com.ethora.wallet"

    defaultConfig {
        applicationId = "com.ethora.wallet"
        versionCode = 1
        versionName = "1.0.0"
    }
}

dependencies {
    implementation(project(path = ":common"))
    implementation(project(path = ":di"))
    implementation(project(path = ":core:domain"))
    implementation(project(path = ":core:ui"))
    implementation(project(path = ":feature:onboarding"))
    implementation(project(path = ":feature:auth"))
    implementation(project(path = ":feature:wallet"))
    implementation(project(path = ":feature:dashboard"))

    implementation(libs.jetbrains.kotlinx.serialization.json)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.androidx.activity.compose)

    implementation(libs.androidx.lifecycle.process)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.viewmodel.savedstate)

    implementation(libs.jakewharton.timber)

    implementation(libs.slf4j.android)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    coreLibraryDesugaring(libs.android.tools.desugarjdklibs)
}