pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        // mavenLocal()
        google()
        mavenCentral()
    }
    versionCatalogs {
        create("appCoreLibs") {
            from(files("appCore/gradle/appcoreLibs.versions.toml"))
        }
    }
}

rootProject.name = "HexagonApp"
include(":app")
include(":appCore")
include(":appCore:data")
include(":appCore:domain")
include(":appCore:di")
include(":appCore:presentation")
include(":appCore:platform")
