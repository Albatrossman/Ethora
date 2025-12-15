package com.ethora.buildlogic

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class AndroidHiltPlugin : Plugin<Project> {

    override fun apply(target: Project) = with(receiver = target) {
        pluginManager.apply("com.google.dagger.hilt.android")
        pluginManager.apply("com.google.devtools.ksp")

        val libs = libs()

        dependencies {
            add(
                configurationName = "implementation",
                dependencyNotation = libs.findLibrary("google-dagger-hilt-android").get()
            )
            add(
                configurationName = "ksp",
                dependencyNotation = libs.findLibrary("google-dagger-hilt-compiler").get()
            )
        }
    }

}