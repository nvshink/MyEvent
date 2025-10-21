package com.example.myevent

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.myevent.conference.ui.screen.ConferenceScreen
import com.example.myevent.conference.ui.viewmodel.ConferenceViewModel
import com.example.myevent.generic.ui.theme.MyEventTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyEventTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val conferenceViewModel: ConferenceViewModel = hiltViewModel()
                    val conferenceListUiState = conferenceViewModel.uiStateList.collectAsState().value
                    val conferenceDetailUiState = conferenceViewModel.uiStateDetail.collectAsState().value

                    ConferenceScreen(
                        modifier = Modifier.padding(innerPadding),
                        conferencesListUiState = conferenceListUiState,
                        conferenceDetailUiState = conferenceDetailUiState,
                        onConferenceListEvent = conferenceViewModel::onListEvent,
                        listModifier = Modifier,
                        detailModifier = Modifier
                    )
                }
            }
        }
    }
}