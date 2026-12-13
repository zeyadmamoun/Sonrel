package com.zeyadmamoun.aloud

import android.app.Application
import com.zeyadmamoun.aloud.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class AloudApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidLogger()
            androidContext(this@AloudApplication)
        }
    }
}
