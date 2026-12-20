pluginManagement {
    includeBuild("build-logic")
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
    repositories {
        // Other JSenML repositories are consumed from the local Maven repository: run `./gradlew publishToMavenLocal` in
        // the upstream repository first.
        mavenLocal {
            content { includeGroup("io.github.jsenml") }
        }
        mavenCentral()
    }
}

rootProject.name = "jsenml-gson"

include(":jsenml-json-gson")
