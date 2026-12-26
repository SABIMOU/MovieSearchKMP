import java.util.Properties

plugins {
    id("com.android.application")
    kotlin("android")
}

// Clé OMDb : local.properties (omdb.api.key=...) ou variable d'environnement OMDB_API_KEY.
val localProperties = Properties().apply {
    rootProject.file("local.properties").takeIf { it.exists() }?.inputStream()?.use(::load)
}
val omdbApiKey: String =
    localProperties.getProperty("omdb.api.key") ?: System.getenv("OMDB_API_KEY") ?: ""

android {
    namespace = "com.skyted.moviesearch.app"
    compileSdk = 34
    
    defaultConfig {
        applicationId = "com.skyted.moviesearch"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
        buildConfigField("String", "OMDB_API_KEY", "\"$omdbApiKey\"")
    }
    
    buildFeatures {
        compose = true
        buildConfig = true
    }
    
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.4"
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
    implementation(project(":composeApp"))
    implementation("androidx.activity:activity-compose:1.8.0")
    implementation("androidx.compose.ui:ui:1.5.4")
    implementation("androidx.compose.material3:material3:1.1.2")
    implementation("androidx.compose.ui:ui-tooling-preview:1.5.4")
    debugImplementation("androidx.compose.ui:ui-tooling:1.5.4")
}
