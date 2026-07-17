
plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(ktorLibs.plugins.ktor)
}

group = "com.example.ex_libris_server"
version = "1.0.0-SNAPSHOT"

application {
    // Updated main class to the project package
    mainClass.set("com.example.ex_libris_server.MainKt") // ApplicationKt
}
//application {
//    mainClass = "io.ktor.server.netty.EngineMain"
//}

kotlin {
    jvmToolchain(21)
}
dependencies {
    implementation(ktorLibs.server.config.yaml)
    implementation(ktorLibs.server.core)
    implementation(ktorLibs.server.netty)
    implementation(libs.logback.classic)

    testImplementation(kotlin("test"))
    testImplementation(ktorLibs.server.testHost)
}
