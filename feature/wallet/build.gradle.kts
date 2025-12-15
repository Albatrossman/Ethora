plugins {
    id("ethora.android.feature")
}

android {
    namespace = "com.ethora.feature.wallet"
}

dependencies {
    implementation(project(path = ":common"))
    implementation(project(path = ":core:data"))
    implementation(project(path = ":core:domain"))
    implementation(project(path = ":core:ui"))
}