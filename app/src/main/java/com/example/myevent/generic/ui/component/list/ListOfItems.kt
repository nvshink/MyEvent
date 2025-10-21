package com.example.myevent.generic.ui.component.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.myevent.R
import com.example.myevent.generic.ui.component.datastate.EmptyItemBox
import com.example.myevent.generic.ui.component.datastate.HorizontalErrorBox
import com.example.myevent.generic.ui.component.datastate.VerticalErrorBox

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun <K, T> ListOfItems(
    modifier: Modifier = Modifier,
    listOfGroups: Map<K, List<T>>,
    listGroupHeader: @Composable (K) -> Unit,
    isLoading: Boolean,
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    onLoadMore: () -> Unit,
    errorMessage: String?,
    emptyListIcon: ImageVector? = null,
    emptyListIconDescription: String = "",
    emptyListTitle: String? = "",
    listArrangement: Dp = 5.dp,
    onClick: (T) -> Unit,
    listItem: @Composable (T) -> Unit,
    listItemModifier: Modifier = Modifier,
) {
    val lazyListState = rememberLazyListState()
    Box(modifier = modifier) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            PullToRefreshBox(
                isRefreshing = isRefreshing,
                onRefresh = onRefresh
            ) {
                if (!isLoading && listOfGroups.isEmpty()) {
                    if (errorMessage != null) {
                        VerticalErrorBox(
                            errorMessage = errorMessage,
                            buttonContent = { Text(stringResource(R.string.button_refresh_label)) },
                            onClick = onRefresh
                        )
                    } else {
                        EmptyItemBox(
                            title = emptyListTitle,
                            icon = emptyListIcon,
                            iconDescription = emptyListIconDescription,
                        )
                    }
                } else {
                    InfinityLazyColumn(
                        items = listOfGroups.toList(),
                        verticalArrangement = listArrangement,
                        listItem = { item ->
                            ListGroup(
                                listItem = listItem,
                                listItemModifier = listItemModifier,
                                listGroupHeader = listGroupHeader,
                                groupKey = item.first,
                                groupItems = item.second,
                                onItemClick = onClick
                            )
                        },
                        lazyListState = lazyListState,
                        onLoadMore = onLoadMore
                    )
                }
            }
            if (isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp)
                        .weight(1f), contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }
            }
            if (errorMessage != null) {
                HorizontalErrorBox(errorMessage = errorMessage)
            }
        }
    }
}