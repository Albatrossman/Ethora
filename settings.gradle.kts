pluginManagement {
    includeBuild("build-logic")
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven {
            url = uri(path = "https://maven.pkg.github.com/trustwallet/wallet-core")

            val gprUser = providers.gradleProperty("gpr.user").orNull ?: System.getenv("GITHUB_ACTOR")
            val gprKey = providers.gradleProperty("gpr.key").orNull ?: System.getenv("GITHUB_TOKEN")

            credentials {
                username = gprUser
                password = gprKey
            }
        }
    }
}

rootProject.name = "Ethora"
include(":app")
include(":di")
include(":common")
include(":core:ui")
include(":core:domain")
include(":core:data")
include(":feature:onboarding")
include(":feature:auth")
include(":feature:wallet")
include(":feature:dashboard")
