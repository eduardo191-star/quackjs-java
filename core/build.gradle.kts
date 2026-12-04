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
    coordinates("io.github.eduardo191-star", "quackjs-java", project.version.toString())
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
