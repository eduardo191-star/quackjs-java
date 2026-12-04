import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.library")
    id("com.vanniktech.maven.publish") version "0.37.0"
}

android {
    namespace = "meow.nyx.quackjs"
    compileSdk = 36

    defaultConfig {
        minSdk = 26
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    group = "io.github.eduardo191-star"

mavenPublishing {
    publishToMavenCentral()
    signAllPublications()

    pom {
        name = "QuackJS Java"
        description = "Java-only YouTube player signature deciphering and n transforms for Android"
        url = "https://github.com/eduardo191-star/quackjs-java"

        licenses {
            license {
                name = "GNU General Public License, version 3 only"
                url = "https://www.gnu.org/licenses/gpl-3.0.html"
            }
        }
        scm {
            url = "https://github.com/eduardo191-star/quackjs-java"
            connection = "scm:git:https://github.com/eduardo191-star/quackjs-java.git"
        }
        developers {
            developer {
                id = "eduardo191-star"
                name = "eduardo191-star"
            }
        }
    }
}
}

dependencies {
    compileOnly("androidx.annotation:annotation-jvm:1.9.1")
}

publishing {
    publications {
        register<MavenPublication>("release") {
            groupId = "app.morphe"
            artifactId = "quackjs-java"
            version = project.version.toString()

            pom {
                name = "QuackJS Java"
                description = "Java-only YouTube player signature deciphering and n transforms for Android"
                url = "https://github.com/MorpheApp/quackjs-java"

                licenses {
                    license {
                        name = "GNU General Public License, version 3 only"
                        url = "https://www.gnu.org/licenses/gpl-3.0.html"
                    }
                }
                scm {
                    url = "https://github.com/MorpheApp/quackjs-java"
                    connection = "scm:git:https://github.com/MorpheApp/quackjs-java.git"
                }
            }

            // Applies the component for the release build variant
            afterEvaluate {
                from(components["release"])
            }
        }
    }
    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/MorpheApp/quackjs-java")

            credentials {
                username = System.getenv("GITHUB_ACTOR")
                password = System.getenv("GITHUB_TOKEN")
            }
        }
    }
}

// AGP puts the javadoc jar in intermediates; make signing an explicit dependency of publishing
tasks.configureEach {
    if (name.startsWith("publish") && name.endsWith("ToMavenCentralRepository")) {
        dependsOn(tasks.matching { it.name.startsWith("sign") && it.name.contains("Publication") })
    }
}
