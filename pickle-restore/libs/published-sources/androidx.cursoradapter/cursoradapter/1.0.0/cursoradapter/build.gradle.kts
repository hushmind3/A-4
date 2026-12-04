plugins { id("com.android.library") }
group = "androidx.cursoradapter"
version = "1.0.0"
android {
    namespace = "androidx.cursoradapter"
    compileSdk = 36
    defaultConfig { minSdk = 32 }
    sourceSets.getByName("main") {
        manifest.srcFile("AndroidManifest.xml")
        java.setSrcDirs(listOf("androidx"))
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
dependencies { api("androidx.annotation:annotation:1.0.0") }
