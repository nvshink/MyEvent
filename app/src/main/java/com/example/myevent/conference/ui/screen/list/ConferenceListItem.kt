package com.example.myevent.conference.ui.screen.list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.unit.dp
import androidx.core.graphics.toColorInt
import coil.compose.AsyncImage
import com.example.domain.conference.model.ConferenceModel
import com.example.domain.conference.model.status.ConferenceStatus
import com.example.myevent.conference.ui.component.category.CategoryLabelsRow
import com.example.myevent.conference.ui.component.location.LocationLabel
import com.example.myevent.conference.ui.component.status.StatusLabel
import java.time.format.DateTimeFormatter

@Composable
fun ConferenceListItem(
    conference: ConferenceModel
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                when (conference.status) {
                    ConferenceStatus.PUBLISH -> MaterialTheme.colorScheme.primaryContainer
                    ConferenceStatus.CANCELED -> MaterialTheme.colorScheme.errorContainer
                    ConferenceStatus.UNKNOWN -> MaterialTheme.colorScheme.background
                }.copy(alpha = 0.1f)
            )
    ) {
        Box(modifier = Modifier.padding(vertical = 24.dp, horizontal = 16.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                if (conference.status == ConferenceStatus.CANCELED) {
                    StatusLabel(conference.statusTitle)
                }
                //Title
                Text(
                    conference.name,
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.W600)
                )
                //Image and dates
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.04f))
                        .height(120.dp)
                ) {
                    //Image
                    Box(modifier = Modifier.fillMaxWidth(0.5f)) {
                        AsyncImage(
                            model = conference.image.url,
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    color = if (conference.image.placeholderColor != null)
                                        Color("#${conference.image.placeholderColor}".toColorInt()) else MaterialTheme.colorScheme.primaryContainer
                                ),
                            contentScale = ContentScale.FillBounds
                        )
                    }
                    //Start and End dates
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                DateTimeFormatter.ofPattern("dd").format(conference.startDate),
                                style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.W400)
                            )
                            Text(
                                DateTimeFormatter.ofPattern("MMM").format(conference.startDate)
                                    .toUpperCase(
                                        Locale.current
                                    ), color = MaterialTheme.colorScheme.outline,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Column {
                            Text(
                                text = "-",
                                style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.W400),
                                modifier = Modifier.padding(horizontal = 6.dp)
                            )
                            Text("")
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                DateTimeFormatter.ofPattern("dd").format(conference.endDate),
                                style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.W400)
                            )
                            Text(
                                DateTimeFormatter.ofPattern("MMM").format(conference.endDate)
                                    .toUpperCase(
                                        Locale.current
                                    ),
                                color = MaterialTheme.colorScheme.outline,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
                //Categories
                CategoryLabelsRow(
                    modifier = Modifier.fillMaxWidth(),
                    categories = conference.categories
                )
                //Location
                LocationLabel(conference)
            }
        }
    }

}

