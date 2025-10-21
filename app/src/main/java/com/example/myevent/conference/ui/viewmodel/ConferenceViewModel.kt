package com.example.myevent.conference.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.conference.model.ConferenceModel
import com.example.domain.conference.repository.ConferenceRepository
import com.example.domain.resourse.Resource
import com.example.myevent.conference.ui.event.ConferenceListEvent
import com.example.myevent.conference.ui.state.ConferenceDetailUiState
import com.example.myevent.conference.ui.state.ConferencesListUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class ConferenceViewModel @Inject constructor(
    private val repository: ConferenceRepository
) : ViewModel() {
    private val _isRefresh = MutableStateFlow(false)
    private val _isLoadMore = MutableStateFlow(false)
    private val _currentConference = MutableStateFlow<ConferenceModel?>(null)

    @OptIn(ExperimentalCoroutinesApi::class)
    private val _conferences = combine(
        _isRefresh,
        _isLoadMore
    ) { _, _ ->
        _isRefresh.update { false }
        _isLoadMore.update { false }
        flow {
            emit(Resource.Loading)
            emit(repository.getConferencesGroupedMap())
        }
    }.flatMapLatest { it }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        Resource.Loading
    )
    @OptIn(ExperimentalCoroutinesApi::class)
    private val _conferenceDetail = _currentConference.flatMapLatest {
        flow {
            emit(Resource.Loading)
            emit(if (it?.id == null) null else repository.getConferenceById(it.id))
        }
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        Resource.Loading
    )
    private val _uiStateList =
        MutableStateFlow<ConferencesListUiState>(ConferencesListUiState.LoadingState())
    private val _uiStateDetail =
        MutableStateFlow<ConferenceDetailUiState>(ConferenceDetailUiState.LoadingState())

    val uiStateList = combine(
        _uiStateList,
        _conferences
    ) { uiState, conferences ->
        when (conferences) {
            Resource.Loading -> {
                _uiStateList.update {
                    ConferencesListUiState.LoadingState(
                        conferencesMap = uiState.conferencesMap
                    )
                }
            }

            is Resource.Success -> {
                _uiStateList.update {
                    ConferencesListUiState.SuccessState(
                        isRefreshing = false,
                        conferencesMap = conferences.data
                    )
                }
            }

            is Resource.Error -> {
                _uiStateList.update {
                    ConferencesListUiState.ErrorState(
                        isRefreshing = false,
                        exception = conferences.exception,
                        conferencesMap = uiState.conferencesMap
                    )
                }
            }
        }
        uiState
    }.stateIn(
        viewModelScope,
        SharingStarted.Companion.WhileSubscribed(5000),
        ConferencesListUiState.LoadingState()
    )

    val uiStateDetail = combine(
        _uiStateDetail,
        _conferenceDetail
    ) { uiState, conference ->
        when (conference) {
            Resource.Loading -> {
                _uiStateDetail.update {
                    ConferenceDetailUiState.LoadingState(
                        conference = uiState.conference
                    )
                }
            }

            is Resource.Success -> {
                _uiStateDetail.update {
                    ConferenceDetailUiState.SuccessState(
                        conference = conference.data
                    )
                }
            }

            is Resource.Error -> {
                _uiStateDetail.update {
                    ConferenceDetailUiState.ErrorState(
                        exception = conference.exception,
                        conference = uiState.conference
                    )
                }
            }

            null -> ConferenceDetailUiState.SuccessState(
                conference = null
            )
        }
        uiState
    }.stateIn(
        viewModelScope,
        SharingStarted.Companion.WhileSubscribed(5000),
        ConferenceDetailUiState.LoadingState()
    )

    fun onListEvent(event: ConferenceListEvent) {
        when (event) {
            ConferenceListEvent.LoadMore -> _isLoadMore.update { true }

            ConferenceListEvent.RefreshList -> {
                _uiStateList.update {
                    ConferencesListUiState.LoadingState()
                }
                _isRefresh.update {
                    true
                }
            }

            is ConferenceListEvent.SetCurrentConference -> _currentConference.update {
                event.conference
            }
        }
    }


}