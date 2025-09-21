plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "ide.square.shared"
    
    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
}

dependencies {
    implementation(libs.google.material)
}