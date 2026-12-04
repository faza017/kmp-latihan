package com.example.laporkampus.ai

import kotlinx.serialization.Serializable

@Serializable
data class Skema(
    val type: String,
    val description: String? = null,
    val properties: Map<String, Skema>? = null,
    val required: List<String>? = null,
    val enum: List<String>? = null,
)

val SKEMA_SARAN: Skema = Skema(
    type = "OBJECT",
    properties = mapOf(
        "kategori" to Skema(
            type = "STRING",
            description = "Kategori fasilitas yang dilaporkan",
            enum = listOf("Listrik", "Air & Sanitasi", "Fasilitas Kelas", "Kebersihan", "Keamanan", "Lainnya"),
        ),
        "urgensi" to Skema(
            type = "STRING",
            description = "Tingkat urgensi penanganan laporan",
            enum = listOf("Rendah", "Sedang", "Tinggi"),
        ),
        "ringkasan" to Skema(
            type = "STRING",
            description = "Ringkasan masalah dalam satu kalimat singkat",
        ),
        "alasan" to Skema(
            type = "STRING",
            description = "Alasan singkat pemilihan kategori dan urgensi",
        ),
    ),
    required = listOf("kategori", "urgensi", "ringkasan", "alasan"),
)

@Serializable
data class SaranLaporan(
    val kategori: String,
    val urgensi: String,
    val ringkasan: String,
    val alasan: String,
)

@Serializable
data class GeminiPart(
    val text: String,
)

@Serializable
data class GeminiContent(
    val role: String = "user",
    val parts: List<GeminiPart>,
)

@Serializable
data class GeminiGenerationConfig(
    val responseMimeType: String = "application/json",
    val responseSchema: Skema = SKEMA_SARAN,
)

@Serializable
data class GeminiRequest(
    val contents: List<GeminiContent>,
    val generationConfig: GeminiGenerationConfig = GeminiGenerationConfig(),
)

@Serializable
data class GeminiCandidate(
    val content: GeminiContent? = null,
)

@Serializable
data class GeminiResponse(
    val candidates: List<GeminiCandidate> = emptyList(),
)
