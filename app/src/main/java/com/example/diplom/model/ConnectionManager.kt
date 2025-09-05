package com.example.diplom.model

import android.util.Log
import com.example.diplom.model.data.base.ResponseWithCode
import com.example.diplom.model.data.base.ServerRequest
import com.example.diplom.model.data.base.ServerResponse
import com.example.diplom.model.utils.isSuccessfulResponseCode
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.encodeToJsonElement
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.net.URLEncoder

class ConnectionManager(val spm: SharedPreferencesManager) {
    val client = OkHttpClient()

    val json = Json {
        ignoreUnknownKeys = true
    }

    suspend inline fun <reified IN : ServerRequest, reified OUT : ServerResponse> sendPostRequest(
        method: String,
        data: IN?,
        onResult: (ResponseWithCode<OUT>) -> Unit
    ) {
        val body = Json.encodeToString(data)
        val requestBody = body.toRequestBody("application/json".toMediaType())
        Log.d("$method request", body)

        val request = Request.Builder()
            .url(SERVER_URL + method)
            .post(requestBody)
            .addHeader("Content-Type", "application/json")
            .addHeader("X-Auth-Token", spm.token ?: "")
            .build()

        client.newCall(request).execute().use { response ->
            val responseBody = response.body?.string() ?: ""
            Log.d("$method response", "${response.code}: $responseBody")
            onResult(
                ResponseWithCode<OUT>(
                    code = response.code
                ).apply {
                    if(code.isSuccessfulResponseCode())
                        this.data = json.decodeFromString(responseBody)
                    else
                        this.errorMessage = json.decodeFromString(responseBody)
                }
            )
        }
    }

    suspend inline fun <reified IN : ServerRequest, reified OUT : ServerResponse> sendGetRequest(
        method: String,
        data: IN,
        onResult: (ResponseWithCode<OUT>) -> Unit
    ) {
        val jsonObject = Json.encodeToJsonElement(data) as JsonObject

        val query = jsonObject.entries.joinToString("&") {
            "${it.key}=${URLEncoder.encode(it.value.toString().trim('"'), "UTF-8")}"
        }
        Log.d("$method query", query)

        val fullUrl = SERVER_URL + method + if (query.isNotEmpty()) "?$query" else ""

        val request = Request.Builder()
            .url(fullUrl)
            .get()
            .addHeader("Content-Type", "application/json")
            .addHeader("X-Auth-Token", spm.token ?: "")
            .build()

        client.newCall(request).execute().use { response ->
            val responseBody = response.body?.string() ?: ""
            Log.d("$method response", "${response.code}: $responseBody")
            onResult(
                ResponseWithCode<OUT>(
                    code = response.code
                ).apply {
                    if(code.isSuccessfulResponseCode())
                        this.data = json.decodeFromString(responseBody)
                    else
                        this.errorMessage = json.decodeFromString(responseBody)
                }
            )
        }
    }

    suspend inline fun <reified IN : ServerRequest, reified OUT : ServerResponse> sendDeleteRequest(
        method: String,
        data: IN?,
        onResult: (ResponseWithCode<OUT>) -> Unit
    ) {
        val body = Json.encodeToString(data)
        val requestBody = body.toRequestBody("application/json".toMediaType())
        Log.d("$method request", body)

        val request = Request.Builder()
            .url(SERVER_URL + method)
            .delete(requestBody)
            .addHeader("Content-Type", "application/json")
            .addHeader("X-Auth-Token", spm.token ?: "")
            .build()

        client.newCall(request).execute().use { response ->
            val responseBody = response.body?.string() ?: ""
            Log.d("$method response", "${response.code}: $responseBody")
            onResult(
                ResponseWithCode<OUT>(
                    code = response.code
                ).apply {
                    if(code.isSuccessfulResponseCode())
                        this.data = json.decodeFromString(responseBody)
                    else
                        this.errorMessage = json.decodeFromString(responseBody)
                }
            )
        }
    }

    companion object {
        const val SERVER_URL = "https://vyacheslav-ruzmanov.ru/diplom/"
    }
}