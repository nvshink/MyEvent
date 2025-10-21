package com.example.data.conference.utils

import com.example.data.conference.network.response.result.conference.ConferenceItemResponse
import com.example.data.conference.network.response.result.conference.ConferenceListItemResponse
import com.example.domain.conference.model.category.ConferenceCategoryModel
import com.example.domain.conference.model.image.ConferenceImageModel
import com.example.domain.conference.model.ConferenceModel
import com.example.domain.conference.model.status.ConferenceStatus
import com.example.domain.conference.model.type.ConferenceTypeModel
import java.time.LocalDate

/**
 * This object is used to convert conference data in various formats.
 */
object ConferenceMapper {
    fun listItemResponseToModel(response: ConferenceListItemResponse) = ConferenceModel(
        id = response.id,
        name = response.name,
        format = response.country,
        status = when(response.status) {
            "publish" -> ConferenceStatus.PUBLISH
            "canceled" -> ConferenceStatus.CANCELED
            else -> ConferenceStatus.UNKNOWN
        },
        statusTitle = response.statusTitle,
        url = response.url,
        image = ConferenceImageModel(
            id = response.image.id,
            url = response.image.url,
            preview = response.image.preview,
            placeholderColor = response.image.placeholderColor,
            width = response.image.width,
            height = response.image.height
        ),
        rating = response.rating,
        startDate = LocalDate.parse(response.startDate),
        endDate = LocalDate.parse(response.endDate),
        oneday = response.oneday,
        customDate = if (response.customDate == null) response.customDate else LocalDate.parse(response.customDate),
        countryId = response.countryId,
        country = response.country,
        cityId = response.cityId,
        city = response.city,
        categories = response.categories.map {
            ConferenceCategoryModel(
                id = it.id,
                name = it.name,
                url = it.url
            )
        } ,
        typeId = response.typeId,
        type = ConferenceTypeModel(
            id = response.type.id,
            name = response.type.name,
        )
    )
    fun itemResponseToModel(response: ConferenceItemResponse) = ConferenceModel(
        id = response.id,
        name = response.name,
        format = response.country,
        status = when (response.status) {
            "publish" -> ConferenceStatus.PUBLISH
            "canceled" -> ConferenceStatus.CANCELED
            else -> ConferenceStatus.UNKNOWN
        },
        statusTitle = response.statusTitle,
        url = response.url,
        image = ConferenceImageModel(
            id = response.image.id,
            url = response.image.url,
            preview = response.image.preview,
            placeholderColor = response.image.placeholderColor,
            width = response.image.width,
            height = response.image.height
        ),
        rating = response.rating,
        startDate = LocalDate.parse(response.startDate),
        endDate = LocalDate.parse(response.endDate),
        oneday = response.oneday,
        customDate = if (response.customDate == null) response.customDate else LocalDate.parse(
            response.customDate
        ),
        countryId = response.countryId,
        country = response.country,
        cityId = response.cityId,
        city = response.city,
        categories = response.categories.map {
            ConferenceCategoryModel(
                id = it.id,
                name = it.name,
                url = it.url
            )
        },
        typeId = response.typeId,
        type = ConferenceTypeModel(
            id = response.type.id,
            name = response.type.name,
        ),
        registerUrl = response.registerUrl,
        about = response.about,
    )
}