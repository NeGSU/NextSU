package com.senzaproject.nextsu.data

import com.senzaproject.nextsu.model.DaemonStatus
import com.senzaproject.nextsu.model.NextSuModule
import com.senzaproject.nextsu.model.SuperuserApp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Single point the UI talks to for daemon/root state.
 *
 * Today this is backed by in-memory, hardcoded placeholder state so the Manager
 * screens are complete and navigable on their own. The next phase replaces the
 * bodies of these functions with calls into ksud over a local socket, without
 * changing the public surface the UI depends on.
 */
object NextSuRepository {

    private val _daemonStatus = MutableStateFlow<DaemonStatus>(DaemonStatus.NotInstalled)
    val daemonStatus: StateFlow<DaemonStatus> = _daemonStatus.asStateFlow()

    private val _superuserApps = MutableStateFlow<List<SuperuserApp>>(emptyList())
    val superuserApps: StateFlow<List<SuperuserApp>> = _superuserApps.asStateFlow()

    private val _modules = MutableStateFlow<List<NextSuModule>>(emptyList())
    val modules: StateFlow<List<NextSuModule>> = _modules.asStateFlow()

    fun setRootGranted(packageName: String, granted: Boolean) {
        _superuserApps.update { list ->
            list.map { if (it.packageName == packageName) it.copy(rootGranted = granted) else it }
        }
    }

    fun setUmountModules(packageName: String, umount: Boolean) {
        _superuserApps.update { list ->
            list.map { if (it.packageName == packageName) it.copy(umountModules = umount) else it }
        }
    }

    fun setModuleEnabled(moduleId: String, enabled: Boolean) {
        _modules.update { list ->
            list.map { if (it.id == moduleId) it.copy(enabled = enabled) else it }
        }
    }
}
