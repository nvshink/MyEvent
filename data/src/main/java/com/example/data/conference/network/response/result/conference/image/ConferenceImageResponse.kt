package com.example.data.conference.network.response.result.conference.image

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ConferenceImageResponse(
    val id: String,
    val url: String,
    val preview: String,
    @SerialName(value = "placeholder_color")
    val placeholderColor : String? = null,
    val width: Int,
    val height: Int
)