plugins {
    id("com.google.devtools.ksp")
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.dominion.mobile"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.dominion.mobile"
        minSdk = 32
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0-dev"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        vectorDrawables.useSupportLibrary = true
    }

    buildTypes {
        debug {
            // CI must use the same OAuth-registered certificate as local APKs.
            System.getenv("A4_DEBUG_KEYSTORE_PATH")?.let { keyPath ->
                signingConfigs.getByName("debug").apply {
                    storeFile = file(keyPath)
                    storePassword = "android"
                    keyAlias = "androiddebugkey"
                    keyPassword = "android"
                }
            }
        }
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            excludes += "/META-INF/LICENSE.md"
            excludes += "/META-INF/NOTICE.md"
        }
    }

    lint {
        // local.properties is deliberately machine-local; its Windows path is valid
        // for Gradle even though lint's property-escape check flags it.
        disable += "PropertyEscape"
        abortOnError = false
    }
}

// One data-only screen definition serves the Worker and the offline APK. It is
// copied only into the already approved client/build generated assets path.
val nativeUiAssets = layout.buildDirectory.dir("generated/native-ui-assets")
val generateNativeUiAssets by tasks.registering {
    val definitions=mapOf("ui-autonomy.json" to rootProject.file("cloud-relay/ui_autonomy_screen.js"),
        "ui-service-account.json" to rootProject.file("cloud-relay/ui_service_account_screen.js"))
    inputs.files(definitions.values)
    outputs.dir(nativeUiAssets)
    doLast {
        val target = nativeUiAssets.get().asFile
        target.mkdirs()
        definitions.forEach{(name,definition)->
            val source=definition.readText().trim()
            check(source.startsWith("export default {")&&source.endsWith("};"))
            target.resolve(name).writeText(source.removePrefix("export default ").removeSuffix(";"))
        }
    }
}
android.sourceSets.getByName("main").assets.srcDir(nativeUiAssets)
tasks.named("preBuild") { dependsOn(generateNativeUiAssets) }

dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.credentials:credentials:1.5.0")
    implementation("androidx.credentials:credentials-play-services-auth:1.5.0")
    implementation("com.google.android.libraries.identity.googleid:googleid:1.1.1")
    implementation("com.google.android.gms:play-services-auth:22.0.0")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.activity:activity-ktx:1.9.3")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.7")
    implementation("androidx.navigation:navigation-compose:2.8.5")

    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-core")

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
    implementation("com.google.code.gson:gson:2.11.0")
    implementation("org.jsoup:jsoup:1.18.3")
    implementation("com.google.zxing:core:3.5.4")
    implementation("androidx.room:room-runtime:2.7.2")
    implementation("androidx.room:room-ktx:2.7.2")
    ksp("androidx.room:room-compiler:2.7.2")
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
    implementation("io.livekit:livekit-android:2.30.0")
    // Bundled on-device Korean/Latin image OCR; no image bytes leave the device.
    implementation("com.google.mlkit:text-recognition:16.0.1")
    implementation("com.google.mlkit:text-recognition-korean:16.0.1")
    // SDK 35 compatible WorkManager release.
    implementation("androidx.work:work-runtime-ktx:2.10.5")
    implementation(platform("com.google.firebase:firebase-bom:33.7.0"))
    implementation("com.google.firebase:firebase-messaging")

    debugImplementation("androidx.compose.ui:ui-tooling")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test:runner:1.6.2")
}
