plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.mdrasel.rinkhata"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.mdrasel.rinkhata"
        minSdk = 26
        targetSdk = 34
        versionCode = 12
        versionName = "2.0"
    }

    signingConfigs {
        val envKeystorePath = System.getenv("ANDROID_KEYSTORE_PATH")
        val envKeystorePassword = System.getenv("ANDROID_KEYSTORE_PASSWORD")
        val envKeyAlias = System.getenv("ANDROID_KEY_ALIAS")
        val envKeyPassword = System.getenv("ANDROID_KEY_PASSWORD")
        if (!envKeystorePath.isNullOrBlank() && !envKeystorePassword.isNullOrBlank() && !envKeyAlias.isNullOrBlank() && !envKeyPassword.isNullOrBlank()) {
            create("release") {
                storeFile = file(envKeystorePath)
                storePassword = envKeystorePassword
                keyAlias = envKeyAlias
                keyPassword = envKeyPassword
            }
        }
    }

    buildTypes {
        release {
            if (signingConfigs.findByName("release") != null) {
                signingConfig = signingConfigs.getByName("release")
            }
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.webkit:webkit:1.11.0")
}
