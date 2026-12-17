plugins {
    id("com.android.application") version "8.7.0" apply false
    id("org.jetbrains.kotlin.android") version "2.0.21" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.21" apply false
}

// NextSU version scheme: MAJOR.MINOR.PATCH, independent of the daemon/driver version.
val nextSuVersionName by extra("0.1.0")
val nextSuVersionCode by extra(1)
