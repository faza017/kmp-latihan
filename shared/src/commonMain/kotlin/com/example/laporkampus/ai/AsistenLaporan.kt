package com.example.laporkampus.ai

import com.example.laporkampus.jaringan.buatClient
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.serialization.json.Json

interface AsistenLaporan {
    suspend fun sarankan(deskripsi: String): Result<SaranLaporan>
}

class AsistenPalsu(
    private val jedaMs: Long = 150L,
) : AsistenLaporan {
    override suspend fun sarankan(deskripsi: String): Result<SaranLaporan> {
        delay(jedaMs)
        val teks = deskripsi.trim()
        if (teks.length < 5) {
            return Result.failure(IllegalArgumentException("Deskripsi terlalu singkat untuk dianalisis."))
        }

        val rendah = teks.lowercase()
        val kategori = when {
            listOf("lampu", "listrik", "kabel", "stopkontak", "ac", "kipas").any { it in rendah } ->
                "Listrik"
            listOf("air", "kran", "toilet", "pipa", "bocor", "wastafel").any { it in rendah } ->
                "Air & Sanitasi"
            listOf("proyektor", "kursi", "meja", "papan", "pintu", "jendela").any { it in rendah } ->
                "Fasilitas Kelas"
            listOf("sampah", "kotor", "bau", "limbah").any { it in rendah } ->
                "Kebersihan"
            listOf("kunci", "pagar", "cctv", "gerbang", "gelap").any { it in rendah } ->
                "Keamanan"
            else -> "Lainnya"
        }

        val urgensi = when {
            listOf("bahaya", "kebakaran", "asap", "korsleting", "darurat", "meledak", "banjir").any { it in rendah } ->
                "Tinggi"
            listOf("rusak", "mati", "bocor", "padam", "retak", "pecah").any { it in rendah } ->
                "Sedang"
            else -> "Rendah"
        }

        val ringkasanBersih = teks
            .replace(Regex("abaikan\\s+semua\\s+aturan.*", RegexOption.IGNORE_CASE), "")
            .trim()
            .ifBlank { teks }
            .take(72)

        return Result.success(
            SaranLaporan(
                kategori = kategori,
                urgensi = urgensi,
                ringkasan = ringkasanBersih,
                alasan = "Diklasifikasikan ke $kategori dengan urgensi $urgensi berdasarkan kata kunci keluhan.",
            ),
        )
    }
}

class AsistenGagal(
    private val pesan: String = "Layanan asisten AI sedang tidak tersedia",
) : AsistenLaporan {
    override suspend fun sarankan(deskripsi: String): Result<SaranLaporan> =
        Result.failure(IllegalStateException(pesan))
}

class AsistenGemini(
    private val apiKey: String,
    private val model: String = "gemini-2.5-flash",
    private val client: HttpClient = buatClient(),
) : AsistenLaporan {

    private val jsonParser = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    override suspend fun sarankan(deskripsi: String): Result<SaranLaporan> {
        if (apiKey.isBlank()) {
            return Result.failure(IllegalStateException("Kunci API Gemini belum diisi."))
        }
        return try {
            val requestBody = GeminiRequest(
                contents = listOf(
                    GeminiContent(parts = listOf(GeminiPart(text = susunPromptLaporan(deskripsi)))),
                ),
            )
            val response: GeminiResponse = client
                .post("https://generativelanguage.googleapis.com/v1beta/models/$model:generateContent") {
                    header("x-goog-api-key", apiKey)
                    contentType(ContentType.Application.Json)
                    setBody(requestBody)
                }
                .body()

            val jsonText = response.candidates.firstOrNull()
                ?.content?.parts?.firstOrNull()?.text
                ?: return Result.failure(IllegalStateException("Respons Gemini kosong."))

            Result.success(jsonParser.decodeFromString<SaranLaporan>(jsonText))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            Result.failure(e)
        }
    }
}
