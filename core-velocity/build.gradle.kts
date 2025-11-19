plugins {
    id("java")
    `maven-publish`
    id("com.github.johnrengelman.shadow") version "8.1.1"
}

group = "me.nootnoot"
version = "1.0"

repositories {
    mavenCentral()
    mavenLocal()
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    implementation(project(":core-common"))
    implementation(project(":core-minecraft"))
    implementation(project(":api-userdata"))
    implementation(project(":api-minigames"))
    implementation(project(":api-cosmetics"))
    implementation(project(":database-mongodb"))
    implementation(project(":database-redisson"))
    compileOnly("org.projectlombok:lombok:1.18.32")
    annotationProcessor("org.projectlombok:lombok:1.18.32")
    compileOnly("com.velocitypowered:velocity-api:3.4.0-SNAPSHOT")
    annotationProcessor("com.velocitypowered:velocity-api:3.4.0-SNAPSHOT")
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

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.withType<Javadoc> {
    options.encoding = "UTF-8"
}

tasks.withType<Jar>().configureEach {
    destinationDirectory.set(rootProject.layout.projectDirectory.dir("out"))
}
