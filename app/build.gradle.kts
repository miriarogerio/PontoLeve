
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
        namespace = "com.example.pontoleve"
        compileSdk = 37



    defaultConfig {
        applicationId = "com.example.receitas"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }


}

dependencies {
    // Navegação entre telas
    implementation("androidx.navigation:navigation-compose:2.8.5")

    // Ícones Material estendidos (Câmera, Lupa, Coração, etc.)
    implementation("androidx.compose.material:material-icons-extended:1.7.6")
    implementation(libs.androidx.material3)

    // Banco de dados local (Room)
    val versaoRoom = "2.6.1"
    implementation("androidx.room:room-runtime:$versaoRoom")
    implementation("androidx.room:room-ktx:$versaoRoom")


    // Reprodução de vídeo (ExoPlayer / Media3)
    implementation("androidx.media3:media3-exoplayer:1.5.0")
    implementation("androidx.media3:media3-ui:1.5.0")
}