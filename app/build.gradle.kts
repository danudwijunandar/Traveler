plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.travelical"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.travelical"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
    kotlinOptions {
        jvmTarget = "11"
    }
    //ini untuk menggunakan binding
    buildFeatures{
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    //ini Gradle untuk SplashScreen
    implementation("androidx.core:core-splashscreen:1.2.0")

    //ini Gradle untuk Glide
    implementation("com.github.bumptech.glide:glide:4.14.0")

    //ini Gradle untuk Lottie
    implementation("com.airbnb.android:lottie:6.7.1")

    //ini Gradle untuk picasso
    implementation("com.squareup.picasso:picasso:2.8")

}