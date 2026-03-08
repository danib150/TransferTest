plugins {
    id("java")
}

group = "it.dbruni.lunar"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()

    maven("https://maven.pkg.github.com/Electroid/SportPaper") {
        name = "SportPaper"
        credentials {
            username = project.findProperty("gpr.user")?.toString()
            password = project.findProperty("gpr.key")?.toString()
        }
    }

    maven {
        name = "lunarclient"
        url = uri("https://repo.lunarclient.dev")
    }


}

dependencies {
    compileOnly("com.lunarclient:apollo-api:1.2.3")
    compileOnly("com.lunarclient:apollo-extra-adventure4:1.2.3")
    compileOnly("app.ashcon:sportpaper:1.8.8-R0.1-SNAPSHOT")
}

tasks.test {
    useJUnitPlatform()
}