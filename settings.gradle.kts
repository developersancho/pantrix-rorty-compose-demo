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
        // Local Pantrix build (`./gradlew publishFusedMavenLocal …` in pantrix-sdk-android): checked
        // first, so a `-local` version resolves from ~/.m2 and a released one falls through to the address below.
        mavenLocal {
            content { includeGroupByRegex("com\\.pantrix.*") }
        }
        // Pantrix SDK + its Gradle plugin. It has to be in BOTH blocks: the plugin resolves through
        // `pluginManagement` and the libraries through `dependencyResolutionManagement`, so
        // declaring it in one place leaves the other half unresolvable.
        maven {
            url = uri("https://maven.pantrixapp.com")
            // Not decoration: without the filter Gradle asks this address for EVERY
            // dependency before falling through to Central.
            content { includeGroupByRegex("com\\.pantrix.*") }
        }
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // Local Pantrix build (`./gradlew publishFusedMavenLocal …` in pantrix-sdk-android): checked
        // first, so a `-local` version resolves from ~/.m2 and a released one falls through to the address below.
        mavenLocal {
            content { includeGroupByRegex("com\\.pantrix.*") }
        }
        // The other half — see the comment in `pluginManagement` above.
        maven {
            url = uri("https://maven.pantrixapp.com")
            content { includeGroupByRegex("com\\.pantrix.*") }
        }
    }
}

rootProject.name = "pantrix-rorty-compose-demo"
include(":app")
 