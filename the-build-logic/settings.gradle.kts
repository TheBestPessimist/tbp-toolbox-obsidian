rootProject.name = "the-build-logic"

/*
this is needed because GRADLE FUCKING SUCKS and an included build cannot use versions catalog
- https://github.com/gradle/gradle/issues/28371#issuecomment-1982697006
- https://github.com/gradle/gradle/issues/15383
*/
plugins {
    id("dev.panuszewski.typesafe-conventions") version "0.11.1"
}

typesafeConventions {
    conventionCatalog {
        // name of the version catalog that will contain convention plugins
        catalogName = "libs"
    }
}
