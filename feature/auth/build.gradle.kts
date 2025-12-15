plugins {
    id("ethora.android.feature")
}

android {
    namespace = "com.ethora.auth"
}

dependencies {
    implementation(project(path = ":common"))
    implementation(project(path = ":core:ui"))
    implementation(project(path = ":core:domain"))
}