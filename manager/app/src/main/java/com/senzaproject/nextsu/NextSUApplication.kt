package com.senzaproject.nextsu

import android.app.Application

class NextSUApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Backend bridge (daemon socket / native call) is wired in a later phase.
        // For now the UI runs entirely against NextSuRepository's in-memory state.
    }
}
