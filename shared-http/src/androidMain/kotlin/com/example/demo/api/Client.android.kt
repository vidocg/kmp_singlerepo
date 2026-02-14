package com.example.demo.api

import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig

internal actual fun getHttpClient(config: HttpClientConfig<*>.() -> Unit): HttpClient {
    TODO("Not yet implemented")
}