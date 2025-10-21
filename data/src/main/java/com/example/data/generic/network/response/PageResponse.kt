package com.example.data.generic.network.response

import com.example.data.generic.network.response.error.PageErrorResponse
import kotlinx.serialization.Serializable

@Serializable
data class PageResponse<T>(
    val error: PageErrorResponse? = null,
    val data: T? = null
)
