import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
}

// 本地开发：项目根目录的 keystore.properties（已被 .gitignore 忽略）
// CI：没有该文件时回退到 RELEASE_* 环境变量
val keystoreProperties = Properties().apply {
    val file = rootProject.file("keystore.properties")
    if (file.exists()) {
        file.inputStream().use { load(it) }
    }
}

android {
    namespace = "me.jegxiao.honortoolbox"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "me.jegxiao.honortoolbox"
        minSdk = 24
        targetSdk = 37
        versionCode = 6
        versionName = "1.5"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        // release 构建为 false；debug 构建在下面按实际签名覆盖。
        buildConfigField("boolean", "DEBUG_RELEASE_SIGNED", "false")
    }

    signingConfigs {
        create("release") {
            val keystorePath = keystoreProperties.getProperty("storeFile")
                ?: System.getenv("RELEASE_KEYSTORE_PATH")
            val storePasswordValue = keystoreProperties.getProperty("storePassword")
                ?: System.getenv("RELEASE_KEYSTORE_PASSWORD")
            val keyAliasValue = keystoreProperties.getProperty("keyAlias")
                ?: System.getenv("RELEASE_KEY_ALIAS")
            val keyPasswordValue = keystoreProperties.getProperty("keyPassword")
                ?: System.getenv("RELEASE_KEY_PASSWORD")

            if (!keystorePath.isNullOrBlank() &&
                !storePasswordValue.isNullOrBlank() &&
                !keyAliasValue.isNullOrBlank() &&
                !keyPasswordValue.isNullOrBlank()
            ) {
                storeFile = file(keystorePath)
                storePassword = storePasswordValue
                keyAlias = keyAliasValue
                keyPassword = keyPasswordValue
            }
        }
    }

    val releaseSigning = signingConfigs.findByName("release")
        ?.takeIf { it.storeFile != null }

    buildTypes {
        debug {
            // Android Studio 的 Run 默认构建 debug；存在专用 keystore 时也使用它，
            // 这样本地 debug 包和 GitHub release 包同签名，可互相覆盖升级。
            releaseSigning?.let { signingConfig = it }
            buildConfigField(
                "boolean",
                "DEBUG_RELEASE_SIGNED",
                if (releaseSigning != null) "true" else "false"
            )
        }
        release {
            releaseSigning?.let { signingConfig = it }

            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    buildFeatures {
        buildConfig = true
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    implementation(libs.shizuku.api)
    implementation(libs.shizuku.provider)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}