package com.example.data.conference.network.service

import com.example.data.conference.network.response.result.conference.ConferenceListItemResponse
import com.example.data.conference.network.response.ConferencesListResponse
import com.example.data.conference.network.response.result.conference.ConferenceItemResponse
import com.example.data.generic.network.response.PageResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import javax.inject.Inject

class ConferenceService @Inject constructor(
    private val client: HttpClient
)  {
    /**
     * Makes a `GET` request to the API and returns a `PageResponse` with a list of conferences
     */
    suspend fun getConferences(apiKey: String): PageResponse<ConferencesListResponse> {
        return client.get("list/?api_key=$apiKey").body<PageResponse<ConferencesListResponse>>()
    }

    /**
     * Makes a `GET` request to the API and returns a `PageResponse` with a single conference by id.
     * *This would be the case if it weren't a test case, so it always returns the same conference :)*
     */
    suspend fun getConferenceById(apiKey: String, id: Int): PageResponse<ConferenceItemResponse> {
        return client.get("view/?api_key=$apiKey").body()
    }
}