plugins {
    id("ethora.android.feature")
}

android {
    namespace = "com.ethora.onboarding"
}

dependencies {
    implementation(project(path = ":common"))
    implementation(project(path = ":core:ui"))
}