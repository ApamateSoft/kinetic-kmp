package com.apamatesoft

import android.app.Application
import com.apamatesoft.infrastructure.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class KineticApp : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidLogger()
            androidContext(this@KineticApp)
        }
    }
}