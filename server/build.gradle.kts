plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.ktor)
    application
}

group = "com.example.demo"
version = "1.0.0"
application {
    mainClass.set("com.example.demo.ApplicationKt")

    val isDevelopment: Boolean = project.ext.has("development")
    applicationDefaultJvmArgs = listOf("-Dio.ktor.development=$isDevelopment")
}

dependencies {
    implementation(projects.shared)
    implementation(libs.logback)
//    implementation(libs.ktor.serverCore)
    implementation(libs.ktor.serverNetty)

    implementation("io.ktor:ktor-client-core-jvm:3.5.1")
    implementation("io.ktor:ktor-client-apache5:3.5.1")
    implementation("io.ktor:ktor-server-auth:3.5.1")

    testImplementation(libs.ktor.serverTestHost)
    testImplementation(libs.kotlin.testJunit)
//    // Server dependencies
//    implementation("io.ktor:ktor-server-core:3.5.0")
//    implementation("io.ktor:ktor-server-netty:3.5.0")
//    implementation("io.ktor:ktor-server-auth:3.5.0")
//    implementation("io.ktor:ktor-server-auth-oauth:3.5.0")

    // Client dependencies

//    implementation("io.ktor:ktor-client-cio:3.5.0")  // For CIO
}
kotlin {
    jvmToolchain(17)
}
