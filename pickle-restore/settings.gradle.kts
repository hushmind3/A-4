pluginManagement {
    repositories { google(); mavenCentral(); gradlePluginPortal() }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // LiveKit Android 2.31.0 pins AudioSwitch to a JitPack Git commit.
        maven {
            url = uri("https://jitpack.io")
            content { includeModule("com.github.davidliu", "audioswitch") }
        }
        // Kakao SDK is published to Kakao's public Maven repository.
        maven {
            url = uri("https://devrepo.kakao.com/nexus/content/groups/public/")
            content { includeGroupByRegex("com\\.kakao\\.sdk.*") }
        }
    }
}
rootProject.name = "a4-2"
include(":app")

// Exact-version, editable source modules. Paths point at the existing extracted
// official release sources, not copies in the app source tree.
include(":source-interpolator")
project(":source-interpolator").projectDir = file("libs/published-sources/androidx.interpolator/interpolator/1.0.0/interpolator")
include(":source-cursoradapter")
project(":source-cursoradapter").projectDir = file("libs/published-sources/androidx.cursoradapter/cursoradapter/1.0.0/cursoradapter")
include(":source-documentfile")
project(":source-documentfile").projectDir = file("libs/published-sources/androidx.documentfile/documentfile/1.0.0/documentfile")
include(":source-localbroadcastmanager")
project(":source-localbroadcastmanager").projectDir = file("libs/published-sources/androidx.localbroadcastmanager/localbroadcastmanager/1.0.0/localbroadcastmanager")
include(":source-print")
project(":source-print").projectDir = file("libs/published-sources/androidx.print/print/1.0.0/print")

// Full upstream builds retain their own build logic. Opt in individually because
// upstream toolchains/targets differ; no unverified source snapshot is substituted.
if (providers.gradleProperty("sourceCoroutines").orNull == "true") {
    includeBuild("libs/upstream/kotlinx.coroutines") {
        dependencySubstitution {
            substitute(module("org.jetbrains.kotlinx:kotlinx-coroutines-core")).using(project(":kotlinx-coroutines-core"))
            substitute(module("org.jetbrains.kotlinx:kotlinx-coroutines-android")).using(project(":kotlinx-coroutines-android"))
            substitute(module("org.jetbrains.kotlinx:kotlinx-coroutines-guava")).using(project(":kotlinx-coroutines-guava"))
            substitute(module("org.jetbrains.kotlinx:kotlinx-coroutines-play-services")).using(project(":kotlinx-coroutines-play-services"))
        }
    }
}
if (providers.gradleProperty("sourceMaterial").orNull == "true") {
    includeBuild("libs/upstream/material-components-android") {
        dependencySubstitution {
            substitute(module("com.google.android.material:material")).using(project(":lib"))
        }
    }
}
