plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.nexus.aigameforgex"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.nexus.aigameforgex"
        minSdk = 24
        targetSdk = 28
        versionCode = 1
        versionName = "1.0.0"
    }
}
