package com.example.data.conference.network.response.result

import com.example.data.conference.network.response.result.conference.ConferenceListItemResponse
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ConferenceListResultResponse(
    @SerialName("view_type")
    val viewType: Int,
    val conference: ConferenceListItemResponse
)