plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("kotlin-kapt")
}

android {
    namespace = "com.example.userrepositorytestinglab"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.userrepositorytestinglab"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {

    // Retrofit
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")

    // Room
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1") // <-- AGREGA ESTA LÍNEA
    kapt("androidx.room:room-compiler:2.6.1")

    // LiveData
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.8.2")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    // ---------------------------
    // UNIT TESTING DEFINITIVO
    // ---------------------------

    testImplementation("junit:junit:4.13.2")

    testImplementation("androidx.arch.core:core-testing:2.1.0")

    testImplementation("org.mockito:mockito-core:5.11.0")

    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.6.4")

    // PEGA ESTA LÍNEA AQUÍ:
    implementation("com.google.android.material:material:1.12.0")

    testImplementation("com.squareup.okhttp3:mockwebserver:4.9.3")

    // ---------------------------
    // ANDROID TESTING
    // ---------------------------

    androidTestImplementation("androidx.test.ext:junit:1.1.5")

    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")

    androidTestImplementation("androidx.room:room-testing:2.6.1")
}