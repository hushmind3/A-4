plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.kotlin.plugin.serialization")
}
android {
    namespace = "com.pickle.client"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.dominion.a42"
        minSdk = 32
        targetSdk = 36
        versionCode = 462543
        versionName = "1.1.19"
    }
    buildFeatures { compose = true; buildConfig = true }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
kotlin { jvmToolchain(17) }

// AAR artifact selectors from Maven metadata cannot apply to project variants.
// Direct dependencies keep editable source modules and exclude published duplicates.
configurations.configureEach {
    exclude(group = "androidx.interpolator", module = "interpolator")
    exclude(group = "androidx.cursoradapter", module = "cursoradapter")
    exclude(group = "androidx.documentfile", module = "documentfile")
    exclude(group = "androidx.localbroadcastmanager", module = "localbroadcastmanager")
    exclude(group = "androidx.print", module = "print")
}

dependencies {
    // Full deduplicated coordinate/version list from the APK catalog.
    // Five official source modules are direct project dependencies.
    implementation("androidx.compose.runtime:runtime:1.11.4")
    implementation("androidx.compose.ui:ui:1.11.4")
    implementation("androidx.compose.foundation:foundation:1.11.4")
    implementation("androidx.activity:activity-compose:1.13.0")
    implementation("androidx.datastore:datastore-preferences:1.2.1")
    implementation("androidx.activity:activity:1.13.0")
    implementation("androidx.activity:activity-ktx:1.13.0")
    implementation("androidx.annotation:annotation-experimental:1.4.1")
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("androidx.appcompat:appcompat-resources:1.7.1")
    implementation("androidx.asynclayoutinflater:asynclayoutinflater:1.0.0")
    implementation("androidx.autofill:autofill:1.0.0")
    implementation("androidx.biometric:biometric:1.2.0-alpha05")
    implementation("androidx.biometric:biometric-ktx:1.2.0-alpha05")
    implementation("androidx.browser:browser:1.10.0")
    implementation("androidx.camera.featurecombinationquery:featurecombinationquery:1.6.2")
    implementation("androidx.camera.viewfinder:viewfinder-core:1.5.1")
    implementation("androidx.camera:camera-camera2:1.6.2")
    implementation("androidx.camera:camera-camera2-pipe:1.6.2")
    implementation("androidx.camera:camera-core:1.6.2")
    implementation("androidx.camera:camera-lifecycle:1.6.2")
    implementation("androidx.camera:camera-video:1.6.2")
    implementation("androidx.camera:camera-view:1.6.2")
    implementation("androidx.cardview:cardview:1.0.0")
    implementation("androidx.compose.animation:animation:1.11.4")
    implementation("androidx.compose.animation:animation-core:1.11.4")
    implementation("androidx.compose.foundation:foundation-layout:1.11.4")
    implementation("androidx.compose.material3:material3:1.4.0")
    implementation("androidx.compose.material:material-icons-core:1.7.8")
    implementation("androidx.compose.material:material-icons-extended:1.7.8")
    implementation("androidx.compose.material:material-ripple:1.11.4")
    implementation("androidx.compose.runtime:runtime-annotation:1.11.4")
    implementation("androidx.compose.runtime:runtime-livedata:1.11.4")
    implementation("androidx.compose.runtime:runtime-retain:1.11.4")
    implementation("androidx.compose.runtime:runtime-saveable:1.11.4")
    implementation("androidx.compose.ui:ui-geometry:1.11.4")
    implementation("androidx.compose.ui:ui-graphics:1.11.4")
    implementation("androidx.compose.ui:ui-text:1.11.4")
    implementation("androidx.compose.ui:ui-tooling-preview:1.11.4")
    implementation("androidx.compose.ui:ui-unit:1.11.4")
    implementation("androidx.compose.ui:ui-util:1.11.4")
    implementation("androidx.coordinatorlayout:coordinatorlayout:1.1.0")
    implementation("androidx.core:core:1.18.0")
    implementation("androidx.core:core-backported-fixes:1.0.0")
    implementation("androidx.core:core-ktx:1.18.0")
    implementation("androidx.core:core-splashscreen:1.2.0")
    implementation("androidx.core:core-telecom:1.0.1")
    implementation("androidx.core:core-viewtree:1.0.0")
    implementation("androidx.credentials:credentials:1.3.0")
    implementation("androidx.credentials:credentials-play-services-auth:1.3.0")
    implementation(project(":source-cursoradapter"))
    implementation("androidx.customview:customview:1.1.0")
    implementation("androidx.customview:customview-poolingcontainer:1.0.0")
    implementation("androidx.databinding:viewbinding:8.13.2")
    implementation("androidx.datastore:datastore:1.2.1")
    implementation("androidx.datastore:datastore-core:1.2.1")
    implementation("androidx.datastore:datastore-preferences-core:1.2.1")
    implementation(project(":source-documentfile"))
    implementation("androidx.drawerlayout:drawerlayout:1.1.1")
    implementation("androidx.dynamicanimation:dynamicanimation:1.0.0")
    implementation("androidx.emoji2:emoji2:1.5.0")
    implementation("androidx.emoji2:emoji2-emojipicker:1.5.0")
    implementation("androidx.emoji2:emoji2-views-helper:1.5.0")
    implementation("androidx.exifinterface:exifinterface:1.4.2")
    implementation("androidx.fragment:fragment:1.5.7")
    implementation("androidx.graphics:graphics-path:1.0.1")
    implementation(project(":source-interpolator"))
    implementation("androidx.legacy:legacy-support-core-ui:1.0.0")
    implementation("androidx.legacy:legacy-support-core-utils:1.0.0")
    implementation("androidx.legacy:legacy-support-v4:1.0.0")
    implementation("androidx.lifecycle:lifecycle-livedata:2.10.0")
    implementation("androidx.lifecycle:lifecycle-livedata-core:2.10.0")
    implementation("androidx.lifecycle:lifecycle-livedata-core-ktx:2.10.0")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.10.0")
    implementation("androidx.lifecycle:lifecycle-process:2.10.0")
    implementation("androidx.lifecycle:lifecycle-runtime:2.10.0")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.10.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.10.0")
    implementation("androidx.lifecycle:lifecycle-service:2.10.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel:2.10.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.10.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.10.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-savedstate:2.10.0")
    implementation("androidx.loader:loader:1.0.0")
    implementation(project(":source-localbroadcastmanager"))
    implementation("androidx.media:media:1.0.0")
    implementation("androidx.navigation:navigation-common:2.8.7")
    implementation("androidx.navigation:navigation-common-ktx:2.8.7")
    implementation("androidx.navigation:navigation-compose:2.8.7")
    implementation("androidx.navigation:navigation-runtime:2.8.7")
    implementation("androidx.navigation:navigation-runtime-ktx:2.8.7")
    implementation("androidx.navigationevent:navigationevent:1.0.0")
    implementation("androidx.navigationevent:navigationevent-compose:1.0.0")
    implementation(project(":source-print"))
    implementation("androidx.profileinstaller:profileinstaller:1.4.1")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.savedstate:savedstate:1.4.0")
    implementation("androidx.savedstate:savedstate-compose:1.4.0")
    implementation("androidx.savedstate:savedstate-ktx:1.4.0")
    implementation("androidx.security:security-crypto:1.1.0-alpha03")
    implementation("androidx.slidingpanelayout:slidingpanelayout:1.0.0")
    implementation("androidx.sqlite:sqlite:2.7.1")
    implementation("androidx.sqlite:sqlite-bundled:2.7.1")
    implementation("androidx.startup:startup-runtime:1.2.0")
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.0.0")
    implementation("androidx.tracing:tracing:1.3.0")
    implementation("androidx.tracing:tracing-ktx:1.3.0")
    implementation("androidx.transition:transition:1.6.0")
    implementation("androidx.vectordrawable:vectordrawable:1.2.0")
    implementation("androidx.vectordrawable:vectordrawable-animated:1.2.0")
    implementation("androidx.versionedparcelable:versionedparcelable:1.1.1")
    implementation("androidx.viewpager2:viewpager2:1.1.0")
    implementation("androidx.viewpager:viewpager:1.0.0")
    implementation("androidx.webkit:webkit:1.17.1")
    implementation("androidx.window:window:1.5.0")
    implementation("androidx.window:window-core:1.5.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("com.google.dagger:dagger:2.59")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-guava:1.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.11.0")

    // Exact APK evidence: BridgeInterceptor.java:55 and matching Smali User-Agent literal.
    implementation("com.squareup.okhttp3:okhttp:5.4.0")
    // Exact APK evidence: apktool/unknown/integrity.properties (version=1.6.0).
    implementation("com.google.android.play:integrity:1.6.0")

    // APK libraries whose versions are absent from the 123-entry version
    // metadata. Each version is the single version present in the local
    // Gradle cache; the coordinate is required by the original app source.
    implementation("com.google.android.gms:play-services-location:21.4.0")
    implementation("io.coil-kt.coil3:coil:3.0.4")
    implementation("com.kakao.sdk:v2-common:2.26.0")
    implementation("com.kakao.sdk:v2-auth:2.26.0")
    implementation("com.kakao.sdk:v2-user:2.26.0")
    // Kakao's parcelize runtime requests Kotlin 1.8.0, which is not in the
    // offline cache. Pin the cached 2.1.0 runtime that is already on disk.
    implementation("org.jetbrains.kotlin:kotlin-android-extensions-runtime:2.1.0")
    implementation("org.jetbrains.kotlin:kotlin-parcelize-runtime:2.1.0")
    implementation("com.linecorp.linesdk:linesdk:5.13.0")
    implementation("com.google.firebase:firebase-messaging:24.1.0")
    // All 254 phone metadata assets in this cached official AAR match the APK byte-for-byte.
    implementation("io.michaelrocks:libphonenumber-android:9.0.40")

    // Original APK references these library packages directly in restored Java.
    implementation("com.caverock:androidsvg-aar:1.4")
    implementation("org.bouncycastle:bcprov-jdk18on:1.80.2")
    implementation("androidx.concurrent:concurrent-futures:1.1.0")
    implementation("com.google.android.gms:play-services-auth-blockstore:16.4.0")
    implementation("androidx.media3:media3-transformer:1.11.1")
    implementation("com.github.bumptech.glide:glide:4.16.0")
    implementation("com.google.protobuf:protobuf-javalite:3.25.9")
    implementation("com.google.android.gms:play-services-auth:22.0.0")
    implementation("com.google.mlkit:barcode-scanning:17.3.0")
    implementation("androidx.datastore:datastore-preferences-proto:1.2.1")
    implementation("androidx.datastore:datastore-preferences-external-protobuf:1.2.1")
    implementation("com.google.android.gms:play-services-mlkit-barcode-scanning:18.3.1")
    implementation("com.google.android.libraries.places:places:6.0.2")
    implementation("com.google.android.gms:play-services-maps:20.0.0")

    // SDKs with unresolved original versions can be connected as soon as their
    // exact versions are confirmed, without changing application source.
    val pendingSdkCoordinates = mapOf(
        "okio" to "com.squareup.okio:okio",
        "serialization" to "org.jetbrains.kotlinx:kotlinx-serialization-json",
        "moshi" to "com.squareup.moshi:moshi",
        "glide" to "com.github.bumptech.glide:glide",
        "gson" to "com.google.code.gson:gson",
        "guava" to "com.google.guava:guava",
        "protobuf" to "com.google.protobuf:protobuf-javalite",
        "tink" to "com.google.crypto.tink:tink-android",
        "zxing" to "com.google.zxing:core",
        "livekit" to "io.livekit:livekit-android",
        "firebaseMessaging" to "com.google.firebase:firebase-messaging",
        "playAuth" to "com.google.android.gms:play-services-auth",
        "billing" to "com.android.billingclient:billing",
        "stytch" to "com.stytch.sdk:sdk",
        "quickjs" to "io.github.dokar3:quickjs-kt",
        "line" to "com.linecorp.linesdk:linesdk",
        "media3" to "androidx.media3:media3-exoplayer",
        "jjwtApi" to "io.jsonwebtoken:jjwt-api",
        "jjwtImpl" to "io.jsonwebtoken:jjwt-impl"
    )
    pendingSdkCoordinates.forEach { (key, coordinate) ->
        providers.gradleProperty("sdk." + key + ".version").orNull
            ?.takeIf { it.isNotBlank() }
            ?.let { implementation(coordinate + ":" + it) }
    }
}
