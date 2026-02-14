package com.example.demo.api

import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig

internal expect fun getHttpClient(config: HttpClientConfig<*>.() -> Unit = {}): HttpClient