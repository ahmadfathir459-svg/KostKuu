package com.kostku.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class KostKuApp : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}
