object Versions {
    const val compileSdk = 34
    const val minSdk = 24
    const val targetSdk = 34
    const val versionCode = 1
    const val versionName = "1.0.0"

    const val kotlin = "1.9.20"
    const val compose = "1.5.4"
    const val composeCompiler = "1.5.4"
    const val hilt = "2.48"
    const val room = "2.6.0"
    const val retrofit = "2.9.0"
    const val coil = "2.5.0"
    const val vico = "1.13.1"
}

object Libs {
    // AndroidX Core
    const val coreKtx = "androidx.core:core-ktx:1.12.0"
    const val lifecycleRuntimeKtx = "androidx.lifecycle:lifecycle-runtime-ktx:2.6.2"
    const val lifecycleViewModelCompose = "androidx.lifecycle:lifecycle-viewmodel-compose:2.6.2"
    const val activityCompose = "androidx.activity:activity-compose:1.8.1"

    // Compose
    const val composeBom = "androidx.compose:compose-bom:2023.10.01"
    const val composeUi = "androidx.compose.ui:ui"
    const val composeUiGraphics = "androidx.compose.ui:ui-graphics"
    const val composeUiToolingPreview = "androidx.compose.ui:ui-tooling-preview"
    const val composeMaterial3 = "androidx.compose.material3:material3"
    const val composeNavigation = "androidx.navigation:navigation-compose:2.7.5"
    const val composeHiltNavigation = "androidx.hilt:hilt-navigation-compose:1.1.0"

    // Room
    const val roomRuntime = "androidx.room:room-runtime:${Versions.room}"
    const val roomKtx = "androidx.room:room-ktx:${Versions.room}"
    const val roomCompiler = "androidx.room:room-compiler:${Versions.room}"

    // Hilt
    const val hiltAndroid = "com.google.dagger:hilt-android:${Versions.hilt}"
    const val hiltCompiler = "com.google.dagger:hilt-compiler:${Versions.hilt}"

    // Coroutines
    const val coroutinesCore = "org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3"
    const val coroutinesAndroid = "org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3"

    // DataStore
    const val datastorePreferences = "androidx.datastore:datastore-preferences:1.0.0"

    // Image Loading
    const val coil = "io.coil-kt:coil-compose:${Versions.coil}"

    // Charts
    const val vicoCompose = "com.patrykandpatrick.vico:compose:${Versions.vico}"
    const val vicoComposeM3 = "com.patrykandpatrick.vico:compose-m3:${Versions.vico}"
    const val vicoCore = "com.patrykandpatrick.vico:core:${Versions.vico}"

    // GEDCOM
    const val gedcom4j = "org.folg:gedcom4j:4.0.2"

    // CSV
    const val openCsv = "com.opencsv:opencsv:5.8"

    // PDF
    const val itext7Core = "com.itextpdf:itext7-core:7.2.5"

    // JSON
    const val gson = "com.google.code.gson:gson:2.10.1"

    // Location/Maps (Google Maps)
    const val mapsCompose = "com.google.maps.android:maps-compose:4.3.0"
    const val playServicesMaps = "com.google.android.gms:play-services-maps:18.2.0"
    const val playServicesLocation = "com.google.android.gms:play-services-location:21.0.1"

    // Testing
    const val junit = "junit:junit:4.13.2"
    const val androidxJunit = "androidx.test.ext:junit:1.1.5"
    const val espressoCore = "androidx.test.espresso:espresso-core:3.5.1"
    const val composeUiTestJunit4 = "androidx.compose.ui:ui-test-junit4"
    const val composeUiTooling = "androidx.compose.ui:ui-tooling"
    const val composeUiTestManifest = "androidx.compose.ui:ui-test-manifest"
}
