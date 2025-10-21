package com.example.myevent.conference.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.AnimatedPane
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.navigation.NavigableListDetailPaneScaffold
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myevent.R
import com.example.myevent.conference.ui.event.ConferenceListEvent
import com.example.myevent.conference.ui.screen.detail.ConferenceDetailScreen
import com.example.myevent.conference.ui.screen.list.ConferenceListItem
import com.example.myevent.conference.ui.state.ConferenceDetailUiState
import com.example.myevent.conference.ui.state.ConferencesListUiState
import com.example.myevent.generic.ui.component.datastate.EmptyItemBox
import com.example.myevent.generic.ui.component.topbar.ScreenTopBar
import com.example.myevent.generic.ui.component.list.ListOfItems
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun ConferenceScreen(
    modifier: Modifier = Modifier,
    conferencesListUiState: ConferencesListUiState,
    conferenceDetailUiState: ConferenceDetailUiState,
    onConferenceListEvent: (ConferenceListEvent) -> Unit,
    listModifier: Modifier = Modifier,
    detailModifier: Modifier = Modifier
) {
    val scaffoldNavigator = rememberListDetailPaneScaffoldNavigator<Int>()
    val coroutineScope = rememberCoroutineScope()
    Column(modifier = modifier) {
        NavigableListDetailPaneScaffold(
            navigator = scaffoldNavigator,
            listPane = {
                AnimatedPane {
                    Column {
                        ScreenTopBar(title = stringResource(R.string.conferences_screen_title))
                        ListOfItems(
                            modifier = listModifier,
                            listOfGroups = conferencesListUiState.conferencesMap,
                            listGroupHeader = {
                                Text(
                                    text = it,
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.W600)
                                )
                            },
                            isLoading = conferencesListUiState::class == ConferencesListUiState.LoadingState::class,
                            isRefreshing = when (conferencesListUiState) {
                                is ConferencesListUiState.LoadingState -> false
                                is ConferencesListUiState.SuccessState -> conferencesListUiState.isRefreshing
                                is ConferencesListUiState.ErrorState -> conferencesListUiState.isRefreshing
                                else -> false
                            },
                            onRefresh = {
                                onConferenceListEvent(ConferenceListEvent.RefreshList)
                            },
                            onLoadMore = {
                                onConferenceListEvent(ConferenceListEvent.LoadMore)
                            },
                            errorMessage = if (conferencesListUiState is ConferencesListUiState.ErrorState) conferencesListUiState.exception?.message else null,
                            emptyListTitle = stringResource(R.string.empty_list_title_conferences),
                            emptyListIcon = Icons.Filled.SearchOff,
                            emptyListIconDescription = stringResource(R.string.empty_list_icon_description_conference),
                            listArrangement = 20.dp,
                            onClick = {
                                coroutineScope.launch {
                                    scaffoldNavigator.navigateTo(ListDetailPaneScaffoldRole.Detail, it.id)
                                    onConferenceListEvent(ConferenceListEvent.SetCurrentConference(it))
                                }
                            },
                            listItem = {
                                ConferenceListItem(it)
                            },
                        )
                    }
                }

            },
            detailPane = {
                AnimatedPane {
                    scaffoldNavigator.currentDestination?.contentKey?.let {
                        ConferenceDetailScreen(
                            modifier = detailModifier,
                            detailUiState = conferenceDetailUiState
                        ) { coroutineScope.launch { scaffoldNavigator.navigateBack() } }
                    } ?: EmptyItemBox(
                        title = stringResource(R.string.empty_screen_title_character),
                        icon = Icons.Filled.CalendarToday,
                        iconDescription = stringResource(R.string.empty_screen_icon_description_conference)
                    )
                }
            }
        )
    }

}
