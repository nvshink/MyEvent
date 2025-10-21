package com.example.myevent.conference.ui.screen.detail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.myevent.conference.ui.state.ConferenceDetailUiState
import com.example.myevent.generic.ui.component.datastate.LoadingBox
import com.example.myevent.generic.ui.component.topbar.ScreenTopBar
import com.example.myevent.generic.ui.component.datastate.VerticalErrorBox

@Composable
fun ConferenceDetailScreen(
    modifier: Modifier = Modifier,
    detailUiState: ConferenceDetailUiState,
    onBackPressed: () -> Unit
) {
    Box(modifier = modifier) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
            ScreenTopBar(onBackButtonClicked = onBackPressed)
            when (detailUiState) {
                is ConferenceDetailUiState.LoadingState -> {
                    LoadingBox()
                }
                is ConferenceDetailUiState.SuccessState -> {

                    if(detailUiState.conference != null){
                        ConferenceDetailViewScreen(
                            conference = detailUiState.conference
                        )
                    }
                }

                is ConferenceDetailUiState.ErrorState -> {
                    VerticalErrorBox(
                        errorMessage = detailUiState.exception?.message ?: "",
                        buttonContent = null
                    )
                }
            }
        }
    }
}