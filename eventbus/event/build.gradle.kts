plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "ide.square.event"
}

dependencies {
    api(project(":eventbus:bus"))
}