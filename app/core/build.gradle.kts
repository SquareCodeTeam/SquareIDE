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
    implementation(libs.androidx.preference)
    implementation(libs.androidx.splashscreen)
    implementation(libs.google.material)
    implementation(libs.lsp4j)
    implementation(libs.icu4j)
    implementation(libs.rikkax.material.preference)
    implementation(libs.commons.io)
    implementation(project(":app:shared"))
    implementation(project(":lib:material"))
}

configurations {
    all {
        exclude(group = "androidx.appcompat", module = "appcompat")
    }
}