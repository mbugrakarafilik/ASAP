import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget
import org.jetbrains.kotlin.gradle.plugin.mpp.Framework
import java.io.File

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinxSerialization)
}

kotlin {
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    listOf(
        iosArm64(),
        iosX64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "SharedUI"
            isStatic = true
            export(project(":sharedLogic"))
        }
    }

    sourceSets {
        commonMain.dependencies {
            api(project(":sharedLogic"))

            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)

            implementation(libs.kotlinx.coroutines.core)
            implementation(libs.koin.core)
        }
        androidMain.dependencies {
            implementation(libs.androidx.activity.compose)
            implementation(libs.koin.android)
            implementation(libs.koin.androidx.compose)
        }
        iosMain.dependencies {
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}

android {
    namespace = "com.asap.app.sharedui"
    compileSdk = libs.versions.android.compileSdk.get().toInt()
    defaultConfig {
        minSdk = libs.versions.android.minSdk.get().toInt()
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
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
