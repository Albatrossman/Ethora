import java.util.Properties

val localProperties = Properties().apply {
    val file = rootProject.file("local.properties")
    if (file.exists()) {
        file.inputStream().use { load(it) }
    }
}

val infuraApiKey: String = localProperties.getProperty("INFURA_API_KEY") ?: ""
val coingechoApiKey: String = localProperties.getProperty("COINGECHO_API_KEY") ?: ""

plugins {
    id("ethora.android.library")
    id("ethora.android.hilt")
    id("ethora.kotlin.serialization")
}

android {
    namespace = "com.ethora.data"

    defaultConfig {
        buildConfigField(type = "String", name = "INFURA_API_KEY", value = "\"$infuraApiKey\"")
        buildConfigField(type = "String", name = "COINGECHO_API_KEY", value = "\"$coingechoApiKey\"")
    }
}

dependencies {
    implementation(project(path = ":common"))
    implementation(project(path = ":core:domain"))

    implementation(libs.jetbrains.kotlinx.coroutines.core)
    implementation(libs.jetbrains.kotlinx.serialization.json)

    implementation(libs.google.tink)

    implementation(libs.androidx.datastore.preferences)

    implementation(libs.ktor.client.android)
    implementation(libs.ktor.client.logging)
    implementation(libs.ktor.client.contentnegotiation)
    implementation(libs.ktor.serialization.kotlinx.json)

    implementation(libs.slf4j.android)

    implementation(libs.web3j.core)
    implementation(libs.trust.core)

    coreLibraryDesugaring(libs.android.tools.desugarjdklibs)
}