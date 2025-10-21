package com.example.myevent.generic.ui.component.datastate

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Error
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.myevent.R

@Composable
fun VerticalErrorBox(
    errorMessage: String,
    buttonContent: (@Composable () -> Unit)?,
    onClick: () -> Unit = {}
) {
    Box(modifier = Modifier.fillMaxSize().padding(10.dp), contentAlignment = Alignment.Center) {
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(imageVector = Icons.Filled.Error, contentDescription = stringResource(R.string.icon_error_description), modifier = Modifier.size(48.dp))
            Spacer(modifier = Modifier.size(15.dp))
            Text(text = errorMessage, style = MaterialTheme.typography.titleLarge)
            if (buttonContent != null) {
                Spacer(modifier = Modifier.size(15.dp))
                Button(onClick) {
                    buttonContent()
                }
            }
        }
    }
}

@Composable
fun HorizontalErrorBox(
    errorMessage: String
) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Row (modifier = Modifier.fillMaxSize(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
            Icon(imageVector = Icons.Filled.Error, contentDescription = stringResource(R.string.icon_error_description))
            Text(text = errorMessage, style = MaterialTheme.typography.titleSmall)
        }
    }
}