package com.ethora.buildlogic

import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidFeaturePlugin :  Plugin<Project> {

    override fun apply(target: Project) = with(receiver = target) {
        pluginManager.apply("ethora.android.library")
        pluginManager.apply("ethora.android.compose")
        pluginManager.apply("ethora.android.hilt")
    }

}