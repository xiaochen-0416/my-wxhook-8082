plugins {
    id("com.android.application")
}

val ksFile: String? = System.getenv("MYHOOK_KEYSTORE_FILE")
val ksPass: String? = System.getenv("MYHOOK_STORE_PASSWORD")
val keyAliasEnv: String? = System.getenv("MYHOOK_KEY_ALIAS")
val keyPass: String? = System.getenv("MYHOOK_KEY_PASSWORD")

android {
    namespace = "me.xiaochen.wxhook"
    compileSdk = 35

    defaultConfig {
        applicationId = "me.xiaochen.wxhook"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }

    signingConfigs {
        create("release") {
            if (ksFile != null) storeFile = file(ksFile)
            if (ksPass != null) storePassword = ksPass
            if (keyAliasEnv != null) keyAlias = keyAliasEnv
            if (keyPass != null) keyPassword = keyPass
        }
    }

    buildFeatures {
        buildConfig = true
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("release")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    compileOnly(project(":xposed-stub"))
}
