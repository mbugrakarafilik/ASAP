import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget
import org.jetbrains.kotlin.gradle.plugin.mpp.Framework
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
        compileSdk {
            version = release(libs.versions.android.compileSdk.get().toInt()) {
                minorApiLevel = libs.versions.android.compileSdkMinor.get().toInt()
            }
        }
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
    if (tasks.findByName("embedAndSignAppleFrameworkForXcode") == null) {
        tasks.register("embedAndSignAppleFrameworkForXcode") {
            notCompatibleWithConfigurationCache("Custom KMP task for Xcode framework embedding")

            val sdkName = System.getenv("SDK_NAME") ?: "iphonesimulator"
            val archs = System.getenv("ARCHS") ?: "x86_64"
            val configName = System.getenv("CONFIGURATION") ?: "Debug"

            val targetName = when {
                sdkName.startsWith("iphoneos") -> "iosArm64"
                archs.contains("arm64") && sdkName.contains("simulator") -> "iosSimulatorArm64"
                else -> "iosX64"
            }

            val framework = kotlin.targets
                .filterIsInstance<KotlinNativeTarget>()
                .filter { it.name.equals(targetName, ignoreCase = true) }
                .flatMap { it.binaries }
                .filterIsInstance<Framework>()
                .firstOrNull { it.buildType.name.equals(configName, ignoreCase = true) }

            if (framework != null) {
                dependsOn(framework.linkTaskProvider)
                doLast {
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
    }
}
