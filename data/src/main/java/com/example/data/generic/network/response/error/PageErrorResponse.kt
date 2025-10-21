package com.example.data.generic.network.response.error

import kotlinx.serialization.Serializable

@Serializable
data class PageErrorResponse (
    val code: Int,
    val message: String
)