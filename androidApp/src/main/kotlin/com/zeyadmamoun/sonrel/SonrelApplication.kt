package com.zeyadmamoun.sonrel

import android.app.Application
import com.zeyadmamoun.sonrel.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class SonrelApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidLogger()
            androidContext(this@SonrelApplication)
        }
    }
}
