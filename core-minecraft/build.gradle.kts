plugins {
    id("java")
}

group = "me.nootnoot"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":core-common"))
    implementation(project(":api-userdata"))
    compileOnly("org.projectlombok:lombok:1.18.32")
    annotationProcessor("org.projectlombok:lombok:1.18.32")
    implementation("org.json:json:20230227")
    implementation("com.google.code.gson:gson:2.13.2")
    implementation("net.kyori:adventure-text-minimessage:4.25.0")
}

tasks.test {
    useJUnitPlatform()
}