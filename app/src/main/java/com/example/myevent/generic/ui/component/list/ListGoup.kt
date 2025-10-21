package com.example.myevent.generic.ui.component.list

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.unit.dp
import com.google.android.material.carousel.Arrangement
import kotlinx.coroutines.launch

@Composable
fun <K, T> ListGroup(
    modifier: Modifier = Modifier,
    listItem: @Composable (T) -> Unit,
    listItemModifier: Modifier,
    listGroupHeader: @Composable (K) -> Unit,
    groupKey: K,
    groupItems: List<T>,
    onItemClick: (T) -> Unit
) {
    Column(modifier = modifier, verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(12.dp)) {
        Box(modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)){ listGroupHeader(groupKey) }
        //I don't want to use this solution, but I haven't found another one yet.
        groupItems.forEach{
            ListItem(
                modifier = listItemModifier,
                onCardClick = { onItemClick(it) }
            ) {
                listItem(it)
            }
        }
    }

//This is how I wanted it to be, but compose doesn't allow it to be done that way.
//
//    LazyColumn() {
//        item {
//            listGroupHeader(groupKey)
//        }
//        itemsIndexed(groupItems) { key, item ->
//            ListItem(
//                modifier = listItemModifier,
//                onCardClick = onItemClick
//            ) {
//                listItem(item)
//            }
//        }
//    }
}