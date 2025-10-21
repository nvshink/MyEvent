package com.example.myevent.conference.ui.state

import com.example.domain.conference.model.image.ConferenceImageModel
import com.example.domain.conference.model.ConferenceModel
import com.example.domain.conference.model.status.ConferenceStatus
import com.example.domain.conference.model.type.ConferenceTypeModel
import java.time.LocalDate

interface ConferenceDetailUiState {
    val conference: ConferenceModel?
    data class LoadingState (
        override val conference: ConferenceModel? = null
    ): ConferenceDetailUiState
    data class SuccessState (
        override val conference: ConferenceModel?
    ) : ConferenceDetailUiState
    data class ErrorState (
        val exception: Exception? = null,
        override val conference: ConferenceModel?
    ) : ConferenceDetailUiState
}