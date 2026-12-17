package com.senzaproject.nextsu.model

/**
 * Whether the device has a working NextSU daemon + kernel component reachable
 * from the manager. Populated by NextSuRepository once the backend bridge exists.
 */
sealed interface DaemonStatus {
    data object NotInstalled : DaemonStatus
    data class Installed(
        val kernelVersion: String,
        val daemonVersion: String,
    ) : DaemonStatus
}

data class SuperuserApp(
    val packageName: String,
    val label: String,
    val uid: Int,
    val rootGranted: Boolean,
    val umountModules: Boolean,
)

data class NextSuModule(
    val id: String,
    val name: String,
    val version: String,
    val author: String,
    val description: String,
    val enabled: Boolean,
)
