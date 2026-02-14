package com.example.demo.api

import com.example.api.GoogleSignInResponse
import io.ktor.client.call.*
import io.ktor.client.request.*


class AppClient {
    private val httpClient = getHttpClient()
    private val baseUrl = "http://localhost:8081"

    suspend fun getGoogleLink(): GoogleSignInResponse {

//        val googleSignInResponse: GoogleSignInResponse = httpClient.get(baseUrl).body()

        return GoogleSignInResponse("https://www.googleapis.com/oauth2/v4/token")
    }

}