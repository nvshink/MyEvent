package com.example.domain.conference.model

import com.example.domain.conference.model.category.ConferenceCategoryModel
import com.example.domain.conference.model.image.ConferenceImageModel
import com.example.domain.conference.model.status.ConferenceStatus
import com.example.domain.conference.model.type.ConferenceTypeModel
import java.time.LocalDate

/**
 * The business model of the conference.
 */
data class ConferenceModel(
    val id: Int,
    val name: String,
    val format: String,
    val status: ConferenceStatus,
    val statusTitle: String,
    val url: String,
    val image: ConferenceImageModel,
    val rating: String?,
    val startDate: LocalDate,
    val endDate: LocalDate,
    val oneday: Int,
    val customDate: LocalDate?,
    val countryId: Int,
    val country: String,
    val cityId: Int,
    val city: String,
    val categories: List<ConferenceCategoryModel>,
    val typeId: Int,
    val type: ConferenceTypeModel,
    val registerUrl: String = "",
    val about: String = ""
)
