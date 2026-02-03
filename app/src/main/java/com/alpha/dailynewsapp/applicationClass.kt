package com.alpha.dailynewsapp

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class App : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(
                networkModule,
                interfaceModule,
                repositoryModule,
                apiViewModelsModule,
                homeModule,
                detailsModule,
                infoModule,
                databaseModule,
                dbRepository,
                dbNewsModule
            )
        }
    }
}