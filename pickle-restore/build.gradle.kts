plugins {
    id("com.android.application") version "8.13.2" apply false
    id("com.android.library") version "8.13.2" apply false
    id("org.jetbrains.kotlin.android") version "2.3.0" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.3.0" apply false
    id("org.jetbrains.kotlin.plugin.serialization") version "2.3.0" apply false
}


// The extracted AndroidX source projects share their source-tree layout with
// Android Gradle Plugin task inputs. Gradle 8.13 requires the generated
// manifest/resource producers to precede Java compilation explicitly.
subprojects {
    if (name.startsWith("source-")) {
        plugins.withId("com.android.library") {
            tasks.matching { it.name == "compileDebugJavaWithJavac" }.configureEach {
                dependsOn("processDebugManifest", "compileDebugLibraryResources")
            }
        }
    }
}
