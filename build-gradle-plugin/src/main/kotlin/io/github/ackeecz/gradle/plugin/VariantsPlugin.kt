package io.github.ackeecz.gradle.plugin

import com.android.build.api.variant.ApplicationAndroidComponentsExtension
import io.github.ackeecz.gradle.type.CustomBuildTypeCreator
import io.github.ackeecz.gradle.type.CustomBuildTypeFactory
import io.github.ackeecz.gradle.util.getApplicationAndroidComponents
import org.gradle.api.Plugin
import org.gradle.api.Project

class VariantsPlugin : Plugin<Project> {

    override fun apply(project: Project) {
        val androidComponents = project.getApplicationAndroidComponents()
        val versionCodeProvider = VersionCodeProvider(project)
        with(androidComponents) {
            createBuildTypes(versionCodeProvider.getVersionCode())
        }
    }

    private fun ApplicationAndroidComponentsExtension.createBuildTypes(versionCode: Int) {
        val factory = CustomBuildTypeFactory(versionCode)
        val customBuildTypes = factory.createBuildTypes()
        finalizeDsl { application ->
            val creator = CustomBuildTypeCreator(application)
            customBuildTypes.forEach(creator::maybeCreate)
        }
    }
}
