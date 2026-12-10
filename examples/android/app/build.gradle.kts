plugins {
    id("com.android.application")
    // id("org.jetbrains.kotlin.android") // descomente se usar Kotlin
}

android {
    namespace = "com.example.java21demo"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.java21demo"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        // VERSION_21 é uma ótima escolha moderna.
        // Para máxima compatibilidade com o runtime Android, VERSION_17 ainda é a mais segura.
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    // Se usar Kotlin:
    // kotlinOptions {
    //     jvmTarget = "21"
    // }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

// Toolchain (recomendado) — o Gradle usa/baixa um JDK 21 automaticamente
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

dependencies {
    // Adicione suas dependências aqui
}
