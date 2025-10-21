package com.example.data.conference.network.response

import com.example.data.conference.network.response.result.ConferenceListResultResponse
import com.example.data.generic.network.response.pagination.PaginationResponse
import kotlinx.serialization.Serializable

@Serializable
data class ConferencesListResponse(
    val counts: Int,
    val pagination: PaginationResponse,
    val result: List<ConferenceListResultResponse>
)
