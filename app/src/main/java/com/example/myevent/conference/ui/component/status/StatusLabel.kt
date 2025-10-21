package com.example.myevent.conference.ui.component.status

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myevent.R

@Composable
fun StatusLabel(statusTitle: String) {
    Box(
        modifier = Modifier.Companion
            .border(
                1.dp,
                color = MaterialTheme.colorScheme.errorContainer,
                shape = MaterialTheme.shapes.extraLarge
            )
            .padding(vertical = 5.dp, horizontal = 10.dp)
    ) {
        Row(verticalAlignment = Alignment.Companion.CenterVertically) {
            Icon(
                painterResource(R.drawable.ph_lightning_bold),
                contentDescription = null,
                modifier = Modifier.Companion.size(12.dp),
                tint = MaterialTheme.colorScheme.errorContainer
            )
            Spacer(modifier = Modifier.Companion.size(4.dp))
            Text(
                text = statusTitle,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Companion.W600),
                color = MaterialTheme.colorScheme.errorContainer
            )
        }
    }
}