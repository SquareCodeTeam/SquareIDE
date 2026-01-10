plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "ide.square.app"
    
    defaultConfig {
        applicationId = "ide.square.app"
    }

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
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.splashscreen)
    implementation(libs.google.material)
    implementation(libs.google.gson)
    implementation(libs.androidx.documentfile)
    implementation(libs.gradle.tooling)
    implementation(libs.editor)
    implementation(project(":eventbus:bus"))
    implementation(project(":eventbus:event"))
}