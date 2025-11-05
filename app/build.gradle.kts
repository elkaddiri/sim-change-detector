plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.dagger.hilt.android")
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.terragonlabs.familytree"
    compileSdk = Versions.compileSdk

    defaultConfig {
        applicationId = "com.terragonlabs.familytree"
        minSdk = Versions.minSdk
        targetSdk = Versions.targetSdk
        versionCode = Versions.versionCode
        versionName = Versions.versionName

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = Versions.composeCompiler
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    // Core Android
    implementation(Libs.coreKtx)
    implementation(Libs.lifecycleRuntimeKtx)
    implementation(Libs.lifecycleViewModelCompose)
    implementation(Libs.activityCompose)

    // Compose
    implementation(platform(Libs.composeBom))
    implementation(Libs.composeUi)
    implementation(Libs.composeUiGraphics)
    implementation(Libs.composeUiToolingPreview)
    implementation(Libs.composeMaterial3)
    implementation(Libs.composeNavigation)
    implementation(Libs.composeHiltNavigation)

    // Room
    implementation(Libs.roomRuntime)
    implementation(Libs.roomKtx)
    ksp(Libs.roomCompiler)

    // Hilt
    implementation(Libs.hiltAndroid)
    ksp(Libs.hiltCompiler)

    // Coroutines
    implementation(Libs.coroutinesCore)
    implementation(Libs.coroutinesAndroid)

    // DataStore
    implementation(Libs.datastorePreferences)

    // Image Loading
    implementation(Libs.coil)

    // Charts
    implementation(Libs.vicoCompose)
    implementation(Libs.vicoComposeM3)
    implementation(Libs.vicoCore)

    // GEDCOM
    implementation(Libs.gedcom4j)

    // CSV
    implementation(Libs.openCsv)

    // PDF
    implementation(Libs.itext7Core)

    // JSON
    implementation(Libs.gson)

    // Maps
    implementation(Libs.mapsCompose)
    implementation(Libs.playServicesMaps)
    implementation(Libs.playServicesLocation)

    // Testing
    testImplementation(Libs.junit)
    androidTestImplementation(Libs.androidxJunit)
    androidTestImplementation(Libs.espressoCore)
    androidTestImplementation(platform(Libs.composeBom))
    androidTestImplementation(Libs.composeUiTestJunit4)
    debugImplementation(Libs.composeUiTooling)
    debugImplementation(Libs.composeUiTestManifest)
}
