plugins {
    id("com.android.application")
}

android {
    namespace = "ro.ase.dam.laborator10"
    compileSdk = 35

    defaultConfig {
        applicationId = "ro.ase.dam.laborator10.complet"
        minSdk = 24
        targetSdk = 24
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("androidx.room:room-runtime:2.6.1")
    annotationProcessor("androidx.room:room-compiler:2.6.1")
}
