plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "org.riuntul.material"
    
    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.google.material)
}