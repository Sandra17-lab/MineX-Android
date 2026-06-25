plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.android)
}


android {

    namespace = "com.example.proyectominex"

    compileSdk = 36


    defaultConfig {

        applicationId = "com.example.proyectominex"

        minSdk = 24

        targetSdk = 36

        versionCode = 1

        versionName = "1.0"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"

    }


    buildTypes {

        release {

            isMinifyEnabled = false

            proguardFiles(
                getDefaultProguardFile(
                    "proguard-android-optimize.txt"
                ),
                "proguard-rules.pro"
            )

        }

    }


    compileOptions {

        sourceCompatibility =
            JavaVersion.VERSION_11

        targetCompatibility =
            JavaVersion.VERSION_11

    }


    buildFeatures {

        compose = true

    }
    kotlinOptions {
        jvmTarget = "11"
    }

}



dependencies {


    // Android base

    implementation(
        "androidx.core:core-ktx:1.16.0"
    )


    // Activity para Compose

    implementation(
        "androidx.activity:activity-compose:1.10.1"
    )


    // Compose BOM

    implementation(
        platform(
            "androidx.compose:compose-bom:2025.05.00"
        )
    )


    implementation(
        "androidx.compose.ui:ui"
    )


    implementation(
        "androidx.compose.ui:ui-tooling-preview"
    )


    implementation(
        "androidx.compose.material3:material3"
    )


    // Navegación

    implementation(
        "androidx.navigation:navigation-compose:2.9.0"
    )


    // ViewModel

    implementation(
        "androidx.lifecycle:lifecycle-viewmodel-compose:2.9.1"
    )


    // Preview

    debugImplementation(
        "androidx.compose.ui:ui-tooling"
    )


}