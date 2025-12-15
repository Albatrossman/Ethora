plugins {
    id("ethora.android.feature")
}

android {
    namespace = "com.ethora.dashboard"
}

dependencies {
    implementation(project(path = ":common"))
    implementation(project(path = ":core:domain"))
    implementation(project(path = ":core:ui"))
}