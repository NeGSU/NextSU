package com.senzaproject.nextsu.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import com.senzaproject.nextsu.model.NextSuModule

@Composable
fun ModulesScreen(modifier: Modifier = Modifier) {
    val modules by NextSuRepository.modules.collectAsState()

    Scaffold(
        modifier = modifier,
        floatingActionButton = {
            ExtendedFloatingActionButton(onClick = { /* module flashing is wired once ksud exists */ }) {
                Text(stringResource(R.string.modules_install))
            }
        },
    ) { padding ->
        if (modules.isEmpty()) {
            Column(
                modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
                verticalArrangement = Arrangement.Center,
            ) {
                Text(stringResource(R.string.modules_empty))
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(modules, key = { it.id }) { module -> ModuleRow(module) }
            }
        }
    }
}

@Composable
private fun ModuleRow(module: NextSuModule) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = module.name, style = MaterialTheme.typography.titleMedium)
                Text(text = "${module.version} · ${module.author}", style = MaterialTheme.typography.bodyMedium)
                Text(text = module.description, style = MaterialTheme.typography.bodyMedium)
            }
            Switch(
                checked = module.enabled,
                onCheckedChange = { NextSuRepository.setModuleEnabled(module.id, it) },
            )
        }
    }
}
