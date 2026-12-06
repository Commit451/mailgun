plugins {
    `java-library`
    `maven-publish`
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ben.manes.versions)
}

group = "com.commit451.mailgun"
version = "1.2.0"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    api(libs.rxjava3)
    api(libs.okhttp)
    api(libs.moshi)
    api(libs.moshi.kotlin)
    api(libs.ehhttp)

    testImplementation(libs.junit)
    testImplementation(libs.mockwebserver)
    testImplementation(libs.guava)
}

tasks.test {
    useJUnit()
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}
