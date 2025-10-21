package com.example.data.conference.network.response.result.conference.category

import kotlinx.serialization.Serializable

@Serializable
data class ConferenceCategoryResponse(
    val id: Int,
    val name: String,
    val url: String
)