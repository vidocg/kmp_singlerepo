package com.example.demo

import io.ktor.http.HttpMethod
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.client.HttpClient
import io.ktor.client.engine.apache5.Apache5
import io.ktor.server.auth.Authentication
import io.ktor.server.auth.OAuthServerSettings
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.oauth

fun main() {
    embeddedServer(Netty, port = SERVER_PORT, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {

    val httpClient = HttpClient(Apache5);

    // 2. Install Authentication plugin HERE
    install(Authentication) {
        oauth("auth-oauth-google-web") {
            urlProvider = { "http://localhost:8080/callback" }
            settings = OAuthServerSettings.OAuth2ServerSettings(
                name = "google",
                authorizeUrl = "https://accounts.google.com/o/oauth2/auth",
                accessTokenUrl = "https://accounts.google.com/o/oauth2/token",
                requestMethod = HttpMethod.Post,
                defaultScopes = listOf("https://www.googleapis.com/auth/userinfo.profile"),
                extraAuthParameters = listOf("access_type" to "offline")
            )
            client = httpClient
        }
//        oauth("auth-oauth-google-android") {
//            urlProvider = { "android://auth/callback" }
//            settings = OAuthServerSettings.OAuth2ServerSettings(
//                name = "google",
//                authorizeUrl = "https://accounts.google.com/o/oauth2/auth",
//                accessTokenUrl = "https://accounts.google.com/o/oauth2/token",
//                requestMethod = HttpMethod.Post,
//                defaultScopes = listOf("https://www.googleapis.com/auth/userinfo.profile"),
//                extraAuthParameters = listOf("access_type" to "offline")
//            )
//            client = httpClient
//        }
    }

    routing {
        authenticate("auth-oauth-google-web") {
            get("/login/web") {
                // Редирект на Google
                call.respondText("Redirecting to Google...")
            }
        }
//        authenticate("auth-oauth-google-android") {
//            get("/login/android") {
//                // Редирект на Google
//                call.respondText("Redirecting to Google...")
//            }
//        }
        get("/") {
            call.respondText("Ktor: ${Greeting().greet()}")
        }
    }
}