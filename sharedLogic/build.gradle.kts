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

tasks.register("packForXcode", Sync::class) {
    val mode = System.getenv("CONFIGURATION") ?: "DEBUG"
    val sdkName = System.getenv("SDK_NAME") ?: "iphonesimulator"
    val archs = System.getenv("ARCHS") ?: "x86_64"

    val targetName = when {
        sdkName.startsWith("iphoneos") -> "iosArm64"
        archs.contains("arm64") && sdkName.contains("simulator") -> "iosSimulatorArm64"
        else -> "iosX64"
    }

    val target = kotlin.targets.getByName<KotlinNativeTarget>(targetName)
    val framework = target.binaries.getFramework(mode)

    dependsOn(framework.linkTaskProvider)
    inputs.property("mode", mode)
    inputs.property("target", targetName)

    from({ framework.outputDirectory })
    into(File(layout.buildDirectory.asFile.get(), "xcode-frameworks"))
}

tasks.named("embedAndSignAppleFrameworkForXcode") {
    dependsOn("packForXcode")
    doLast {
        val builtProductsDir = System.getenv("BUILT_PRODUCTS_DIR")
        if (builtProductsDir != null) {
            val sourceDir = File(layout.buildDirectory.asFile.get(), "xcode-frameworks/SharedLogic.framework")
            if (sourceDir.exists()) {
                val destDir = File(builtProductsDir)
                destDir.mkdirs()
                sourceDir.copyRecursively(File(destDir, "SharedLogic.framework"), overwrite = true)
            }
        }
    }
}
