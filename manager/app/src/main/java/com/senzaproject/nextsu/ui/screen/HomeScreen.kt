package com.senzaproject.nextsu.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.senzaproject.nextsu.R
import com.senzaproject.nextsu.data.NextSuRepository
import com.senzaproject.nextsu.model.DaemonStatus
import com.senzaproject.nextsu.ui.component.InfoCard

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    val status by NextSuRepository.daemonStatus.collectAsState()

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            InfoCard(title = stringResourceCompat(R.string.home_status_title)) {
                when (status) {
                    is DaemonStatus.NotInstalled -> {
                        Text(stringResourceCompat(R.string.home_status_not_installed))
                    }
                    is DaemonStatus.Installed -> {
                        val installed = status as DaemonStatus.Installed
                        Column {
                            Text(stringResourceCompat(R.string.home_status_installed))
                            Text("${stringResourceCompat(R.string.home_kernel_version)}: ${installed.kernelVersion}")
                            Text("${stringResourceCompat(R.string.home_daemon_version)}: ${installed.daemonVersion}")
                        }
                    }
                }
            }
        }
    }
}

/**
 * Thin wrapper kept separate from androidx.compose.ui.res.stringResource so the
 * preview/test target (no Android resource table) can swap this out later.
 */
@Composable
private fun stringResourceCompat(id: Int): String =
    androidx.compose.ui.res.stringResource(id)
