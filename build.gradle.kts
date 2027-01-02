plugins {
    kotlin("jvm") version "2.2.20"
    application
}

group = "com.xfc-arch"
version = "0.4"

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.xfc-arch:codegen-core:$version")
    implementation("com.xfc-arch:spring-agents:$version")
    implementation(kotlin("reflect"))

    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}

// Java Sample executions
tasks.register<JavaExec>("JavaSample1") {
    group = "application"
    description = "Java Sample1"
    mainClass = "JavaSample1Kt"
    classpath = sourceSets.main.get().runtimeClasspath
}

tasks.register<JavaExec>("JavaSample2") {
    group = "application"
    description = "Java Sample2"
    mainClass = "JavaSample2Kt"
    classpath = sourceSets.main.get().runtimeClasspath
}

tasks.register<JavaExec>("JavaSample3") {
    group = "application"
    description = "Java Sample2"
    mainClass = "JavaSample2Kt"
    classpath = sourceSets.main.get().runtimeClasspath
}

tasks.register<JavaExec>("JavaSample4") {
    group = "application"
    description = "Java Sample2"
    mainClass = "JavaSample2Kt"
    classpath = sourceSets.main.get().runtimeClasspath
}

tasks.register<JavaExec>("JavaSample5") {
    group = "application"
    description = "Java Sample2"
    mainClass = "JavaSample2Kt"
    classpath = sourceSets.main.get().runtimeClasspath
}

// Kotlin Sample executions
tasks.register<JavaExec>("KotlinSample1") {
    group = "application"
    description = "Kotlin Sample1"
    mainClass = "KotlinSample1Kt"
    classpath = sourceSets.main.get().runtimeClasspath
}

tasks.register<JavaExec>("KotlinSample2") {
    group = "application"
    description = "Kotlin Sample2"
    mainClass = "KotlinSample2Kt"
    classpath = sourceSets.main.get().runtimeClasspath
}

tasks.register<JavaExec>("KotlinSample3") {
    group = "application"
    description = "Kotlin Sample3"
    mainClass = "KotlinSample3Kt"
    classpath = sourceSets.main.get().runtimeClasspath
}

tasks.register<JavaExec>("KotlinSample4") {
    group = "application"
    description = "Kotlin Sample2"
    mainClass = "KotlinSample2Kt"
    classpath = sourceSets.main.get().runtimeClasspath
}

tasks.register<JavaExec>("KotlinSample5") {
    group = "application"
    description = "Kotlin Sample2"
    mainClass = "KotlinSample2Kt"
    classpath = sourceSets.main.get().runtimeClasspath
}

// TypeScript Sample executions
tasks.register<JavaExec>("TypescriptSample1") {
    group = "application"
    description = "Typescript Sample1"
    mainClass = "TsSample1Kt"
    classpath = sourceSets.main.get().runtimeClasspath
}

tasks.register<JavaExec>("TypescriptSample2") {
    group = "application"
    description = "Typescript Sample2"
    mainClass = "TsSample2Kt"
    classpath = sourceSets.main.get().runtimeClasspath
}

tasks.register<JavaExec>("TypescriptSample3") {
    group = "application"
    description = "Typescript Sample2"
    mainClass = "TsSample2Kt"
    classpath = sourceSets.main.get().runtimeClasspath
}

tasks.register<JavaExec>("TypescriptSample4") {
    group = "application"
    description = "Typescript Sample2"
    mainClass = "TsSample2Kt"
    classpath = sourceSets.main.get().runtimeClasspath
}

tasks.register<JavaExec>("TypescriptSample5") {
    group = "application"
    description = "Typescript Sample2"
    mainClass = "TsSample2Kt"
    classpath = sourceSets.main.get().runtimeClasspath
}

tasks.register<Jar>("codegenFatJar") {
    description = "jar with runtime dependencies"
    archiveClassifier = "fat"
    duplicatesStrategy = DuplicatesStrategy.INCLUDE

    from(sourceSets.main.get().output)

    dependsOn(configurations.runtimeClasspath)
    from({
        configurations.runtimeClasspath.get().filter { it.name.endsWith("jar") }.map { zipTree(it) }
    })
}