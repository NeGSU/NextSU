package com.senzaproject.nextsu.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.senzaproject.nextsu.R
import com.senzaproject.nextsu.data.NextSuRepository
import com.senzaproject.nextsu.model.SuperuserApp

@Composable
fun SuperUserScreen(modifier: Modifier = Modifier) {
    val apps by NextSuRepository.superuserApps.collectAsState()

    if (apps.isEmpty()) {
        Column(
            modifier = modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            Text(stringResource(R.string.superuser_empty))
        }
        return
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(apps, key = { it.packageName }) { app ->
            SuperuserAppRow(app)
        }
    }
}

@Composable
private fun SuperuserAppRow(app: SuperuserApp) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = app.label, style = MaterialTheme.typography.titleMedium)
            Text(text = "${app.packageName} (uid ${app.uid})", style = MaterialTheme.typography.bodyMedium)

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Switch(
                    checked = app.rootGranted,
                    onCheckedChange = { NextSuRepository.setRootGranted(app.packageName, it) },
                )
                Text(
                    text = stringResource(R.string.superuser_grant_root),
                    modifier = Modifier.padding(start = 8.dp),
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Checkbox(
                    checked = app.umountModules,
                    onCheckedChange = { NextSuRepository.setUmountModules(app.packageName, it) },
                )
                Text(
                    text = stringResource(R.string.superuser_grant_umount),
                    modifier = Modifier.padding(start = 8.dp),
                )
            }
        }
    }
}
