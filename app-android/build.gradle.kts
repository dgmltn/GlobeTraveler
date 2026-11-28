plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.kotlinAndroid)
    alias(libs.plugins.composeCompiler)
}

kotlin {
    jvmToolchain(providers.gradleProperty("globetraveler.jdk").get().toInt())
}

android {
    namespace = "dev.doug.globetraveler.app"
    compileSdk = providers.gradleProperty("globetraveler.compileSdk").get().toInt()

    defaultConfig {
        applicationId = "dev.doug.globetraveler"
        minSdk = providers.gradleProperty("globetraveler.minSdk").get().toInt()
        targetSdk = providers.gradleProperty("globetraveler.targetSdk").get().toInt()
        versionCode = providers.gradleProperty("globetraveler.versionCode").get().toInt()
        versionName = providers.gradleProperty("globetraveler.versionName").get()
    }

    // Release signing comes from the environment, which only the release workflow sets. Without
    // it, release builds come out unsigned.
    val keystore = providers.environmentVariable("ANDROID_KEYSTORE_FILE").orNull
    if (keystore != null) {
        signingConfigs {
            create("release") {
                storeFile = file(keystore)
                storePassword = providers.environmentVariable("ANDROID_KEYSTORE_PASSWORD").get()
                keyAlias = providers.environmentVariable("ANDROID_KEY_ALIAS").get()
                keyPassword = providers.environmentVariable("ANDROID_KEY_PASSWORD").get()
            }
        }
        buildTypes { getByName("release") { signingConfig = signingConfigs.getByName("release") } }
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(project(":domain"))
    implementation(project(":data"))
    implementation(project(":design"))
    implementation(project(":map"))
    implementation(libs.androidx.activityCompose)
    implementation(libs.koin.core)
    implementation(libs.koin.android)
}
