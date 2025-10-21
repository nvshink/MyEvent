package com.example.data.generic.network.response.pagination

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PaginationResponse (
    @SerialName("page_size")
    val pageSize: Int,
    @SerialName("current_page")
    val currentPage: Int
)