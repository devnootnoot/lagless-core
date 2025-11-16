plugins {
    id("java")
}

group = "me.nootnoot"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    compileOnly("org.projectlombok:lombok:1.18.32")
    annotationProcessor("org.projectlombok:lombok:1.18.32")
    implementation("com.google.code.gson:gson:2.7")
    implementation("redis.clients:jedis:6.0.0-beta1")
}

