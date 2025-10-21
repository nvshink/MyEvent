package com.example.data.conference.network.response.result.conference.type

import kotlinx.serialization.Serializable

@Serializable
data class ConferenceTypeResponse(
    val id: Int,
    val name: String
)