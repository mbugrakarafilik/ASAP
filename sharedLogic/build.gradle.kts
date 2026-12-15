import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget
import java.io.File

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.kotlinxSerialization)
}

kotlin {
    listOf(
        iosArm64(),
        iosX64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "SharedLogic"
            isStatic = true
        }
    }
    android {
        namespace = "com.asap.app.sharedlogic"
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }
        androidResources {
            enable = true
        }
        withHostTest {
            isIncludeAndroidResources = true
        }
    }
    sourceSets {
        commonMain.dependencies {
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.kotlinx.coroutines.core)
            implementation(libs.koin.core)
        }
        androidMain.dependencies {
            implementation(libs.ktor.client.okhttp)
            implementation(libs.koin.android)
        }
        iosMain.dependencies {
            implementation(libs.ktor.client.darwin)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}

afterEvaluate {
    val embedTask = tasks.findByName("embedAndSignAppleFrameworkForXcode")
        ?: tasks.create("embedAndSignAppleFrameworkForXcode")

    embedTask.notCompatibleWithConfigurationCache("Custom KMP task for Xcode framework embedding")

    val mode = System.getenv("CONFIGURATION") ?: "Debug"
    val sdkName = System.getenv("SDK_NAME") ?: "iphonesimulator"
    val archs = System.getenv("ARCHS") ?: "x86_64"

    val targetName = when {
        sdkName.startsWith("iphoneos") -> "iosArm64"
        archs.contains("arm64") && sdkName.contains("simulator") -> "iosSimulatorArm64"
        else -> "iosX64"
    }

    val target = kotlin.targets.findByName(targetName) as? KotlinNativeTarget
    val framework = target?.binaries?.findFramework(mode)

    if (framework != null) {
        embedTask.dependsOn(framework.linkTaskProvider)
        embedTask.doLast {
            val outputFile = framework.outputFile
            val builtProductsDir = System.getenv("BUILT_PRODUCTS_DIR")
                ?: System.getenv("CONFIGURATION_BUILD_DIR")
                ?: System.getenv("TARGET_BUILD_DIR")

            if (builtProductsDir != null && outputFile.exists()) {
                val destDir = File(builtProductsDir)
                destDir.mkdirs()
                val targetFile = File(destDir, outputFile.name)
                if (targetFile.exists()) {
                    targetFile.deleteRecursively()
                }
                outputFile.copyRecursively(targetFile, overwrite = true)
            }
        }
    }
}
