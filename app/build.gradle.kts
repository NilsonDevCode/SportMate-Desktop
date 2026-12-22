import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation(libs.compose.runtime)
    implementation(libs.compose.foundation)
    implementation(libs.compose.material3)
    implementation(libs.compose.ui)
    implementation(libs.compose.components.resources)
    implementation(libs.compose.uiToolingPreview)
    implementation(libs.androidx.lifecycle.viewmodelCompose)
    implementation(libs.androidx.lifecycle.runtimeCompose)
    implementation(libs.kotlinx.coroutinesCore)
    implementation(libs.kotlinx.coroutinesSwing)
    implementation(libs.retrofit.core)
    implementation(libs.retrofit.serialization)
    implementation(libs.okhttp.core)
    implementation(libs.zxing.core)
    implementation(libs.jna.platform)
    implementation(libs.kotlinx.serializationJson)
    testImplementation(libs.okhttp.mockwebserver)

    testImplementation(libs.kotlin.test)
    testImplementation(kotlin("test-junit"))
    testImplementation(libs.kotlinx.coroutinesTest)
}

tasks.test {
    useJUnit()
}

compose.resources {
    packageOfResClass = "com.sportmate.desktop.generated.resources"
    customDirectory(
        sourceSetName = "main",
        directoryProvider = provider { layout.projectDirectory.dir("src/main/composeResources") },
    )
}

val sportMateVersion = "1.0.0"

tasks.processResources {
    val applicationVersion = sportMateVersion

    inputs.property("sportMateVersion", applicationVersion)

    filesMatching("sportmate-version.properties") {
        expand(mapOf("version" to applicationVersion))
    }
}

compose.desktop {
    application {
        mainClass = "com.sportmate.desktop.MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Msi)
            packageName = "com.sportmate.desktop"
            packageVersion = sportMateVersion
        }
    }
}

tasks.register<JavaExec>("backendSmoke") {
    group = "verification"
    description = "Explicit read-only connectivity check against SportMate backend"
    dependsOn(tasks.named("testClasses"))
    classpath = sourceSets["test"].runtimeClasspath
    mainClass.set("com.sportmate.desktop.data.remote.BackendSmokeKt")
    javaLauncher.set(javaToolchains.launcherFor { languageVersion.set(JavaLanguageVersion.of(21)) })
}
