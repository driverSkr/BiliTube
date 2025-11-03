import java.util.UUID

// 声明项目依赖的各种 Gradle 插件，启用相应的功能支持
plugins {
    alias(libs.plugins.android.application)     // Android 应用插件，用于构建 APK
    alias(libs.plugins.kotlin.android)          // Kotlin Android 支持
    alias(libs.plugins.kotlin.compose)          // Jetpack Compose 支持
    kotlin("plugin.serialization")              // Kotlin 序列化插件，用于 JSON 解析
    alias(libs.plugins.ksp)                     // Kotlin 符号处理，用于代码生成
    alias(libs.plugins.androidx.room)           // Room 数据库插件
}

android {
    namespace = "com.ethan.bilitube"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.ethan.bilitube"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            versionNameSuffix = UUID.randomUUID().toString().substring(2..5)    // 为版本名添加随机后缀
            isMinifyEnabled = false         // 关闭代码混淆
            isShrinkResources = false       // 关闭资源缩减
            proguardFiles(                  // 混淆规则文件
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11        // Java 源代码兼容版本
        targetCompatibility = JavaVersion.VERSION_11        // 生成的字节码目标版本
    }
    kotlinOptions {
        jvmTarget = "11"        // Kotlin 编译目标 JVM 版本
    }
    buildFeatures {
        compose = true          // 启用 Jetpack Compose UI 框架
        buildConfig = true      // 启用 BuildConfig 类生成，用于配置不同构建变体
    }

    // Room 数据库生成的 SQL 架构文件保存位置，用于版本迁移。
    room {
        schemaDirectory("$projectDir/schemas")      // 指定数据库架构导出目录
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    implementation(libs.androidx.material.icons.extended)

    implementation(libs.bundles.media3)
    implementation(libs.bundles.lifecycle)

    implementation(libs.core)
    implementation(libs.kotlinx.datetime)

    implementation(libs.bundles.ktor.client)
    implementation(libs.bundles.koin)

    implementation(libs.bundles.coil)
    implementation(libs.bundles.paging)
    implementation(libs.bundles.datastore)
    implementation(libs.androidx.navigation.compose)

    implementation(libs.kotlinx.serialization.json)

    implementation(libs.androidx.palette)

    implementation(libs.lottie.compose)
    implementation(libs.bundles.adaptive.layout)

//    implementation(libs.ffmpeg.kit.full)

    ksp(libs.androidx.room.compiler)
    implementation(libs.bundles.room)
    implementation(libs.sensebot)
    implementation(libs.reorderable)
    implementation(libs.androidx.constraintlayout.compose)
    implementation(libs.conscrypt.android)
    implementation(project(":bili_sdk"))
//    implementation(project(":common_ui_core"))
    implementation(project(":feature_annotations"))
}