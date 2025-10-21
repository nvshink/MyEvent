package com.example.myevent.conference.ui.screen.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.toLowerCase
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.domain.conference.model.ConferenceModel
import com.example.myevent.R
import com.example.myevent.conference.ui.component.IconAndTextRow
import com.example.myevent.conference.ui.component.category.CategoryLabelsRow
import com.example.myevent.generic.utils.getDaysResource
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

@Composable
fun ConferenceDetailViewScreen(
    conference: ConferenceModel
) {
    val period = ChronoUnit.DAYS.between(conference.startDate, conference.endDate).toInt()
    val uriHandler = LocalUriHandler.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        //Event type
        Text(conference.type.name)
        //Title
        Text(
            conference.name,
            style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.W600)
        )
        Spacer(Modifier.size(20.dp))
        //Image
        AsyncImage(
            conference.image.url,
            contentDescription = null,
            contentScale = ContentScale.FillWidth,
            modifier = Modifier
                .clip(
                    MaterialTheme.shapes.large
                )
                .fillMaxWidth()
                .heightIn(min = 50.dp, max = 200.dp)
        )
        Spacer(Modifier.size(20.dp))
        //Categories
        CategoryLabelsRow(modifier = Modifier.fillMaxWidth(), categories = conference.categories)
        Spacer(Modifier.size(20.dp))
        //Date and location
        Column {
            //Date
            IconAndTextRow(
                icon = Icons.Outlined.CalendarMonth,
                text = "${
                    DateTimeFormatter.ofPattern("dd MMMM yyyy").format(conference.startDate)
                }, $period ${stringResource(getDaysResource(period)).toLowerCase(Locale.current)}",
            )
            Spacer(Modifier.size(10.dp))
            //Location
            IconAndTextRow(
                icon = Icons.Outlined.Place,
                text = "${conference.country}, ${conference.city}"
            )
        }
        Spacer(Modifier.size(28.dp))
        //Button
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = MaterialTheme.shapes.medium,
            onClick = { uriHandler.openUri(uri = conference.registerUrl) }
        ) {
            Text(
                text = stringResource(R.string.button_registration_label),
                style = MaterialTheme.typography.titleMedium
            )
        }
        Spacer(Modifier.size(28.dp))
        //Description
        Column {
            Text(
                text = stringResource(R.string.title_about_event),
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.W600)
            )
            Spacer(Modifier.size(12.dp))
            Text(text = conference.about)
        }
    }
}

