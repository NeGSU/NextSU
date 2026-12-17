package com.senzaproject.nextsu.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.senzaproject.nextsu.R

private data class SettingsEntry(val labelRes: Int)

private val entries = listOf(
    SettingsEntry(R.string.settings_language),
    SettingsEntry(R.string.settings_check_update),
    SettingsEntry(R.string.settings_about),
)

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(entries) { entry ->
            Text(
                text = stringResource(entry.labelRes),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { /* each destination is implemented as the backend for it lands */ }
                    .padding(horizontal = 16.dp, vertical = 14.dp),
            )
        }
    }
}
