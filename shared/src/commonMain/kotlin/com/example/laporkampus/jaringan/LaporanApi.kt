package com.example.laporkampus.jaringan

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

fun buatClient(abaikanFieldAsing: Boolean = true): HttpClient = HttpClient {
    expectSuccess = true
    install(ContentNegotiation) {
        json(
            Json {
                ignoreUnknownKeys = abaikanFieldAsing
                isLenient = true
                encodeDefaults = true
                explicitNulls = false
            },
        )
    }
    install(HttpTimeout) {
        requestTimeoutMillis = 10_000L
        connectTimeoutMillis = 10_000L
    }
}

class LaporanApi(
    private val client: HttpClient = buatClient(),
    private val baseUrl: String = "https://jsonplaceholder.typicode.com",
) {
    suspend fun ambilSemua(): List<LaporanDto> =
        client.get("$baseUrl/posts").body()

    suspend fun ambilSatu(id: Int): LaporanDto =
        client.get("$baseUrl/posts/$id").body()

    suspend fun kirim(permintaan: BuatLaporanRequest): LaporanDto =
        client.post("$baseUrl/posts") {
            contentType(ContentType.Application.Json)
            setBody(permintaan)
        }.body()
}
