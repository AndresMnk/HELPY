// Configuración del módulo de la app Helpy.
plugins {
    id("com.android.application")
}

android {
    namespace = "com.helpy.app"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.helpy.app"
        minSdk = 24          // Android 7.0 o superior
        targetSdk = 36       // Android 16
        versionCode = 1
        versionName = "1.0"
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    // La app no usa librerías externas: solo las clases que ya trae Android.
    // JUnit sirve para las pruebas de la carpeta src/test.
    testImplementation("junit:junit:4.13.2")
}
