package com.example.data.conference.network.response.result.conference

import com.example.data.conference.network.response.result.conference.category.ConferenceCategoryResponse
import com.example.data.conference.network.response.result.conference.image.ConferenceImageResponse
import com.example.data.conference.network.response.result.conference.type.ConferenceTypeResponse
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ConferenceItemResponse(
    val id: Int,
    val name: String,
    val format: String,
    val status: String,
    @SerialName("status_title")
    val statusTitle: String,
    val url: String,
    val image: ConferenceImageResponse,
    val rating: String? = null,
    @SerialName("start_date")
    val startDate: String,
    @SerialName("end_date")
    val endDate: String,
    val oneday: Int,
    @SerialName("custom_date")
    val customDate: String? = null,
    @SerialName("country_id")
    val countryId: Int,
    val country: String,
    @SerialName("city_id")
    val cityId: Int,
    val city: String,
    val categories: List<ConferenceCategoryResponse> = emptyList(),
    @SerialName("type_id")
    val typeId: Int,
    val type: ConferenceTypeResponse,
    @SerialName("register_url")
    val registerUrl: String,
    val about: String
)