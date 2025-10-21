package com.example.myevent.conference.ui.component.location

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.domain.conference.model.ConferenceModel

@Composable
fun LocationLabel(conference: ConferenceModel) {
    Row {
        Icon(
            Icons.Outlined.Place,
            contentDescription = null,
            modifier = Modifier.Companion.size(22.dp)
        )
        Spacer(Modifier.Companion.size(4.dp))
        Text(
            text = "${conference.country}, ${conference.city}",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}