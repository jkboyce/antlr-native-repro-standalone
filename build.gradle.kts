//
// build.gradle.kts
//
// ANTLR-INDEPENDENT variant of https://github.com/jkboyce/antlr-native-repro.
//
// This has NO dependency on antlr-kotlin: no `com.strumenta.antlr-kotlin`
// codegen plugin, no `com.strumenta:antlr-kotlin-runtime` library. Instead,
// the relevant antlr-kotlin-runtime source files (from v1.0.13) and the
// already-generated lexer/parser for the minimal 5-rule grammar from the
// original repro are vendored directly as plain Kotlin source under
// src/commonMain/kotlin. The only external dependency is the Kotlin
// Multiplatform plugin itself.
//
// Useful commands:
// - `./gradlew runReleaseExecutableMacosArm64`  -- expected to CRASH
// - `./gradlew runDebugExecutableMacosArm64`    -- expected to SUCCEED
// - `./gradlew runJvm`                          -- expected to SUCCEED (JVM is unaffected)
//

plugins {
    kotlin("multiplatform") version "2.3.21"
}

repositories {
    mavenCentral()
}

kotlin {
    jvm()

    macosArm64 {
        binaries {
            executable {
                entryPoint = "repro.main"
            }
        }
    }

    sourceSets {
        commonMain {
            dependencies {
                // Only non-ANTLR external dependency: used by the vendored
                // runtime's Synchronized.kt for DFA-cache locking.
                implementation("org.jetbrains.kotlinx:atomicfu:0.33.0")
            }
        }
    }
}

val jvmMainCompilation = kotlin.targets.getByName("jvm").compilations.getByName("main")

tasks.register<JavaExec>("runJvm") {
    group = "application"
    description = "Runs the repro on the JVM target (expected to always succeed)"
    dependsOn(jvmMainCompilation.compileAllTaskName)
    mainClass.set("repro.MainKt")
    classpath = files(jvmMainCompilation.output.allOutputs) + configurations.getByName("jvmRuntimeClasspath")
}
