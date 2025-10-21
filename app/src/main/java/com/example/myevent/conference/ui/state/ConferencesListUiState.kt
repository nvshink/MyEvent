package com.example.myevent.conference.ui.state

import com.example.domain.conference.model.ConferenceModel

interface ConferencesListUiState {
    val conferencesMap: Map<String, List<ConferenceModel>>
    data class LoadingState (
        override val conferencesMap: Map<String, List<ConferenceModel>> = emptyMap()
    ) : ConferencesListUiState
    data class SuccessState (
        val isRefreshing: Boolean,
        override val conferencesMap: Map<String, List<ConferenceModel>>
    ) : ConferencesListUiState
    data class ErrorState (
        val isRefreshing: Boolean,
        val exception: Exception? = null,
        override val conferencesMap: Map<String, List<ConferenceModel>>
    ) : ConferencesListUiState
}