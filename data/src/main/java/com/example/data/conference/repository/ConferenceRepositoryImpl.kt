package com.example.data.conference.repository

import android.util.Log
import com.example.data.conference.network.service.ConferenceService
import com.example.data.conference.utils.ConferenceMapper
import com.example.domain.conference.model.ConferenceModel
import com.example.domain.conference.repository.ConferenceRepository
import com.example.domain.resourse.Resource
import jakarta.inject.Inject
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale

private const val API_KEY = "DMwdj29q@S29shslok2"

class ConferenceRepositoryImpl @Inject constructor(
    private val service: ConferenceService
) : ConferenceRepository {
    override suspend fun getConferencesGroupedMap(): Resource<Map<String, List<ConferenceModel>>> =
        try {
            val response = service.getConferences(apiKey = API_KEY)
            if (response.error != null) {
                throw Exception(response.error.message)
            } else {
                val result = response.data?.result ?: throw Exception("Response is NULL")
                Resource.Success(getFormattedGroups(result.map {
                    ConferenceMapper.listItemResponseToModel(it.conference)
                }))
            }
        } catch (e: Exception) {
            Log.d("HTTP_ERR", e.message ?: "")
            Resource.Error(exception = e)
        }

    override suspend fun getConferenceById(id: Int): Resource<ConferenceModel> =
        try {
            val response = service.getConferenceById(apiKey = API_KEY, id = id)
            if (response.error != null) {
                throw Exception(response.error.message)
            } else {
                val result = response.data ?: throw Exception("Response is NULL")
                Resource.Success(
                    ConferenceMapper.itemResponseToModel(result)
                )
            }

        } catch (e: Exception) {
            Log.d("HTTP_ERR", e.message ?: "")
            Resource.Error(exception = e)
        }

    private fun groupByYearMonth(events: List<ConferenceModel>): Map<YearMonth, List<ConferenceModel>> {
        return events.groupBy { conference ->
            YearMonth.from(conference.startDate)
        }
    }

    private fun getFormattedGroups(conferences: List<ConferenceModel>): Map<String, List<ConferenceModel>> {
        return groupByYearMonth(conferences.sortedBy { it.startDate })
            .toSortedMap()
            .mapKeys { (yearMonth, _) ->
                val month =
                    yearMonth.month.getDisplayName(TextStyle.FULL_STANDALONE, Locale.getDefault())
                "${month.replaceFirstChar { it.uppercaseChar() }}, ${yearMonth.year}"
            }
    }

}