plugins {
    id("ethora.android.library")
    id("ethora.android.hilt")
}

android {
    namespace = "com.ethora.di"
}

dependencies {
    implementation(project(path = ":common"))
    implementation(project(path = ":core:data"))
    implementation(project(path = ":core:domain"))
    implementation(project(path = ":feature:auth"))
    implementation(project(path = ":feature:onboarding"))
    implementation(project(path = ":feature:wallet"))

    implementation(libs.jetbrains.kotlinx.serialization.json)

    implementation(libs.ktor.client.android)
    implementation(libs.ktor.client.logging)
    implementation(libs.ktor.client.contentnegotiation)
    implementation(libs.ktor.serialization.kotlinx.json)

    implementation(libs.slf4j.android)
}