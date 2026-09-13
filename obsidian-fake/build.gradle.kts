
plugins {
    id("javascript-build")
}

kotlin {
	js {
		// Set the module name to "obsidian" so it can be required as require("obsidian")
		outputModuleName = "obsidian"

		// Generate a library (not executable)
		binaries.library()
	}

	sourceSets {
		jsMain {
			dependencies {
				api(kotlin("stdlib-js"))
				// Depend on obsidian-api for external declarations
				api(project(":obsidian-api"))
			}
		}
	}
}
