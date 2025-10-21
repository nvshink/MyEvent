package com.example.myevent.conference.ui.event

import com.example.domain.conference.model.ConferenceModel

sealed interface ConferenceListEvent {
    data object RefreshList: ConferenceListEvent
    data object LoadMore: ConferenceListEvent
    data class SetCurrentConference(val conference: ConferenceModel): ConferenceListEvent
}