package com.dragony.notlar

import android.app.Application
import com.dragony.notlar.alarm.NotlarNotifier
import com.dragony.notlar.data.NotlarPrefs

/** Startup: light/dark mode and the reminder channel. */
class App : Application() {
    override fun onCreate() {
        super.onCreate()
        NotlarPrefs.applyNightMode(this)
        NotlarNotifier.createChannels(this)
    }
}
