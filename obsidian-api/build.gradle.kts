plugins {
    id("javascript-build")
}

kotlin {
    js {
        // This is just an API definition library, not a runnable module
        // We don't set outputModuleName because this won't be compiled to a standalone module

        // This is a library of external declarations only
        binaries.library()

    }

    sourceSets {
        jsMain {
            dependencies {
                api(kotlin("stdlib-js"))
                npmDev("obsidian", "latest")
                npmDev("@codemirror/state", "6.5.0")
                npmDev("@codemirror/view", "6.38.1")
                npmDev("moment", "2.30.1")
            }
        }
    }
}
