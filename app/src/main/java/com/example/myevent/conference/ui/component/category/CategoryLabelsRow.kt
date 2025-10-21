package com.example.myevent.conference.ui.component.category

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.domain.conference.model.category.ConferenceCategoryModel

@Composable
fun CategoryLabelsRow(
    modifier: Modifier = Modifier,
    categories: List<ConferenceCategoryModel>
) {
    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        contentPadding = PaddingValues(5.dp)
    ) {
        itemsIndexed(categories) { _, category ->
            CategoryLabel(category.name)
        }
    }
}

@Composable
fun CategoryLabel(categoryTitle: String) {
    Text(
        text = categoryTitle,
        modifier = Modifier.Companion
            .clip(
                MaterialTheme.shapes.extraLarge
            )
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .padding(horizontal = 10.dp, vertical = 5.dp),
        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Companion.W600)

    )
}