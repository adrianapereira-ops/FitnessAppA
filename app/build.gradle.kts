plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.google.gms.google.services) apply false
}

// Firebase només es configura si hi ha el fitxer google-services.json.
// Sense el fitxer, el projecte compila igualment però sense inici de sessió.
val googleServicesFile = file("google-services.json")
if (googleServicesFile.exists() && googleServicesFile.length() > 0L) {
    apply(plugin = "com.google.gms.google-services")
}

android {
    namespace = "org.insbaixcamp.appfitnessa"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "org.insbaixcamp.appfitnessa"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.auth)


    // Retrofit: peticions HTTP
    implementation(libs.retrofit)

    // Gson: conversió de JSON a Kotlin
    implementation(libs.retrofit.converter.gson)

    // Coil: carregar imatges amb Compose
    implementation(libs.coil.compose)

    // Coil: mostrar GIF animats
    implementation(libs.coil.gif)

    // ViewModel per a Compose
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.extended)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.firebase.firestore)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}