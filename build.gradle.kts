plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation ("io.rest-assured:rest-assured:6.0.0")
    // https://mvnrepository.com/artifact/junit/junit
    testImplementation("junit:junit:4.4")
    testRuntimeOnly ("org.junit.platform:junit-platform-launcher")

}

tasks.test {
    useJUnitPlatform()
    testLogging {
        showStandardStreams = true
        events ("passed", "skipped", "failed" )

    }
}