package com.example.domain.conference.repository

import com.example.domain.conference.model.ConferenceModel
import com.example.domain.resourse.Resource

interface ConferenceRepository {
    /**
     * This method is used to get conferences grouped by date.
     */
    suspend fun getConferencesGroupedMap(): Resource<Map<String, List<ConferenceModel>>>

    /**
     * The method is used to get the conference by `id`
     */
    suspend fun getConferenceById(id: Int): Resource<ConferenceModel>
}