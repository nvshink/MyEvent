package com.example.myevent.conference.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@Composable
fun IconAndTextRow(
    icon: ImageVector,
    text: String
) {
    Row(verticalAlignment = Alignment.Companion.CenterVertically) {
        Column {
            Icon(
                icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.Companion.size(24.dp)

            )
        }
        Spacer(Modifier.Companion.size(12.dp))
        Column {
            Text(
                text = text,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}