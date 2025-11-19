plugins {
    `java-library`
    `maven-publish`
    id("com.github.johnrengelman.shadow") version "8.1.1"
}


subprojects {
    repositories {
        mavenCentral()
        maven("https://papermc.io/repo/repository/maven-public/")
        maven("https://jitpack.io")
        maven("https://oss.sonatype.org/content/groups/public/")
        maven("https://repo.extendedclip.com/content/repositories/placeholderapi/")
        maven("https://repo.codemc.io/repository/maven-releases/")
        maven("https://maven.citizensnpcs.co/repo")
        maven("https://mvn.lumine.io/repository/maven-public/")
        maven("https://repo.bluecolored.de/releases")
    }
}


java {
    sourceCompatibility = JavaVersion.VERSION_21
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
    }
}




tasks.register("buildSpigot") {
    group = "build"
    description = "Builds the spigot plugin with all dependencies"
    outputs.upToDateWhen { false }

    dependsOn(":core-spigot:shadowJar")
}


tasks.register("buildVelocity") {
    group = "build"
    description = "Builds the velocity plugin with all dependencies"
    outputs.upToDateWhen { false }

    dependsOn(":core-velocity:shadowJar")
}

