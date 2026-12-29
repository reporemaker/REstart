import com.android.build.api.dsl.ApplicationExtension
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
}

// =========================
//   Version configuration
// =========================

val major = 1
val minor = 3
val patch = 0
val build = 1

val baseVersionName = "$major.$minor.$patch Build $build"

val baseVersionCode =
    (String.format("%02d", major) +
            String.format("%02d", minor) +
            String.format("%02d", patch) +
            String.format("%02d", build)).toInt()

// =========================
//   Android configuration
// =========================

// Every configuration is locked (app/gradle.lockfile) so a transitive version cannot move unnoticed.
// Refresh with: ./gradlew app:dependencies --write-locks
dependencyLocking { lockAllConfigurations() }

extensions.configure<ApplicationExtension>("android") {

    namespace = "ch.remaker.restart"

    compileSdk = 37

    defaultConfig {
        minSdk = 28
        targetSdk = 37
        versionCode = baseVersionCode
        versionName = baseVersionName
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    flavorDimensions += "channel"

    productFlavors {
        create("prod") {
            dimension = "channel"
            applicationId = "ch.remaker.restart"
            resValue("string", "app_name", "RE*start")
        }

        create("beta") {
            dimension = "channel"
            applicationId = "ch.remaker.restart.beta"
            versionNameSuffix = "-beta"
            resValue("string", "app_name", "RE*start Beta")
        }

        create("alpha") {
            dimension = "channel"
            applicationId = "ch.remaker.restart.alpha"
            versionNameSuffix = "-alpha"
            resValue("string", "app_name", "RE*start Alpha")
        }

        create("nightly") {
            dimension = "channel"
            applicationId = "ch.remaker.restart.nightly"
            versionNameSuffix = "-nightly"
            resValue("string", "app_name", "RE*start Nightly")
        }
    }

    signingConfigs {
        val keystoreFile = rootProject.file("app/restart.jks")

        // Signing secrets come from the environment, a Gradle property, or app/keystore.properties
        // (ignored by git) when building on this machine.
        val localSecrets = Properties().apply {
            val file = rootProject.file("app/keystore.properties")
            if (file.exists()) file.inputStream().use { load(it) }
        }
        fun secret(name: String): String? =
            System.getenv(name)
                ?: project.findProperty(name) as String?
                ?: localSecrets.getProperty(name)

        val names = listOf("KEY_STORE_PASSWORD", "KEY_ALIAS", "KEY_PASSWORD")
        // Only where the key is: F-Droid and CI build the same release unsigned, and the result is
        // compared with the signed APK (reproducible build)
        if (keystoreFile.exists() && names.all { secret(it) != null }) {
            println("Using keystore: ${keystoreFile.absolutePath} (${keystoreFile.length()} bytes)")
            create("release") {
                storeFile = keystoreFile
                storePassword = secret("KEY_STORE_PASSWORD")
                keyAlias = secret("KEY_ALIAS")
                keyPassword = secret("KEY_PASSWORD")
            }
        } else {
            println("No release key here: the release APK is built unsigned")
        }
    }

    buildTypes {
        getByName("debug") {
            isDebuggable = true
            isMinifyEnabled = false
            applicationIdSuffix = ".debug"
            signingConfig = signingConfigs["debug"]

            resValue("string", "app_version", baseVersionName)
            resValue("string", "app_name", "RE*start Debug")
            resValue("string", "empty", "")
        }

        getByName("release") {
            isMinifyEnabled = true
            isShrinkResources = true

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )

            signingConfig = signingConfigs.findByName("release")

            resValue("string", "app_version", baseVersionName)
            resValue("string", "empty", "")
        }
    }

    buildFeatures {
        compose = true
        viewBinding = true
        buildConfig = true
        resValues = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    lint {
        abortOnError = false
    }

    packaging {
        jniLibs {
            keepDebugSymbols.add("libandroidx.graphics.path.so")
        }
    }

    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }
}


// =========================
//   KSP
// =========================

ksp {
    arg("room.schemaLocation", "$projectDir/schemas")
}

// =========================
//   Dependencies
// =========================

dependencies {
    implementation(libs.core.ktx)
    implementation(libs.appcompat)
    implementation(libs.recyclerview)
    implementation(libs.activity.ktx)
    implementation(libs.palette.ktx)
    implementation(libs.material)
    implementation(libs.viewpager2)
    implementation(libs.activity)

    implementation(libs.lifecycle.viewmodel.ktx)
    implementation(libs.lifecycle.process)

    implementation(libs.navigation.fragment.ktx)
    implementation(libs.navigation.ui.ktx)

    implementation(libs.constraintlayout)
    implementation(libs.activity.compose)

    implementation(libs.compose.material)
    implementation(libs.compose.android)
    implementation(libs.compose.animation)
    implementation(libs.compose.ui)
    implementation(libs.compose.foundation)
    debugImplementation(libs.compose.ui.tooling)

    implementation(libs.biometric)
    implementation(libs.kotlinx.coroutines.android)

    implementation(libs.moshi)
    implementation(libs.moshi.ktx)
    ksp(libs.moshi.codegen)

    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    ksp(libs.room.compiler)

    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.espresso.contrib)
    androidTestImplementation(libs.espresso.idling.resource)

    androidTestImplementation(libs.test.runner)
    androidTestImplementation(libs.test.rules)
    androidTestImplementation(libs.test.core.ktx)

    androidTestImplementation(libs.ui.test.junit4)
    debugImplementation(libs.ui.test.manifest)

    debugImplementation(libs.fragment.testing)
    androidTestImplementation(libs.navigation.testing)

    testImplementation(libs.junit)
}
