import org.jetbrains.kotlin.gradle.dsl.KotlinVersion

plugins {
    alias(libs.plugins.kotlinMultiplatform)
}

kotlin {
    // Apply compiler options to all source sets
    compilerOptions {
        apiVersion = KotlinVersion.KOTLIN_2_4
        languageVersion = KotlinVersion.KOTLIN_2_4
    }


    js {
        // Apparently generating TypeScript definitions may help with interop and IDE debugging/support
        generateTypeScriptDefinitions()

        // this compilerOptions block applies ONLY to the JS source set
        compilerOptions {
            // Target ES2015 for modern JavaScript features
            target = "es2015"

            // Use CommonJS module format for Obsidian plugin compatibility
            // This is one of the official ways per https://kotlinlang.org/docs/js-modules.html
            // an alternative to this is to write `js.useCommonJs()` outside of `compilerOptions`
            moduleKind = org.jetbrains.kotlin.gradle.dsl.JsModuleKind.MODULE_COMMONJS
        }

        // Obsidian is an electron application
        // so node seems like a decent choice
        nodejs {
        }
    }
}
