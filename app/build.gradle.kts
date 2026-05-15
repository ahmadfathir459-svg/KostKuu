plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.kapt)
    alias(libs.plugins.hilt)
    alias(libs.plugins.navigation.safeargs)
}

android {
    namespace = "com.kostku.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.kostku.app"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "2.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        buildConfigField("String", "BASE_URL", "\"https://daring-encouragement-production-5191.up.railway.app/\"")
        buildConfigField("String", "MAPS_KEY", "\"YOUR_GOOGLE_MAPS_API_KEY\"")
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    buildFeatures {
        viewBinding = true
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    // Exclude conflicting files from Socket.IO and OkHttp
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            excludes += "META-INF/INDEX.LIST"
            excludes += "META-INF/io.netty.versions.properties"
        }
    }
}

dependencies {
    // Core
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.splashscreen)
    implementation(libs.viewpager2)
    implementation(libs.swiperefresh)

    // Lifecycle + ViewModel
    implementation(libs.androidx.lifecycle.viewmodel)
    implementation(libs.androidx.lifecycle.livedata)
    implementation(libs.androidx.lifecycle.runtime)

    // Navigation
    implementation(libs.androidx.navigation.fragment)
    implementation(libs.androidx.navigation.ui)

    // Networking
    implementation(libs.retrofit)
    implementation(libs.retrofit.gson)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging)

    // DI - Hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)

    // Database - Room
    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    kapt(libs.room.compiler)

    // Image Loading
    implementation(libs.glide)
    kapt(libs.glide.compiler)

    // Coroutines
    implementation(libs.coroutines.android)

    // DataStore
    implementation(libs.datastore.prefs)

    // UI Extras
    implementation(libs.lottie)
    implementation(libs.circleimageview)
    implementation(libs.shimmer)

    // Charts
    implementation(libs.mpandroid)

    // Google Location Services (required for FusedLocationProviderClient)
    implementation("com.google.android.gms:play-services-location:21.2.0")

    // WebSocket (Socket.IO)
    implementation(libs.socket.io) {
        exclude(group = "org.json", module = "json")
    }
    implementation("androidx.gridlayout:gridlayout:1.0.0")
    implementation("com.google.android.flexbox:flexbox:3.0.0")
    implementation("com.tbuonomo:dotsindicator:4.3")
}
