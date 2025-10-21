package com.example.myevent.conference.ui.state

import com.example.domain.conference.model.ConferenceModel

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